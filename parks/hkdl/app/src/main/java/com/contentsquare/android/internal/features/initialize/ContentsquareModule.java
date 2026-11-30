package com.contentsquare.android.internal.features.initialize;

import aj.c;
import aj.d;
import android.app.Application;
import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import ni.a;
import yj.bl;
import yj.jb;
import yj.pl;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class ContentsquareModule {
    public static c a = new c("ContentsquareModule");
    public static ContentsquareModule b;
    private static bl sCaptureTouchEvent;
    private static jb sLiveActivityProvider;
    private static d sLoggerLevelChooser;
    private static pl sSessionReplayProperties;

    public ContentsquareModule(Context context) {
        a aVarH = a.h(context);
        Intrinsics.checkNotNullParameter(context, "context");
        jb jbVar = jb.b;
        if (jbVar == null) {
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
            jbVar = new jb((Application) applicationContext);
            jb.b = jbVar;
        }
        sLiveActivityProvider = jbVar;
        sCaptureTouchEvent = new bl();
        sLoggerLevelChooser = new d(new d.a(), aVarH.getPreferencesStore(), context);
        sSessionReplayProperties = new pl(aVarH.getPreferencesStore(), aVarH.getConfiguration());
    }

    public static ContentsquareModule b() {
        return b;
    }

    public static ContentsquareModule c(Context context) {
        if (b == null) {
            b = new ContentsquareModule(context);
            a.f("ContentsquareModule singleton is now initialized.");
        }
        return b;
    }

    public bl a() {
        return sCaptureTouchEvent;
    }

    public jb d() {
        return sLiveActivityProvider;
    }

    public pl e() {
        return sSessionReplayProperties;
    }
}
