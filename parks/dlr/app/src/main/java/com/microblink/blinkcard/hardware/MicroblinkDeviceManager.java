package com.microblink.blinkcard.hardware;

import android.content.Context;
import android.os.Build;
import com.microblink.blinkcard.util.b;
import dg0.b2;
import dg0.h1;
import dg0.l3;
import dg0.m;
import dg0.q4;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.StringWriter;
import java.util.HashMap;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public class MicroblinkDeviceManager {
    public static final boolean c;
    public static volatile MicroblinkDeviceManager d;
    public final HashMap a;
    public final q4 b = q4.c();

    static {
        int i = q4.c;
        boolean z = true;
        if (Build.CPU_ABI.equals("armeabi-v7a")) {
            if (new File("/proc/cpuinfo").exists()) {
                try {
                    BufferedReader bufferedReader = new BufferedReader(new FileReader(new File("/proc/cpuinfo")));
                    while (true) {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            bufferedReader.close();
                            z = false;
                            break;
                        }
                        String lowerCase = line.toLowerCase(Locale.ROOT);
                        boolean zContains = lowerCase.contains("neon");
                        boolean zContains2 = lowerCase.contains("vfpv4");
                        if (zContains && zContains2) {
                            bufferedReader.close();
                            break;
                        }
                    }
                } catch (IOException e) {
                    b.c(q4.class, e, "Cannot read /proc/cpuinfo to obtain whether NEON and VFPv4 are supported. Will assume they are (and risk crash).", new Object[0]);
                }
            } else {
                b.b(q4.class, "File /proc/cpuinfo seems to be missing. Cannot determine whether NEON and VFPv4 are supported. Will assume they are (and risk crash).", new Object[0]);
            }
        }
        c = z;
        d = null;
        l3.a();
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0033 */
    /* JADX WARN: Code restructure failed: missing block: B:67:?, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:?, code lost:
    
        throw r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public MicroblinkDeviceManager(Context context) {
        boolean zA;
        h1 h1Var;
        boolean zA2;
        h1 h1Var2;
        InputStream inputStreamOpen = null;
        try {
            inputStreamOpen = context.getAssets().open("microblink/blinkcard/device_list_mb.json");
            StringWriter stringWriter = new StringWriter();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen, "UTF-8"));
            for (String line = bufferedReader.readLine(); line != null; line = bufferedReader.readLine()) {
                stringWriter.write(line);
            }
            String string = stringWriter.toString();
            if (inputStreamOpen != null) {
                try {
                    inputStreamOpen.close();
                } catch (IOException unused) {
                }
            }
            try {
                JSONObject jSONObject = new JSONObject(string);
                JSONArray jSONArrayNames = jSONObject.names();
                this.a = new HashMap(jSONArrayNames.length());
                for (int i = 0; i < jSONArrayNames.length(); i++) {
                    String string2 = jSONArrayNames.getString(i);
                    this.a.put(string2, new b2(jSONObject.getJSONObject(string2), string2));
                }
                String str = Build.VERSION.RELEASE;
                String strD = q4.d();
                String str2 = Build.MODEL;
                String str3 = Build.DEVICE;
                int i2 = q4.c;
                int i3 = q4.d;
                b2 b2VarB = b();
                if (b2VarB == null || (h1Var2 = b2VarB.b) == null) {
                    zA = false;
                } else {
                    try {
                        zA = h1Var2.a(new m(str));
                    } catch (Exception e) {
                        b.m(this, e, "Failed to extract android version number!", new Object[0]);
                        zA = false;
                    }
                }
                b2 b2VarB2 = b();
                if (b2VarB2 == null || (h1Var = b2VarB2.c) == null) {
                    zA2 = false;
                } else {
                    try {
                        int i4 = q4.c;
                        zA2 = h1Var.a(new m(Build.VERSION.RELEASE));
                    } catch (Exception e2) {
                        b.m(this, e2, "Failed to extract android version number!", new Object[0]);
                        zA2 = false;
                    }
                }
                initNativeDeviceInfo(str, strD, str2, str3, i2, i3, zA, zA2);
            } catch (JSONException e3) {
                e3.printStackTrace();
                throw new RuntimeException("Failed to parse assets/microblink/device_list_mb.json. Please make sure JSON syntax is correct!", e3);
            }
        } catch (IOException e4) {
            throw new RuntimeException("Cannot load asset microblink/device_list_mb.json. Please make sure that this asset exists!", e4);
        }
    }

    public static MicroblinkDeviceManager a(Context context) {
        if (d == null) {
            synchronized (MicroblinkDeviceManager.class) {
                try {
                    if (d == null) {
                        d = new MicroblinkDeviceManager(context.getApplicationContext());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return d;
    }

    private static native long initNativeDeviceInfo(String str, String str2, String str3, String str4, int i, int i2, boolean z, boolean z2);

    public final b2 b() {
        int i = q4.c;
        String str = Build.DEVICE;
        String str2 = Build.MODEL;
        if (str == null || str2 == null) {
            throw new IllegalArgumentException("Device and Model cannot be null");
        }
        return (b2) this.a.get(str + "::" + str2);
    }
}
