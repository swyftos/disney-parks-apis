package com.appdynamics.eumagent.runtime.p000private;

import com.appdynamics.eumagent.runtime.logging.ADLog;
import com.appdynamics.repacked.gson.stream.JsonReader;
import com.appdynamics.repacked.gson.stream.JsonWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class r {
    private File a;

    public r(File file) {
        this.a = file;
        if (file.exists()) {
            return;
        }
        file.mkdirs();
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0041 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.io.Writer] */
    final boolean a(s sVar) {
        Throwable th;
        FileWriter fileWriter;
        IOException e;
        ?? r2 = "adeum-config";
        try {
            try {
                fileWriter = new FileWriter(new File(this.a, "adeum-config"));
                try {
                    sVar.a(new JsonWriter(fileWriter));
                    try {
                        fileWriter.close();
                        return true;
                    } catch (IOException e2) {
                        ADLog.logAgentError("Failed to close config file writer", e2);
                        return true;
                    }
                } catch (IOException e3) {
                    e = e3;
                    ADLog.logAgentError("Failed to write config file", e);
                    if (fileWriter == null) {
                        return false;
                    }
                    try {
                        fileWriter.close();
                        return false;
                    } catch (IOException e4) {
                        ADLog.logAgentError("Failed to close config file writer", e4);
                        return false;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (r2 != 0) {
                    try {
                        r2.close();
                    } catch (IOException e5) {
                        ADLog.logAgentError("Failed to close config file writer", e5);
                    }
                }
                throw th;
            }
        } catch (IOException e6) {
            fileWriter = null;
            e = e6;
        } catch (Throwable th3) {
            r2 = 0;
            th = th3;
            if (r2 != 0) {
                r2.close();
            }
            throw th;
        }
    }

    final s a() throws Throwable {
        FileReader fileReader = null;
        try {
            try {
                FileReader fileReader2 = new FileReader(new File(this.a, "adeum-config"));
                try {
                    s sVarA = s.a(new JsonReader(fileReader2));
                    try {
                        fileReader2.close();
                        return sVarA;
                    } catch (IOException e) {
                        ADLog.logAgentError("Failed to close config file reader", e);
                        return sVarA;
                    }
                } catch (IOException unused) {
                    fileReader = fileReader2;
                    ADLog.logVerbose("Failed to read config file");
                    if (fileReader != null) {
                        try {
                            fileReader.close();
                        } catch (IOException e2) {
                            ADLog.logAgentError("Failed to close config file reader", e2);
                        }
                    }
                    s sVar = new s();
                    Boolean bool = Boolean.FALSE;
                    sVar.a = bool;
                    sVar.c = bool;
                    sVar.b = bool;
                    Boolean bool2 = Boolean.TRUE;
                    sVar.f = bool2;
                    sVar.g = bool2;
                    sVar.e = bool2;
                    sVar.d = 0L;
                    sVar.i = 3000L;
                    sVar.k = bool;
                    sVar.j = bool;
                    sVar.l = bool;
                    sVar.m = 2;
                    sVar.n = 90;
                    sVar.o = 90;
                    sVar.p = 90;
                    return sVar;
                } catch (Throwable th) {
                    th = th;
                    fileReader = fileReader2;
                    if (fileReader != null) {
                        try {
                            fileReader.close();
                        } catch (IOException e3) {
                            ADLog.logAgentError("Failed to close config file reader", e3);
                        }
                    }
                    s sVar2 = new s();
                    Boolean bool3 = Boolean.FALSE;
                    sVar2.a = bool3;
                    sVar2.c = bool3;
                    sVar2.b = bool3;
                    Boolean bool4 = Boolean.TRUE;
                    sVar2.f = bool4;
                    sVar2.g = bool4;
                    sVar2.e = bool4;
                    sVar2.d = 0L;
                    sVar2.i = 3000L;
                    sVar2.k = bool3;
                    sVar2.j = bool3;
                    sVar2.l = bool3;
                    sVar2.m = 2;
                    sVar2.n = 90;
                    sVar2.o = 90;
                    sVar2.p = 90;
                    throw th;
                }
            } catch (IOException unused2) {
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
