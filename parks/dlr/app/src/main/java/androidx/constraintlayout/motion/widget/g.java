package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.util.Xml;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public class g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static HashMap<String, Constructor<? extends d>> f6560b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private HashMap<Integer, ArrayList<d>> f6561a = new HashMap<>();

    static {
        HashMap<String, Constructor<? extends d>> map = new HashMap<>();
        f6560b = map;
        try {
            map.put("KeyAttribute", e.class.getConstructor(null));
            f6560b.put("KeyPosition", h.class.getConstructor(null));
            f6560b.put("KeyCycle", f.class.getConstructor(null));
            f6560b.put("KeyTimeCycle", j.class.getConstructor(null));
            f6560b.put("KeyTrigger", k.class.getConstructor(null));
        } catch (NoSuchMethodException unused) {
        }
    }

    public g() {
    }

    public void a(m mVar) {
        ArrayList<d> arrayList = this.f6561a.get(-1);
        if (arrayList != null) {
            mVar.b(arrayList);
        }
    }

    public void b(m mVar) {
        ArrayList<d> arrayList = this.f6561a.get(Integer.valueOf(mVar.f6644c));
        if (arrayList != null) {
            mVar.b(arrayList);
        }
        ArrayList<d> arrayList2 = this.f6561a.get(-1);
        if (arrayList2 != null) {
            for (d dVar : arrayList2) {
                if (dVar.f(((ConstraintLayout.b) mVar.f6643b.getLayoutParams()).f6852c0)) {
                    mVar.a(dVar);
                }
            }
        }
    }

    public void c(d dVar) {
        if (!this.f6561a.containsKey(Integer.valueOf(dVar.f6517b))) {
            this.f6561a.put(Integer.valueOf(dVar.f6517b), new ArrayList<>());
        }
        ArrayList<d> arrayList = this.f6561a.get(Integer.valueOf(dVar.f6517b));
        if (arrayList != null) {
            arrayList.add(dVar);
        }
    }

    public ArrayList<d> d(int i6) {
        return this.f6561a.get(Integer.valueOf(i6));
    }

    public g(Context context, XmlPullParser xmlPullParser) {
        HashMap<String, androidx.constraintlayout.widget.a> map;
        HashMap<String, androidx.constraintlayout.widget.a> map2;
        try {
            int eventType = xmlPullParser.getEventType();
            d dVar = null;
            while (eventType != 1) {
                if (eventType != 2) {
                    if (eventType == 3 && "KeyFrameSet".equals(xmlPullParser.getName())) {
                        return;
                    }
                } else {
                    String name = xmlPullParser.getName();
                    if (f6560b.containsKey(name)) {
                        try {
                            Constructor<? extends d> constructor = f6560b.get(name);
                            if (constructor != null) {
                                d dVarNewInstance = constructor.newInstance(null);
                                try {
                                    dVarNewInstance.e(context, Xml.asAttributeSet(xmlPullParser));
                                    c(dVarNewInstance);
                                } catch (Exception unused) {
                                }
                                dVar = dVarNewInstance;
                            } else {
                                throw new NullPointerException("Keymaker for " + name + " not found");
                            }
                        } catch (Exception unused2) {
                        }
                    } else if (name.equalsIgnoreCase("CustomAttribute")) {
                        if (dVar != null && (map2 = dVar.f6520e) != null) {
                            androidx.constraintlayout.widget.a.i(context, xmlPullParser, map2);
                        }
                    } else if (name.equalsIgnoreCase("CustomMethod") && dVar != null && (map = dVar.f6520e) != null) {
                        androidx.constraintlayout.widget.a.i(context, xmlPullParser, map);
                    }
                }
                eventType = xmlPullParser.next();
            }
        } catch (IOException e6) {
            e6.printStackTrace();
        } catch (XmlPullParserException e7) {
            e7.printStackTrace();
        }
    }
}
