/* Author: Dr. Peter Voigt
 * Version: 1.4
 * Date: 2025-09-21
 */

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URI;

public class OpenWeatherAPI {

  // Initialization and error value:
  private double variableValue = -999;

  // Get weather data based on URL and variable marker:
  private double getWeatherData(String urlString, String variableMarker) {
    try {
      // Make HTTP request:
      // URL url = new URL(urlString); // Deprecated
      URL url = new URI(urlString).toURL();
      HttpURLConnection connection = (HttpURLConnection) url.openConnection();
      connection.setRequestMethod("GET");
      
      // Get HTTP response:
      BufferedReader in = new BufferedReader(
        new InputStreamReader(connection.getInputStream())
      );
      String inputLine;
      StringBuilder content = new StringBuilder();
      while ((inputLine = in.readLine()) != null) {
        content.append(inputLine);
      }
 
      // Close stream and HTTP connection:
      in.close();
      connection.disconnect();
      
      // Turn HTTP response to string for further processing:
      String response = content.toString();
      
      // Extract variableValue from response string based on variableMarker:
      int startIndex = response.indexOf(variableMarker) + variableMarker.length();
      int endIndex = response.indexOf(",", startIndex);
      String variableString = response.substring(startIndex, endIndex);
      return this.variableValue = Double.parseDouble(variableString);
    }
    catch (Exception e) {
      e.printStackTrace();
      // We return here the unchanged initialization value as error value:
      return this.variableValue;
    }
  }

  // Get temperature from weather data:
  public double getTemparature (String urlString) {
    return this.getWeatherData(urlString, "\"temp\":");
  }
  
  // Get humidity from weather data:
  public double getHumidity (String urlString) {
    return this.getWeatherData(urlString, "\"humidity\":");
  }
  
  // Get pressure from weather data:
  public double getPressure (String urlString) {
    return this.getWeatherData(urlString, "\"pressure\":");
  }
 
}
