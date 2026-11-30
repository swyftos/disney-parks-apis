package com.snap.camerakit.internal;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.logging.Logger;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class f70 {
    public static final ya5 a(Socket socket) throws IOException {
        Logger logger = ah0.a;
        c64 c64Var = new c64(socket);
        OutputStream outputStream = socket.getOutputStream();
        vc0.i(outputStream, "getOutputStream(...)");
        return new ya5(c64Var, new bc5(outputStream, c64Var));
    }

    public static final zk5 b(Socket socket) {
        Logger logger = ah0.a;
        c64 c64Var = new c64(socket);
        InputStream inputStream = socket.getInputStream();
        vc0.i(inputStream, "getInputStream(...)");
        return new zk5(c64Var, new j20(inputStream, c64Var));
    }
}
