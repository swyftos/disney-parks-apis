package com.microblink.blinkcard.hardware;

import android.content.Context;
import android.os.Build;
import com.microblink.blinkcard.secured.IIIlIIIIII;
import com.microblink.blinkcard.secured.IlIlIIlIII;
import com.microblink.blinkcard.secured.IllIllIIll;
import com.microblink.blinkcard.secured.lIlIIllIll;
import com.microblink.blinkcard.secured.llIIllllIl;
import com.microblink.blinkcard.util.Log;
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

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class MicroblinkDeviceManager {
    public static final boolean IllIIIllII;
    public static volatile MicroblinkDeviceManager llIIIlllll;
    public final llIIllllIl IlIllIlIIl = llIIllllIl.IllIIIllII();
    public final HashMap llIIlIlIIl;

    static {
        int i = llIIllllIl.IllIIIllII;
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
                    Log.e(llIIllllIl.class, e, "Cannot read /proc/cpuinfo to obtain whether NEON and VFPv4 are supported. Will assume they are (and risk crash).", new Object[0]);
                }
            } else {
                Log.e(llIIllllIl.class, "File /proc/cpuinfo seems to be missing. Cannot determine whether NEON and VFPv4 are supported. Will assume they are (and risk crash).", new Object[0]);
            }
        }
        IllIIIllII = z;
        llIIIlllll = null;
        lIlIIllIll.IlIllIlIIl();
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
        boolean zLlIIlIlIIl;
        IlIlIIlIII ilIlIIlIII;
        boolean zLlIIlIlIIl2;
        IlIlIIlIII ilIlIIlIII2;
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
                this.llIIlIlIIl = new HashMap(jSONArrayNames.length());
                for (int i = 0; i < jSONArrayNames.length(); i++) {
                    String string2 = jSONArrayNames.getString(i);
                    this.llIIlIlIIl.put(string2, new IllIllIIll(jSONObject.getJSONObject(string2), string2));
                }
                String str = Build.VERSION.RELEASE;
                String strLlIIIlllll = llIIllllIl.llIIIlllll();
                String str2 = Build.MODEL;
                String str3 = Build.DEVICE;
                int i2 = llIIllllIl.IllIIIllII;
                int i3 = llIIllllIl.llIIIlllll;
                IllIllIIll illIllIIllLlIIlIlIIl = llIIlIlIIl();
                if (illIllIIllLlIIlIlIIl == null || (ilIlIIlIII2 = illIllIIllLlIIlIlIIl.IlIllIlIIl) == null) {
                    zLlIIlIlIIl = false;
                } else {
                    try {
                        zLlIIlIlIIl = ilIlIIlIII2.llIIlIlIIl(new IIIlIIIIII(str));
                    } catch (Exception e) {
                        Log.w(this, e, "Failed to extract android version number!", new Object[0]);
                        zLlIIlIlIIl = false;
                    }
                }
                IllIllIIll illIllIIllLlIIlIlIIl2 = llIIlIlIIl();
                if (illIllIIllLlIIlIlIIl2 == null || (ilIlIIlIII = illIllIIllLlIIlIlIIl2.IllIIIllII) == null) {
                    zLlIIlIlIIl2 = false;
                } else {
                    try {
                        int i4 = llIIllllIl.IllIIIllII;
                        zLlIIlIlIIl2 = ilIlIIlIII.llIIlIlIIl(new IIIlIIIIII(Build.VERSION.RELEASE));
                    } catch (Exception e2) {
                        Log.w(this, e2, "Failed to extract android version number!", new Object[0]);
                        zLlIIlIlIIl2 = false;
                    }
                }
                initNativeDeviceInfo(str, strLlIIIlllll, str2, str3, i2, i3, zLlIIlIlIIl, zLlIIlIlIIl2);
            } catch (JSONException e3) {
                e3.printStackTrace();
                throw new RuntimeException("Failed to parse assets/microblink/device_list_mb.json. Please make sure JSON syntax is correct!", e3);
            }
        } catch (IOException e4) {
            throw new RuntimeException("Cannot load asset microblink/device_list_mb.json. Please make sure that this asset exists!", e4);
        }
    }

    private static native long initNativeDeviceInfo(String str, String str2, String str3, String str4, int i, int i2, boolean z, boolean z2);

    public static MicroblinkDeviceManager llIIlIlIIl(Context context) {
        if (llIIIlllll == null) {
            synchronized (MicroblinkDeviceManager.class) {
                try {
                    if (llIIIlllll == null) {
                        llIIIlllll = new MicroblinkDeviceManager(context.getApplicationContext());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return llIIIlllll;
    }

    public final IllIllIIll llIIlIlIIl() {
        int i = llIIllllIl.IllIIIllII;
        String str = Build.DEVICE;
        String str2 = Build.MODEL;
        if (str != null && str2 != null) {
            return (IllIllIIll) this.llIIlIlIIl.get(str + "::" + str2);
        }
        throw new IllegalArgumentException("Device and Model cannot be null");
    }
}
