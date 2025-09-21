/* Author: Dr. Peter Voigt
 * Version: 1.4
 * Date: 2025-09-21
 */

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class APIKey {

  private String cfgFileBaseName = ".WeatherReport.cfg";
  private String cfgFileName = null;

  // Get full string of operating system in use:
  private String getOsName() {
    // Linux returns "Linux" and Windows 10 returns "Windows 10".
    return System.getProperty("os.name");
  }

  // Return "Linux", if operating system is any Linux version:
  private boolean isLinux() {
  	return this.getOsName().equals("Linux");
  }
  
  // Return "Windows", if operationg system is any Windows version:
  private boolean isWindows() {
    return getOsName().startsWith("Windows");
  }

  // Get configuration file name depending on operating system in use:
  private void getCfgFileName() {
    if (this.isLinux()) {
      System.out.println("Currently running operating system: " + this.getOsName());
      this.cfgFileName = System.getenv("HOME") + "/" + this.cfgFileBaseName;
    }
    else if (this.isWindows()) {
      System.out.println("Currently running operating system: " + this.getOsName());  
      this.cfgFileName = System.getenv("USERPROFILE") + "/" + this.cfgFileBaseName; 
    }
    else {
      this.cfgFileName = null;
      System.out.println("Unsupported operating system, program aborted.");
      System.exit(1);
    }
  }  

  // Read API key from file:
  public String readApiKeyFromFile() throws IOException {
    this.getCfgFileName();
    System.out.println("Reading API key from: " + this.cfgFileName);
    BufferedReader br = new BufferedReader(new FileReader(this.cfgFileName));
    // API key is read from first whole line:
    String apiKey = br.readLine();
    br.close();
    return apiKey;
  }

}
