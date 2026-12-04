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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public class e implements c {
    Map<Ib.a, c> a;
    private Ib.a b;
    private c c;
    private Ib.a d;
    private Ib.a e;
    private String f;
    private Context g;
    private final ReentrantLock h;

    /* JADX INFO: compiled from: ModelSpecificDistanceCalculator.java */
    class a implements f.a {
        a() {
        }

        @Override // Ib.f.a
        public void a(String str, Exception exc, int i) throws Throwable {
            if (exc != null) {
                Jb.d.f("ModelSpecificDistanceCalculator", "Cannot updated distance models from online database at %s", exc, e.this.f);
                return;
            }
            if (i != 200) {
                Jb.d.f("ModelSpecificDistanceCalculator", "Cannot updated distance models from online database at %s due to HTTP status code %s", e.this.f, Integer.valueOf(i));
                return;
            }
            Jb.d.a("ModelSpecificDistanceCalculator", "Successfully downloaded distance models from online database", new Object[0]);
            try {
                e.this.h(str);
                if (e.this.o(str)) {
                    e.this.m();
                    e eVar = e.this;
                    eVar.c = eVar.j(eVar.e);
                    Jb.d.d("ModelSpecificDistanceCalculator", "Successfully updated distance model with latest from online database", new Object[0]);
                }
            } catch (JSONException e) {
                Jb.d.g(e, "ModelSpecificDistanceCalculator", "Cannot parse json from downloaded distance model", new Object[0]);
            }
        }
    }

    public e(Context context, String str) {
        this(context, str, Ib.a.a());
    }

    private void g(String str) throws JSONException {
        HashMap map = new HashMap();
        JSONArray jSONArray = new JSONObject(str).getJSONArray("models");
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i);
            boolean z = jSONObject.has("default") ? jSONObject.getBoolean("default") : false;
            double d = jSONObject.getDouble("coefficient1");
            double d2 = jSONObject.getDouble("coefficient2");
            double d3 = jSONObject.getDouble("coefficient3");
            String string = jSONObject.getString("version");
            String string2 = jSONObject.getString("build_number");
            String string3 = jSONObject.getString("model");
            String string4 = jSONObject.getString("manufacturer");
            b bVar = new b(d, d2, d3);
            Ib.a aVar = new Ib.a(string, string2, string3, string4);
            map.put(aVar, bVar);
            if (z) {
                this.b = aVar;
            }
        }
        this.a = map;
    }

    private c i(Ib.a aVar) {
        Jb.d.a("ModelSpecificDistanceCalculator", "Finding best distance calculator for %s, %s, %s, %s", aVar.e(), aVar.b(), aVar.d(), aVar.c());
        Map<Ib.a, c> map = this.a;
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
            this.d = aVar2;
        } else {
            this.d = this.b;
            Jb.d.f("ModelSpecificDistanceCalculator", "Cannot find match for this device.  Using default", new Object[0]);
        }
        return this.a.get(this.d);
    }

    private void k() {
        try {
            g(p("model-distance-calculations.json"));
        } catch (Exception e) {
            this.a = new HashMap();
            Jb.d.c(e, "ModelSpecificDistanceCalculator", "Cannot build model distance calculations", new Object[0]);
        }
    }

    private void l() throws Throwable {
        boolean zM;
        if (this.f != null) {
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
        this.c = j(this.e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean m() throws Throwable {
        FileInputStream fileInputStream;
        File file = new File(this.g.getFilesDir(), "model-distance-calculations.json");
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
                        } catch (IOException e) {
                            e = e;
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
                    } catch (JSONException e2) {
                        Jb.d.c(e2, "ModelSpecificDistanceCalculator", "Cannot update distance models from online database at %s with JSON: %s", this.f, sb2.toString());
                        return false;
                    }
                } catch (FileNotFoundException unused10) {
                } catch (IOException e3) {
                    e = e3;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (FileNotFoundException unused11) {
            fileInputStream = null;
        } catch (IOException e4) {
            e = e4;
            fileInputStream = null;
        } catch (Throwable th3) {
            th = th3;
            fileInputStream = null;
        }
    }

    @TargetApi(11)
    private void n() {
        if (this.g.checkCallingOrSelfPermission("android.permission.INTERNET") != 0) {
            Jb.d.f("ModelSpecificDistanceCalculator", "App has no android.permission.INTERNET permission.  Cannot check for distance model updates", new Object[0]);
        } else {
            new f(this.g, this.f, new a()).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean o(String str) {
        FileOutputStream fileOutputStreamOpenFileOutput = null;
        try {
            try {
                fileOutputStreamOpenFileOutput = this.g.openFileOutput("model-distance-calculations.json", 0);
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
        } catch (Exception e) {
            Jb.d.g(e, "ModelSpecificDistanceCalculator", "Cannot write updated distance model to local storage", new Object[0]);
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
    public double a(int i, double d) {
        c cVar = this.c;
        if (cVar != null) {
            return cVar.a(i, d);
        }
        Jb.d.f("ModelSpecificDistanceCalculator", "distance calculator has not been set", new Object[0]);
        return -1.0d;
    }

    void h(String str) throws JSONException {
        this.h.lock();
        try {
            g(str);
        } finally {
            this.h.unlock();
        }
    }

    c j(Ib.a aVar) {
        this.h.lock();
        try {
            return i(aVar);
        } finally {
            this.h.unlock();
        }
    }

    public e(Context context, String str, Ib.a aVar) throws Throwable {
        this.f = null;
        this.h = new ReentrantLock();
        this.e = aVar;
        this.f = str;
        this.g = context;
        l();
        this.c = j(aVar);
    }
}
