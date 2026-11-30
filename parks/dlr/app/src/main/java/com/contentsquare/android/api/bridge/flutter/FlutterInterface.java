package com.contentsquare.android.api.bridge.flutter;

import ak.gh;
import ak.i0;
import ak.th;
import ak.wd;
import ak.xc;
import ak.y9;
import android.app.Activity;
import android.view.View;
import com.contentsquare.android.internal.features.initialize.ContentsquareModule;
import com.contentsquare.proto.sessionreplay.v1.SessionRecordingV1$Event;
import com.google.protobuf.n0;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class FlutterInterface {
    private static final String FLUTTER_VIEW = "FlutterView";
    private static final String PARSING_ERROR_MESSAGE = "Error while parsing %s";
    private static final cj.c LOGGER = new cj.c("FlutterInterface");
    static a sBridgeEventProcessorNonStatic = new a();
    private static boolean sIsFirstFlutterEventAdded = false;
    static c sFlutterBridgeSrEventProcessor = new c();

    public static class a {
        public void a(String str, JSONObject jSONObject) {
            ContentsquareModule contentsquareModuleB;
            Activity activity;
            if (gh.e == null) {
                gh.e = new gh();
            }
            gh ghVar = gh.e;
            if ((ghVar.c == null || !str.equals(ghVar.b)) && (contentsquareModuleB = ContentsquareModule.b()) != null && (activity = contentsquareModuleB.d().a.get()) != null) {
                ghVar.b = str;
                ghVar.a(activity, str);
            }
            i0 i0Var = ghVar.c;
            if (i0Var != null) {
                ghVar.a.d(th.a.a(jSONObject, i0Var));
            }
        }
    }

    @SafeVarargs
    public static void excludeExternalView(Class<? extends View>... clsArr) {
        xc.c(clsArr);
    }

    public static boolean isFirstFlutterEventAdded() {
        return sIsFirstFlutterEventAdded;
    }

    public static void registerExternalView(View view, com.contentsquare.android.api.bridge.flutter.a aVar) {
        WeakHashMap<View, com.contentsquare.android.api.bridge.flutter.a> weakHashMap = y9.h;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(aVar, "externalViewGraphListener");
        y9.h.put(view, aVar);
    }

    public static void sendCrashReports(List<byte[]> list) {
        wj.b bVarI = wj.b.i();
        pi.a aVarF = pi.a.f();
        qi.a aVar = aVarF != null ? new qi.a(aVarF.getPreferencesStore()) : null;
        if (bVarI == null || aVar == null) {
            LOGGER.h("Unable to initialize flutter crash processor");
        } else {
            new e(new d(aVar, bVarI)).b(list);
        }
    }

    public static void sendEvent(String str) {
        LOGGER.f("sendEvent: " + str);
        try {
            sBridgeEventProcessorNonStatic.a(FLUTTER_VIEW, new JSONObject(str));
        } catch (JSONException e) {
            wd.a(LOGGER, "Send event error while parsing json string", e);
        }
    }

    public static void sendSessionReplayProtoDataList(List<byte[]> list) {
        ArrayList arrayList = new ArrayList();
        for (byte[] bArr : list) {
            try {
                arrayList.add(SessionRecordingV1$Event.t(bArr));
            } catch (n0 e) {
                wd.a(LOGGER, "Send error while parsing proto data at  index: " + list.indexOf(bArr), e);
            }
        }
        sFlutterBridgeSrEventProcessor.a(arrayList);
    }

    public static void setsIsFirstFlutterEventAdded(boolean z) {
        sIsFirstFlutterEventAdded = z;
    }

    public static void unRegisterExternalView(View view) {
        WeakHashMap<View, com.contentsquare.android.api.bridge.flutter.a> weakHashMap = y9.h;
        Intrinsics.checkNotNullParameter(view, "view");
        y9.h.remove(view);
    }
}
