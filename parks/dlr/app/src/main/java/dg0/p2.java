package dg0;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.tracing.ActivityTrace;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.TreeMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class p2 {
    public String a = "https://baltazar.microblink.com/api/v2/status/check";

    public final y a(j4 j4Var) throws Throwable {
        BufferedReader bufferedReader;
        e2 e2VarC = e2.c(this.a);
        e2VarC.d().setConnectTimeout(ActivityTrace.MAX_TRACES);
        TreeMap treeMap = new TreeMap();
        treeMap.put("sdkName", j4Var.b);
        treeMap.put("sdkVersion", j4Var.a);
        treeMap.put("licensee", j4Var.d);
        treeMap.put("applicationIds", j4Var.e);
        treeMap.put("licenseId", j4Var.c);
        treeMap.put("packageName", j4Var.f);
        treeMap.put(AnalyticsAttribute.APPLICATION_PLATFORM_ATTRIBUTE, "ANDROID");
        e2VarC.e(new JSONObject(treeMap));
        int iA = e2VarC.a();
        StringBuilder sb = new StringBuilder();
        BufferedReader bufferedReader2 = null;
        try {
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(e2VarC.d().getInputStream(), "UTF-8"));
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
                        e2VarC.d().getInputStream().close();
                        throw th;
                    }
                }
                bufferedReader.close();
                e2VarC.d().getInputStream().close();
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
