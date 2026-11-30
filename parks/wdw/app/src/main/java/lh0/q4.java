package lh0;

import android.content.Context;
import android.os.Build;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.RandomAccessFile;
import java.io.StringWriter;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class q4 {
    public static final int c;
    public static final int d;
    public static volatile q4 e;
    public final HashMap a;
    public final Context b;

    static {
        try {
            File[] fileArrListFiles = new File("/sys/devices/system/cpu/").listFiles(new b3());
            c = fileArrListFiles.length;
            d = -1;
            for (File file : fileArrListFiles) {
                String str = file.getAbsolutePath() + "/cpufreq/cpuinfo_max_freq";
                com.microblink.blinkcard.util.b.a(q4.class, "Examining file {}", str);
                int iF = f(str);
                if (iF > d) {
                    d = iF;
                }
            }
            int i = d;
            if (i != -1) {
                d = Math.round(i / 1000.0f);
            }
            com.microblink.blinkcard.util.b.g(q4.class, "Calculated max CPU frequency: {} MHz", Integer.valueOf(d));
        } catch (Exception unused) {
            c = Runtime.getRuntime().availableProcessors();
            d = -1;
        }
    }

    public q4(Context context) {
        this.b = context;
        InputStream inputStreamOpen = null;
        try {
            try {
                inputStreamOpen = context.getAssets().open("microblink/blinkcard/device_list.json");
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
                        v5 v5Var = new v5(jSONObject.getJSONObject(string2), string2);
                        String[] strArrSplit = string2.split(",");
                        if (strArrSplit.length > 1) {
                            for (String str : strArrSplit) {
                                this.a.put(str, v5Var);
                            }
                        } else {
                            this.a.put(string2, v5Var);
                        }
                    }
                } catch (JSONException e2) {
                    e2.printStackTrace();
                    throw new RuntimeException("Failed to parse assets/microblink/device_list.json. Please make sure JSON syntax is correct!", e2);
                }
            } catch (IOException e3) {
                throw new RuntimeException("Cannot load asset microblink/device_list.json. Please make sure that this asset exists!", e3);
            }
        } catch (Throwable th) {
            if (inputStreamOpen != null) {
                try {
                    inputStreamOpen.close();
                } catch (IOException unused2) {
                }
            }
            throw th;
        }
    }

    public static int b() {
        return Build.VERSION.SDK_INT;
    }

    public static q4 c() {
        if (e != null) {
            return e;
        }
        throw new IllegalStateException("DeviceManager.setup wasn't called and DeviceManager instance is null.");
    }

    public static String d() {
        return Build.MANUFACTURER;
    }

    public static int f(String str) throws Throwable {
        RandomAccessFile randomAccessFile;
        RandomAccessFile randomAccessFile2 = null;
        try {
            try {
                try {
                    randomAccessFile = new RandomAccessFile(str, "r");
                    try {
                        String line = randomAccessFile.readLine();
                        if (line == null) {
                            randomAccessFile.close();
                            return -1;
                        }
                        try {
                            int i = Integer.parseInt(line);
                            try {
                                randomAccessFile.close();
                            } catch (IOException unused) {
                            }
                            return i;
                        } catch (NumberFormatException unused2) {
                            com.microblink.blinkcard.util.b.b(q4.class, "Failed to parse CPU frequency: '{}'", line);
                            try {
                                randomAccessFile.close();
                            } catch (IOException unused3) {
                            }
                            return -1;
                        }
                    } catch (IOException unused4) {
                        randomAccessFile2 = randomAccessFile;
                        com.microblink.blinkcard.util.b.g(q4.class, "Failed to open {} for reading", str);
                        if (randomAccessFile2 != null) {
                            randomAccessFile2.close();
                        }
                        return -1;
                    } catch (Throwable th) {
                        th = th;
                        if (randomAccessFile != null) {
                            try {
                                randomAccessFile.close();
                            } catch (IOException unused5) {
                            }
                        }
                        throw th;
                    }
                } catch (IOException unused6) {
                }
            } catch (Throwable th2) {
                th = th2;
                randomAccessFile = randomAccessFile2;
            }
        } catch (IOException unused7) {
        }
    }

    public final v5 a() {
        HashMap map = this.a;
        String str = Build.DEVICE;
        String str2 = Build.MODEL;
        if (str == null || str2 == null) {
            throw new IllegalArgumentException("Device and Model cannot be null");
        }
        return (v5) map.get(str + "::" + str2);
    }

    public final float e(float f) {
        v5 v5VarA = a();
        if (v5VarA == null) {
            com.microblink.blinkcard.util.b.g(this, "Keeping zoom level at {}", Float.valueOf(f));
            return f;
        }
        float f2 = (float) v5VarA.f;
        float f3 = ((((float) v5VarA.g) - f2) * f) + f2;
        com.microblink.blinkcard.util.b.g(this, "Adjusting zoom level from {} to {}", Float.valueOf(f), Float.valueOf(f3));
        return f3;
    }

    public final boolean g() {
        return this.b.getPackageManager().hasSystemFeature("android.hardware.camera") || this.b.getPackageManager().hasSystemFeature("android.hardware.camera.front");
    }

    public final boolean h(h1 h1Var) {
        if (h1Var == null) {
            return false;
        }
        try {
            return h1Var.a(new m(Build.VERSION.RELEASE));
        } catch (Exception e2) {
            com.microblink.blinkcard.util.b.m(this, e2, "Failed to extract android version number!", new Object[0]);
            return false;
        }
    }
}
