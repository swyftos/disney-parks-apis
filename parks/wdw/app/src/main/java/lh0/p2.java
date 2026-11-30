package lh0;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.TreeMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class p2 {
    public String a = "https://baltazar.microblink.com/api/v2/status/check";

    public final y a(j4 j4Var) throws Throwable {
        BufferedReader bufferedReader;
        e2 e2VarD = e2.d(this.a);
        e2VarD.c().setConnectTimeout(2000);
        TreeMap treeMap = new TreeMap();
        treeMap.put("sdkName", j4Var.b);
        treeMap.put("sdkVersion", j4Var.a);
        treeMap.put("licensee", j4Var.d);
        treeMap.put("applicationIds", j4Var.e);
        treeMap.put("licenseId", j4Var.c);
        treeMap.put("packageName", j4Var.f);
        treeMap.put("platform", "ANDROID");
        e2VarD.e(new JSONObject(treeMap));
        int iA = e2VarD.a();
        StringBuilder sb = new StringBuilder();
        BufferedReader bufferedReader2 = null;
        try {
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(e2VarD.c().getInputStream(), "UTF-8"));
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
                        throw new q3(e);
                    } catch (Throwable th) {
                        th = th;
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException unused2) {
                                throw th;
                            }
                        }
                        e2VarD.c().getInputStream().close();
                        throw th;
                    }
                }
                bufferedReader.close();
                e2VarD.c().getInputStream().close();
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
