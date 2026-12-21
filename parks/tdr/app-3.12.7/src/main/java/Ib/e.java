package Ib;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.AsyncTask;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ModelSpecificDistanceCalculator.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public class e implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Map<Ib.a, c> f3059a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Ib.a f3060b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f3061c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Ib.a f3062d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Ib.a f3063e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f3064f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Context f3065g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final ReentrantLock f3066h;

    /* JADX INFO: compiled from: ModelSpecificDistanceCalculator.java */
    class a implements f.a {
        a() {
        }

        @Override // Ib.f.a
        public void a(String str, Exception exc, int i10) throws Throwable {
            if (exc != null) {
                Jb.d.f("ModelSpecificDistanceCalculator", "Cannot updated distance models from online database at %s", exc, e.this.f3064f);
                return;
            }
            if (i10 != 200) {
                Jb.d.f("ModelSpecificDistanceCalculator", "Cannot updated distance models from online database at %s due to HTTP status code %s", e.this.f3064f, Integer.valueOf(i10));
                return;
            }
            Jb.d.a("ModelSpecificDistanceCalculator", "Successfully downloaded distance models from online database", new Object[0]);
            try {
                e.this.h(str);
                if (e.this.o(str)) {
                    e.this.m();
                    e eVar = e.this;
                    eVar.f3061c = eVar.j(eVar.f3063e);
                    Jb.d.d("ModelSpecificDistanceCalculator", "Successfully updated distance model with latest from online database", new Object[0]);
                }
            } catch (JSONException e10) {
                Jb.d.g(e10, "ModelSpecificDistanceCalculator", "Cannot parse json from downloaded distance model", new Object[0]);
            }
        }
    }

    public e(Context context, String str) {
        this(context, str, Ib.a.a());
    }

    private void g(String str) throws JSONException {
        HashMap map = new HashMap();
        JSONArray jSONArray = new JSONObject(str).getJSONArray("models");
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i10);
            boolean z10 = jSONObject.has("default") ? jSONObject.getBoolean("default") : false;
            double d10 = jSONObject.getDouble("coefficient1");
            double d11 = jSONObject.getDouble("coefficient2");
            double d12 = jSONObject.getDouble("coefficient3");
            String string = jSONObject.getString("version");
            String string2 = jSONObject.getString("build_number");
            String string3 = jSONObject.getString("model");
            String string4 = jSONObject.getString("manufacturer");
            b bVar = new b(d10, d11, d12);
            Ib.a aVar = new Ib.a(string, string2, string3, string4);
            map.put(aVar, bVar);
            if (z10) {
                this.f3060b = aVar;
            }
        }
        this.f3059a = map;
    }

    private c i(Ib.a aVar) {
        Jb.d.a("ModelSpecificDistanceCalculator", "Finding best distance calculator for %s, %s, %s, %s", aVar.e(), aVar.b(), aVar.d(), aVar.c());
        Map<Ib.a, c> map = this.f3059a;
        Ib.a aVar2 = null;
        if (map == null) {
            Jb.d.a("ModelSpecificDistanceCalculator", "Cannot get distance calculator because modelMap was never initialized", new Object[0]);
            return null;
        }
        int iF = 0;
        for (Ib.a aVar3 : map.keySet()) {
            if (aVar3.f(aVar) > iF) {
                iF = aVar3.f(aVar);
                aVar2 = aVar3;
            }
        }
        if (aVar2 != null) {
            Jb.d.a("ModelSpecificDistanceCalculator", "found a match with score %s", Integer.valueOf(iF));
            Jb.d.a("ModelSpecificDistanceCalculator", "Finding best distance calculator for %s, %s, %s, %s", aVar2.e(), aVar2.b(), aVar2.d(), aVar2.c());
            this.f3062d = aVar2;
        } else {
            this.f3062d = this.f3060b;
            Jb.d.f("ModelSpecificDistanceCalculator", "Cannot find match for this device.  Using default", new Object[0]);
        }
        return this.f3059a.get(this.f3062d);
    }

    private void k() {
        try {
            g(p("model-distance-calculations.json"));
        } catch (Exception e10) {
            this.f3059a = new HashMap();
            Jb.d.c(e10, "ModelSpecificDistanceCalculator", "Cannot build model distance calculations", new Object[0]);
        }
    }

    private void l() throws Throwable {
        boolean zM;
        if (this.f3064f != null) {
            zM = m();
            if (!zM) {
                n();
            }
        } else {
            zM = false;
        }
        if (!zM) {
            k();
        }
        this.f3061c = j(this.f3063e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean m() throws Throwable {
        FileInputStream fileInputStream;
        File file = new File(this.f3065g.getFilesDir(), "model-distance-calculations.json");
        StringBuilder sb2 = new StringBuilder();
        BufferedReader bufferedReader = null;
        try {
            try {
                fileInputStream = new FileInputStream(file);
                try {
                    BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(fileInputStream));
                    while (true) {
                        try {
                            String line = bufferedReader2.readLine();
                            if (line != null) {
                                sb2.append(line);
                                sb2.append("\n");
                            } else {
                                try {
                                    break;
                                } catch (Exception unused) {
                                }
                            }
                        } catch (FileNotFoundException unused2) {
                            bufferedReader = bufferedReader2;
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (Exception unused3) {
                                }
                            }
                            if (fileInputStream != null) {
                                try {
                                    fileInputStream.close();
                                } catch (Exception unused4) {
                                }
                            }
                            return false;
                        } catch (IOException e10) {
                            e = e10;
                            bufferedReader = bufferedReader2;
                            Jb.d.c(e, "ModelSpecificDistanceCalculator", "Cannot open distance model file %s", file);
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (Exception unused5) {
                                }
                            }
                            if (fileInputStream != null) {
                                try {
                                    fileInputStream.close();
                                } catch (Exception unused6) {
                                }
                            }
                            return false;
                        } catch (Throwable th) {
                            th = th;
                            bufferedReader = bufferedReader2;
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (Exception unused7) {
                                }
                            }
                            if (fileInputStream == null) {
                                throw th;
                            }
                            try {
                                fileInputStream.close();
                                throw th;
                            } catch (Exception unused8) {
                                throw th;
                            }
                        }
                    }
                    bufferedReader2.close();
                    try {
                        fileInputStream.close();
                    } catch (Exception unused9) {
                    }
                    try {
                        h(sb2.toString());
                        return true;
                    } catch (JSONException e11) {
                        Jb.d.c(e11, "ModelSpecificDistanceCalculator", "Cannot update distance models from online database at %s with JSON: %s", this.f3064f, sb2.toString());
                        return false;
                    }
                } catch (FileNotFoundException unused10) {
                } catch (IOException e12) {
                    e = e12;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (FileNotFoundException unused11) {
            fileInputStream = null;
        } catch (IOException e13) {
            e = e13;
            fileInputStream = null;
        } catch (Throwable th3) {
            th = th3;
            fileInputStream = null;
        }
    }

    @TargetApi(11)
    private void n() {
        if (this.f3065g.checkCallingOrSelfPermission("android.permission.INTERNET") != 0) {
            Jb.d.f("ModelSpecificDistanceCalculator", "App has no android.permission.INTERNET permission.  Cannot check for distance model updates", new Object[0]);
        } else {
            new f(this.f3065g, this.f3064f, new a()).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean o(String str) {
        FileOutputStream fileOutputStreamOpenFileOutput = null;
        try {
            try {
                fileOutputStreamOpenFileOutput = this.f3065g.openFileOutput("model-distance-calculations.json", 0);
                fileOutputStreamOpenFileOutput.write(str.getBytes());
                fileOutputStreamOpenFileOutput.close();
                try {
                    fileOutputStreamOpenFileOutput.close();
                } catch (Exception unused) {
                }
                Jb.d.d("ModelSpecificDistanceCalculator", "Successfully saved new distance model file", new Object[0]);
                return true;
            } catch (Throwable th) {
                if (fileOutputStreamOpenFileOutput != null) {
                    try {
                        fileOutputStreamOpenFileOutput.close();
                    } catch (Exception unused2) {
                    }
                }
                throw th;
            }
        } catch (Exception e10) {
            Jb.d.g(e10, "ModelSpecificDistanceCalculator", "Cannot write updated distance model to local storage", new Object[0]);
            if (fileOutputStreamOpenFileOutput != null) {
                try {
                    fileOutputStreamOpenFileOutput.close();
                } catch (Exception unused3) {
                }
            }
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0088  */
    /* JADX WARN: Code duplicated, block: B:25:0x008d  */
    private String p(String str) throws Throwable {
        InputStream resourceAsStream;
        StringBuilder sb2 = new StringBuilder();
        BufferedReader bufferedReader = null;
        try {
            resourceAsStream = e.class.getResourceAsStream("/" + str);
            if (resourceAsStream == null) {
                try {
                    resourceAsStream = getClass().getClassLoader().getResourceAsStream("/" + str);
                } catch (Throwable th) {
                    th = th;
                    if (bufferedReader != null) {
                        bufferedReader.close();
                    }
                    if (resourceAsStream != null) {
                        resourceAsStream.close();
                    }
                    throw th;
                }
            }
            if (resourceAsStream == null) {
                throw new RuntimeException("Cannot load resource at " + str);
            }
            BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(resourceAsStream, "UTF-8"));
            try {
                for (String line = bufferedReader2.readLine(); line != null; line = bufferedReader2.readLine()) {
                    sb2.append(line);
                    sb2.append('\n');
                }
                bufferedReader2.close();
                resourceAsStream.close();
                return sb2.toString();
            } catch (Throwable th2) {
                bufferedReader = bufferedReader2;
                th = th2;
                if (bufferedReader != null) {
                    bufferedReader.close();
                }
                if (resourceAsStream != null) {
                    resourceAsStream.close();
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            resourceAsStream = null;
        }
    }

    @Override // Ib.c
    public double a(int i10, double d10) {
        c cVar = this.f3061c;
        if (cVar != null) {
            return cVar.a(i10, d10);
        }
        Jb.d.f("ModelSpecificDistanceCalculator", "distance calculator has not been set", new Object[0]);
        return -1.0d;
    }

    void h(String str) throws JSONException {
        this.f3066h.lock();
        try {
            g(str);
        } finally {
            this.f3066h.unlock();
        }
    }

    c j(Ib.a aVar) {
        this.f3066h.lock();
        try {
            return i(aVar);
        } finally {
            this.f3066h.unlock();
        }
    }

    public e(Context context, String str, Ib.a aVar) throws Throwable {
        this.f3064f = null;
        this.f3066h = new ReentrantLock();
        this.f3063e = aVar;
        this.f3064f = str;
        this.f3065g = context;
        l();
        this.f3061c = j(aVar);
    }
}
