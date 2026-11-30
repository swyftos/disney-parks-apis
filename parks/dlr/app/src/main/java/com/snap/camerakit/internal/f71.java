package com.snap.camerakit.internal;

import android.content.Context;
import android.opengl.EGLContext;
import android.os.Build;
import com.looksery.sdk.DefaultEglContextChecker;
import com.looksery.sdk.DeviceClass;
import com.looksery.sdk.DeviceMotionTracker;
import com.looksery.sdk.EglContextChecker;
import com.looksery.sdk.LSCoreManagerWrapper;
import com.looksery.sdk.RenderDriver;
import com.looksery.sdk.Trackers;
import com.looksery.sdk.audio.AudioServices;
import com.looksery.sdk.domain.CoreConfiguration;
import com.looksery.sdk.domain.CrashCrumb;
import com.looksery.sdk.domain.InvocationDeviceType;
import com.looksery.sdk.domain.RecordingState;
import com.looksery.sdk.domain.ResourcesInitMode;
import com.looksery.sdk.exception.LookseryOutOfMemoryException;
import com.looksery.sdk.exception.LookseryOutOfOpenGlMemoryException;
import com.looksery.sdk.exception.LookserySdkException;
import com.looksery.sdk.io.LensCoreResources;
import com.looksery.sdk.io.ResourceResolver;
import com.looksery.sdk.listener.CryptographyDelegate;
import com.looksery.sdk.listener.LookseryNativeExceptionListener;
import com.looksery.sdk.media.DefaultVideoCodecFactory;
import com.looksery.sdk.media.SequentialVideoStream;
import com.looksery.sdk.media.SequentialVideoStreamFactory;
import com.looksery.sdk.media.VideoWriter;
import com.looksery.sdk.media.VideoWriterFactory;
import com.snap.camerakit.common.Consumer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class f71 extends ec2 implements hx {
    public final /* synthetic */ Context b;
    public final /* synthetic */ lk c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ gz0 e;
    public final /* synthetic */ jq0 f;
    public final /* synthetic */ vl5 g;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ ap1 i;
    public final /* synthetic */ boolean j;
    public final /* synthetic */ c54 k;
    public final /* synthetic */ et4 l;
    public final /* synthetic */ hc m;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ boolean o;
    public final /* synthetic */ g53 p;
    public final /* synthetic */ boolean q;
    public final /* synthetic */ Consumer r;
    public final /* synthetic */ Context s;
    public final /* synthetic */ fc2 t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f71(Context context, lk lkVar, boolean z, gz0 gz0Var, jq0 jq0Var, vl5 vl5Var, boolean z2, ap1 ap1Var, boolean z3, c54 c54Var, et4 et4Var, hc hcVar, boolean z4, boolean z5, g53 g53Var, boolean z6, Consumer consumer, Context context2, fc2 fc2Var) {
        super(1);
        cv2 cv2Var = cv2.a;
        this.b = context;
        this.c = lkVar;
        this.d = z;
        this.e = gz0Var;
        this.f = jq0Var;
        this.g = vl5Var;
        this.h = z2;
        this.i = ap1Var;
        this.j = z3;
        this.k = c54Var;
        this.l = et4Var;
        this.m = hcVar;
        this.n = z4;
        this.o = z5;
        this.p = g53Var;
        this.q = z6;
        this.r = consumer;
        this.s = context2;
        this.t = fc2Var;
    }

    public static final EglContextChecker c(EGLContext eGLContext) {
        vc0.j(eGLContext, "it");
        return new DefaultEglContextChecker("LSCoreManagerWrapper", eGLContext);
    }

    public static final SequentialVideoStream f(String str) {
        return null;
    }

    public static final VideoWriter g(String str, int i, int i2) {
        return null;
    }

    public static final void h(RenderDriver renderDriver) {
        vc0.j(renderDriver, "$this_run");
        renderDriver.stop();
    }

    public static final void i(fc2 fc2Var, LookserySdkException lookserySdkException) {
        fw ebVar;
        vc0.j(fc2Var, "$nativeExceptionHandler");
        fu0.a.d("DefaultLensCore", lookserySdkException, "%s was thrown", lookserySdkException.getExceptionName());
        if (lookserySdkException instanceof LookseryOutOfOpenGlMemoryException) {
            ebVar = new ql(lookserySdkException, n60.a(lookserySdkException));
        } else {
            ebVar = lookserySdkException instanceof LookseryOutOfMemoryException ? new eb(lookserySdkException, n60.a(lookserySdkException)) : new n1(lookserySdkException, n60.a(lookserySdkException));
        }
        fc2Var.a(ebVar);
    }

    @Override // com.snap.camerakit.internal.hx
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final LSCoreManagerWrapper a(gb2 gb2Var) {
        vc0.j(gb2Var, "lensCore");
        Context context = this.b;
        vc0.i(context, "applicationContext");
        ResourceResolver resolver = LensCoreResources.getResolver();
        vc0.i(resolver, "getResolver()");
        i40 i40Var = new i40(context, resolver, Build.VERSION.SDK_INT >= 31 ? this.c.read().a(ev1.LENSES_ENABLE_HDR_TO_SDR_TONE_MAPPING) : false);
        CoreConfiguration.CoreConfigurationBuilder invocationDeviceType = new CoreConfiguration.CoreConfigurationBuilder(this.b).setResourcesInitMode(this.d ? ResourcesInitMode.Lazy : ResourcesInitMode.Prefetch).setDisableTracking(false).setExternalFaceDetectorFactory(new y20(this.e, this.c)).setInstrumentationDelegatesFactory(cv2.a).setVideoCodecFactory(new DefaultVideoCodecFactory(new VideoWriterFactory() { // from class: com.snap.camerakit.internal.a71
            public final VideoWriter createVideoWriter(String str, int i, int i2) {
                return f71.g(str, i, i2);
            }
        }, i40Var, new SequentialVideoStreamFactory() { // from class: com.snap.camerakit.internal.b71
            public final SequentialVideoStream createVideoStream(String str) {
                return f71.f(str);
            }
        })).setExperimentProvider(new io(this.c)).setConfigurationProvider(new be(this.c)).setInvocationDeviceType(InvocationDeviceType.ANDROID);
        jq0 jq0Var = this.f;
        if (jq0Var != null) {
            invocationDeviceType.setDocumentsPath(jq0Var.a).setCachePath(jq0Var.b).setUserDataPath(jq0Var.c);
        }
        if (this.c.read().a(ev1.LENSES_EGL_CONTEXT_CHECK_ENABLED)) {
            invocationDeviceType.setEglContextCheckerFactory(new EglContextChecker.Factory() { // from class: com.snap.camerakit.internal.c71
                public final EglContextChecker create(EGLContext eGLContext) {
                    return f71.c(eGLContext);
                }
            });
        }
        gb2Var.d.a(((ku5) this.g).b());
        CoreConfiguration coreConfigurationBuild = invocationDeviceType.build();
        LSCoreManagerWrapper lSCoreManagerWrapper = new LSCoreManagerWrapper(this.b, coreConfigurationBuild);
        boolean z = this.h;
        ap1 ap1Var = this.i;
        boolean z2 = this.j;
        c54 c54Var = this.k;
        et4 et4Var = this.l;
        hc hcVar = this.m;
        boolean z3 = this.n;
        boolean z4 = this.o;
        g53 g53Var = this.p;
        boolean z5 = this.q;
        Consumer consumer = this.r;
        Context context2 = this.s;
        final fc2 fc2Var = this.t;
        Context context3 = this.b;
        lSCoreManagerWrapper.printOpenGLVersion();
        boolean z6 = true;
        lSCoreManagerWrapper.setShouldCatchNativeExceptions(true);
        lSCoreManagerWrapper.enableOutputTexturesCaching(z);
        lSCoreManagerWrapper.setAsyncTrackingMode(ap1Var.a);
        lSCoreManagerWrapper.setInitialisationAsync(ap1Var.b);
        lSCoreManagerWrapper.cacheTrackingDataByTimestamp(ap1Var.c);
        lSCoreManagerWrapper.setUseTimestampAsCurrentTime(ap1Var.d);
        lSCoreManagerWrapper.setIsPostCapture(ap1Var.e);
        lSCoreManagerWrapper.setIsTranscodingVideo(ap1Var.f);
        if (ap1Var.h) {
            lSCoreManagerWrapper.setDeviceOrientationProvider(Trackers.deviceOrientationProvider(context2));
        }
        lSCoreManagerWrapper.setClearOutputTextureAlpha(!ap1Var.g);
        lSCoreManagerWrapper.setNativeExceptionListener(new LookseryNativeExceptionListener() { // from class: com.snap.camerakit.internal.d71
            public final void onExceptionInNativeCode(LookserySdkException lookserySdkException) {
                f71.i(fc2Var, lookserySdkException);
            }
        });
        lSCoreManagerWrapper.setDeviceClass(DeviceClass.HIGH_END);
        lSCoreManagerWrapper.setRecordingState(ap1Var.e ? RecordingState.PHOTO : RecordingState.PREVIEW);
        if (z2) {
            lSCoreManagerWrapper.setScenariumAudioPlaybackService(uo4.a);
        } else {
            ResourceResolver resolver2 = LensCoreResources.getResolver();
            vc0.i(context3, "applicationContext");
            vc0.i(resolver2, "it");
            lSCoreManagerWrapper.setScenariumAudioPlaybackService(AudioServices.scenariumPlaybackService(resolver2, new ww2(context3, resolver2)));
        }
        if (c54Var != null) {
            CrashCrumb[] crashCrumbArrPickRecentCrashCrumbs = lSCoreManagerWrapper.pickRecentCrashCrumbs();
            vc0.i(crashCrumbArrPickRecentCrashCrumbs, "pickRecentCrashCrumbs()");
            int i = 0;
            for (int length = crashCrumbArrPickRecentCrashCrumbs.length; i < length; length = length) {
                CrashCrumb crashCrumb = crashCrumbArrPickRecentCrashCrumbs[i];
                String str = crashCrumb.activeLensId;
                boolean z7 = z6;
                vc0.i(str, "crumb.activeLensId");
                CrashCrumb[] crashCrumbArr = crashCrumbArrPickRecentCrashCrumbs;
                kw0 tb0Var = (str.length() == 0 || str.equals("<null>")) ? sl0.a : new tb0(str);
                String str2 = crashCrumb.upcomingLensId;
                vc0.i(str2, "crumb.upcomingLensId");
                kw0 tb0Var2 = (str2.length() == 0 || str2.equals("<null>")) ? sl0.a : new tb0(str2);
                long jA = c54Var.c.a(TimeUnit.MILLISECONDS);
                c54Var.a.a(new ur4("lens.flag_still_set", jA, 1L));
                c54Var.b.a(new rn3(b61.a(tb0Var), b61.a(tb0Var2), jA));
                i++;
                z6 = z7;
                crashCrumbArrPickRecentCrashCrumbs = crashCrumbArr;
            }
        }
        lSCoreManagerWrapper.setCryptographyDelegate((CryptographyDelegate) et4Var.getValue());
        Iterable iterable = (Iterable) hcVar.a();
        ArrayList arrayList = new ArrayList(t26.e(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add((ik2) ((hx) it.next()).a(gb2Var));
        }
        nh2 nh2Var = gb2Var.w;
        vc0.g(nh2Var, "null cannot be cast to non-null type com.snap.camerakit.lenses.core.DefaultTextInputProcessor");
        ArrayList arrayList2 = new ArrayList(arrayList.size() + 1);
        arrayList2.addAll(arrayList);
        arrayList2.add((nw3) nh2Var);
        lSCoreManagerWrapper.setUriListener(new kq5(gb2Var, arrayList2));
        lSCoreManagerWrapper.setFrameTimestampCorrectionEnabled(z3);
        if (z4) {
            lSCoreManagerWrapper.setDeviceMotionTracker((DeviceMotionTracker) g53Var.a());
        }
        lSCoreManagerWrapper.setRestartTrackersOnNewLenses(!z5);
        final RenderDriver renderDriver = coreConfigurationBuild.getRenderDriver();
        if (renderDriver != null) {
            gb2Var.d.a(gc0.i(new jz4() { // from class: com.snap.camerakit.internal.e71
                @Override // com.snap.camerakit.internal.jz4
                public final void run() {
                    f71.h(renderDriver);
                }
            }));
            renderDriver.start();
        }
        if (consumer != null) {
            lSCoreManagerWrapper.setAnalyticsListener(new vf4(consumer));
        }
        return lSCoreManagerWrapper;
    }
}
