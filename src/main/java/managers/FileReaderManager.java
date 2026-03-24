package managers;

import dataprovider.ConfigFileReader;

public class FileReaderManager {

    private static FileReaderManager fileReaderManager = new FileReaderManager();
    private static ConfigFileReader configFileReader;

    private FileReaderManager() {
    }
    public static FileReaderManager getInstance() {
        return fileReaderManager;
    }
//    public ConfigFileReader getConfigFileReader() {
//        if(configFileReader == null) {
//            return new ConfigFileReader();
//        }
//        else {
//            return configFileReader;
//        }
//    }
    public ConfigFileReader getConfigFileReader(){
        return (configFileReader == null) ? new ConfigFileReader() : configFileReader;
    }

}
