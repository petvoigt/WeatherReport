/* Author: Dr. Peter Voigt
 * Version: 1.4
 * Date: 2025-09-21
 */

import java.io.IOException;

public class WeatherReport {

  // Our current class starts here with its main method. To determine weather data of a different
  // city adapt variables below:
  public static void main(String[] args) throws IOException {
    String apiKey = null;

    // Read API key from configuration file:
    APIKey ak = new APIKey();
    apiKey = ak.readApiKeyFromFile();

    // City:
    String city = "Osnabrück";
   
    // Coordinates in degrees, minutes and seconds, omitting seconds:
    // Latitude: 52° 16'
    // Longitude: 8° 3'    

    // Coordinates in decimal degrees:
    double latitude = 52.28;
    double longitude = 8.05;

    // Units:
    String units = "metric";

    // Construct request URL from serveral variables:
    String urlString = "https://api.openweathermap.org/data/2.5/weather"
      + "?lat=" + latitude
      + "&lon=" + longitude
      + "&appid=" + apiKey
      + "&units=" + units;
    
    // Extract weather data:
    OpenWeatherAPI osWeather = new OpenWeatherAPI();
    double temperature = osWeather.getTemparature(urlString);
    double humidity = osWeather.getHumidity(urlString);
    double pressure = osWeather.getPressure(urlString);
    
    // Print weather data to screen:
    System.out.println(
      "-------------------------------\n" +
      "      Wetter in " + city + "\n" +
      "-------------------------------\n" +
      "Temperatur       : " + temperature + "°C\n" +
      "Luftfeuchtigkeit : " + humidity + " %\n" +
      "Luftdruck        : " + pressure + " hPa\n" +
      "-------------------------------"
    );
  }

}
