package sample;

import util.FileUtil;

public class SampleService {

    public void addSample(String id, String parentId) {
        FileUtil.write("samples.txt", id + "," + parentId);
    }
}
