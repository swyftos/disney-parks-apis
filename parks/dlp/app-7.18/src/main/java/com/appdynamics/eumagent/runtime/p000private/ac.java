package com.appdynamics.eumagent.runtime.p000private;

import com.appdynamics.eumagent.runtime.crashes.ProcMapInfo;
import com.appdynamics.eumagent.runtime.logging.ADLog;
import java.io.File;
import java.math.BigInteger;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class ac {
    private final Map<String, aa> a = new HashMap();

    private aa a(ProcMapInfo.FileInfo fileInfo) {
        aa aaVar = this.a.get(fileInfo.b);
        if (aaVar != null) {
            return aaVar;
        }
        File file = null;
        if (BigInteger.ZERO.equals(fileInfo.a)) {
            fileInfo.d = Boolean.FALSE;
        } else {
            Boolean bool = fileInfo.d;
            if (bool != null) {
                if (bool.booleanValue()) {
                    file = new File(fileInfo.b);
                }
            } else if (fileInfo.c) {
                fileInfo.d = Boolean.FALSE;
            } else {
                String strSubstring = fileInfo.b;
                while (true) {
                    if (strSubstring.length() > 0) {
                        ADLog.log(1, "Looking for: %s", strSubstring);
                        File file2 = new File(strSubstring);
                        if (!file2.isFile()) {
                            ADLog.log(1, "Does not exist: %s", strSubstring);
                        } else if (!file2.canRead()) {
                            ADLog.log(1, "Is not readable: %s", strSubstring);
                        } else if (!fileInfo.a(strSubstring)) {
                            ADLog.log(1, "Mismatched file stats: %s", strSubstring);
                        } else {
                            fileInfo.b = strSubstring;
                            fileInfo.d = Boolean.TRUE;
                            file = file2;
                            break;
                        }
                        int iLastIndexOf = strSubstring.lastIndexOf(32);
                        if (iLastIndexOf != -1) {
                            strSubstring = strSubstring.substring(0, iLastIndexOf);
                        }
                    }
                    ADLog.log(1, "Giving up on: %s", fileInfo.b);
                    fileInfo.d = Boolean.FALSE;
                    break;
                }
            }
        }
        if (file == null) {
            return aaVar;
        }
        try {
            aa aaVar2 = new aa(file);
            try {
                this.a.put(fileInfo.b, aaVar2);
                return aaVar2;
            } catch (aa.b e) {
                e = e;
                aaVar = aaVar2;
                ADLog.log(1, "File [%s] not and ELF file: %s", fileInfo.b, e);
                return aaVar;
            } catch (Throwable th) {
                th = th;
                aaVar = aaVar2;
                ADLog.log(1, "ELF File [%s] had parsing error: %s", fileInfo.b, th);
                return aaVar;
            }
        } catch (aa.b e2) {
            e = e2;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004f  */
    public final int a(ab abVar) {
        int i;
        ProcMapInfo.FileInfo fileInfo;
        int i2 = 0;
        for (ab.a aVar : abVar.a) {
            try {
                ProcMapInfo.a aVar2 = aVar.b;
                if (aVar2 == null || (fileInfo = aVar2.c) == null) {
                    i = 0;
                } else {
                    aa aaVarA = a(fileInfo);
                    ab.b bVarA = aaVarA != null ? aaVarA.a(aVar) : null;
                    aVar.d = bVarA;
                    if (bVarA != null) {
                        i = 1;
                        if (ADLog.isVerboseLoggingEnabled()) {
                            ADLog.log(1, "Found symbol for frame: %s", aVar.d.a + "+" + aVar.d.b);
                        }
                    } else {
                        i = 0;
                    }
                }
                i2 += i;
            } catch (Throwable th) {
                ADLog.log(2, "Unable to symbolicate stack frame: %s", th.toString());
            }
        }
        ADLog.log(2, "Native Stack frames symbolicated: %d", i2);
        return i2;
    }

    public final void a() {
        Iterator<Map.Entry<String, aa>> it = this.a.entrySet().iterator();
        while (it.hasNext()) {
            try {
                it.next().getValue().a.close();
            } catch (Throwable unused) {
            }
        }
    }
}
