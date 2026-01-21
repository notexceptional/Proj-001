package experiment;

import util.FileUtil;

public class ExperimentService {

    public void addVersion(String expId, String data, String user) {
        FileUtil.write("experiments.txt",
                expId + "|" + user + "|" + data);
    }

    public void showHistory(String expId) {
        for (String line : FileUtil.read("experiments.txt")) {
            if (line.startsWith(expId + "|")) {
                System.out.println(line);
            }
        }
    }
}
