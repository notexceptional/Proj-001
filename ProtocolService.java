package protocol;

import util.FileUtil;

public class ProtocolService {

    public void addProtocol(String name) {
        FileUtil.write("protocols.txt", name + ",false");
    }

    public void approveProtocol(String name) {
        System.out.println("Protocol approved: " + name);
    }
}
