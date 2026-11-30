package com.microblink.blinkcard.secured;

import android.content.Context;
import android.os.Build;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.microblink.blinkcard.util.Log;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.RandomAccessFile;
import java.io.StringWriter;
import java.util.HashMap;
import org.jivesoftware.smack.sm.packet.StreamManagement;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: classes6.dex */
public final class llIIllllIl {
    public static volatile llIIllllIl IllIIIIllI;
    public static final int IllIIIllII;
    public static final int llIIIlllll;
    public final Context IlIllIlIIl;
    public final HashMap llIIlIlIIl;

    static {
        try {
            File[] fileArrListFiles = new File("/sys/devices/system/cpu/").listFiles(new lIIllIIlIl());
            IllIIIllII = fileArrListFiles.length;
            llIIIlllll = -1;
            for (File file : fileArrListFiles) {
                String str = file.getAbsolutePath() + "/cpufreq/cpuinfo_max_freq";
                Log.d(llIIllllIl.class, "Examining file {}", str);
                int iLlIIlIlIIl = llIIlIlIIl(str);
                if (iLlIIlIlIIl > llIIIlllll) {
                    llIIIlllll = iLlIIlIlIIl;
                }
            }
            int i = llIIIlllll;
            if (i != -1) {
                llIIIlllll = Math.round(i / 1000.0f);
            }
            Log.i(llIIllllIl.class, "Calculated max CPU frequency: {} MHz", Integer.valueOf(llIIIlllll));
        } catch (Exception unused) {
            IllIIIllII = Runtime.getRuntime().availableProcessors();
            llIIIlllll = -1;
        }
    }

    public llIIllllIl(Context context) {
        this.IlIllIlIIl = context;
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
                    this.llIIlIlIIl = new HashMap(jSONArrayNames.length());
                    for (int i = 0; i < jSONArrayNames.length(); i++) {
                        String string2 = jSONArrayNames.getString(i);
                        lllllIIIlI llllliiili = new lllllIIIlI(jSONObject.getJSONObject(string2), string2);
                        String[] strArrSplit = string2.split(AnalyticsConstants.ANALYTICS_DELIMITER);
                        if (strArrSplit.length > 1) {
                            for (String str : strArrSplit) {
                                this.llIIlIlIIl.put(str, llllliiili);
                            }
                        } else {
                            this.llIIlIlIIl.put(string2, llllliiili);
                        }
                    }
                } catch (JSONException e) {
                    e.printStackTrace();
                    throw new RuntimeException("Failed to parse assets/microblink/device_list.json. Please make sure JSON syntax is correct!", e);
                }
            } catch (IOException e2) {
                throw new RuntimeException("Cannot load asset microblink/device_list.json. Please make sure that this asset exists!", e2);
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

    public static int IllIIIIllI() {
        return Build.VERSION.SDK_INT;
    }

    public static llIIllllIl IllIIIllII() {
        if (IllIIIIllI != null) {
            return IllIIIIllI;
        }
        throw new IllegalStateException("DeviceManager.setup wasn't called and DeviceManager instance is null.");
    }

    public static String llIIIlllll() {
        return Build.MANUFACTURER;
    }

    public final lllllIIIlI IlIllIlIIl() {
        HashMap map = this.llIIlIlIIl;
        String str = Build.DEVICE;
        String str2 = Build.MODEL;
        if (str == null || str2 == null) {
            throw new IllegalArgumentException("Device and Model cannot be null");
        }
        return (lllllIIIlI) map.get(str + "::" + str2);
    }

    public final boolean llIIlIlIIl() {
        return this.IlIllIlIIl.getPackageManager().hasSystemFeature("android.hardware.camera") || this.IlIllIlIIl.getPackageManager().hasSystemFeature("android.hardware.camera.front");
    }

    public final float llIIlIlIIl(float f) {
        lllllIIIlI llllliiiliIlIllIlIIl = IlIllIlIIl();
        if (llllliiiliIlIllIlIIl != null) {
            float f2 = (float) llllliiiliIlIllIlIIl.lIlIIIIlIl;
            float f3 = ((((float) llllliiiliIlIllIlIIl.llIIlIIlll) - f2) * f) + f2;
            Log.i(this, "Adjusting zoom level from {} to {}", Float.valueOf(f), Float.valueOf(f3));
            return f3;
        }
        Log.i(this, "Keeping zoom level at {}", Float.valueOf(f));
        return f;
    }

    public final boolean llIIlIlIIl(IlIlIIlIII ilIlIIlIII) {
        if (ilIlIIlIII == null) {
            return false;
        }
        try {
            return ilIlIIlIII.llIIlIlIIl(new IIIlIIIIII(Build.VERSION.RELEASE));
        } catch (Exception e) {
            Log.w(this, e, "Failed to extract android version number!", new Object[0]);
            return false;
        }
    }

    public static int llIIlIlIIl(String str) throws Throwable {
        RandomAccessFile randomAccessFile;
        RandomAccessFile randomAccessFile2 = null;
        try {
            try {
                try {
                    randomAccessFile = new RandomAccessFile(str, StreamManagement.AckRequest.ELEMENT);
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
                            Log.e(llIIllllIl.class, "Failed to parse CPU frequency: '{}'", line);
                            try {
                                randomAccessFile.close();
                            } catch (IOException unused3) {
                            }
                            return -1;
                        }
                    } catch (IOException unused4) {
                        randomAccessFile2 = randomAccessFile;
                        Log.i(llIIllllIl.class, "Failed to open {} for reading", str);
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
}
