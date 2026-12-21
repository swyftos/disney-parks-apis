package com.microblink.blinkcard.secured;

import com.newrelic.agent.android.tracing.ActivityTrace;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.TreeMap;
import org.json.JSONObject;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class lIIIIIllll {
    public String llIIlIlIIl = "https://baltazar.microblink.com/api/v2/status/check";

    public final IIlIIIllIl llIIlIlIIl(llIIlIIlll lliiliilll) throws Throwable {
        BufferedReader bufferedReader;
        IllIllllII illIllllIILlIIlIlIIl = IllIllllII.llIIlIlIIl(this.llIIlIlIIl);
        illIllllIILlIIlIlIIl.llIIlIlIIl().setConnectTimeout(ActivityTrace.MAX_TRACES);
        TreeMap treeMap = new TreeMap();
        treeMap.put("sdkName", lliiliilll.IlIllIlIIl);
        treeMap.put("sdkVersion", lliiliilll.llIIlIlIIl);
        treeMap.put("licensee", lliiliilll.llIIIlllll);
        treeMap.put("applicationIds", lliiliilll.IllIIIIllI);
        treeMap.put("licenseId", lliiliilll.IllIIIllII);
        treeMap.put("packageName", lliiliilll.lIlIIIIlIl);
        treeMap.put("platform", "ANDROID");
        illIllllIILlIIlIlIIl.llIIlIlIIl(new JSONObject(treeMap));
        int iIlIllIlIIl = illIllllIILlIIlIlIIl.IlIllIlIIl();
        StringBuilder sb = new StringBuilder();
        BufferedReader bufferedReader2 = null;
        try {
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(illIllllIILlIIlIlIIl.llIIlIlIIl().getInputStream(), "UTF-8"));
                while (true) {
                    try {
                        String line = bufferedReader.readLine();
                        if (line != null) {
                            sb.append(line.trim());
                        } else {
                            try {
                                break;
                            } catch (IOException unused) {
                            }
                        }
                    } catch (IOException e) {
                        e = e;
                        bufferedReader2 = bufferedReader;
                        throw new lIlIllllII(e);
                    } catch (Throwable th) {
                        th = th;
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException unused2) {
                                throw th;
                            }
                        }
                        illIllllIILlIIlIlIIl.llIIlIlIIl().getInputStream().close();
                        throw th;
                    }
                }
                bufferedReader.close();
                illIllllIILlIIlIlIIl.llIIlIlIIl().getInputStream().close();
                return new IIlIIIllIl(sb.toString(), iIlIllIlIIl);
            } catch (IOException e2) {
                e = e2;
            }
        } catch (Throwable th2) {
            th = th2;
            bufferedReader = bufferedReader2;
        }
    }
}
