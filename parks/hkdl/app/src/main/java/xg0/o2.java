package xg0;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.TreeMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class o2 {
    public String a = "https://baltazar.microblink.com/api/v2/status/check";

    public final y a(i4 i4Var) throws Throwable {
        BufferedReader bufferedReader;
        d2 d2VarD = d2.d(this.a);
        d2VarD.c().setConnectTimeout(2000);
        TreeMap treeMap = new TreeMap();
        treeMap.put("sdkName", i4Var.b);
        treeMap.put("sdkVersion", i4Var.a);
        treeMap.put("licensee", i4Var.d);
        treeMap.put("applicationIds", i4Var.e);
        treeMap.put("licenseId", i4Var.c);
        treeMap.put("packageName", i4Var.f);
        treeMap.put("platform", "ANDROID");
        d2VarD.e(new JSONObject(treeMap));
        int iA = d2VarD.a();
        StringBuilder sb = new StringBuilder();
        BufferedReader bufferedReader2 = null;
        try {
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(d2VarD.c().getInputStream(), "UTF-8"));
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
                        throw new p3(e);
                    } catch (Throwable th) {
                        th = th;
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException unused2) {
                                throw th;
                            }
                        }
                        d2VarD.c().getInputStream().close();
                        throw th;
                    }
                }
                bufferedReader.close();
                d2VarD.c().getInputStream().close();
                return new y(sb.toString(), iA);
            } catch (IOException e2) {
                e = e2;
            }
        } catch (Throwable th2) {
            th = th2;
            bufferedReader = bufferedReader2;
        }
    }
}
