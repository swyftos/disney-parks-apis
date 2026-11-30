package com.contentsquare.proto.sessionreplay.v1;

import com.couchbase.lite.internal.core.C4Constants;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.kotlin.ProtoDslMarker;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@ProtoDslMarker
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 &2\u00020\u0001:\u0001\u0007B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\tR$\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00118G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R$\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\u00178G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR$\u0010\"\u001a\u00020\u001d2\u0006\u0010\u000b\u001a\u00020\u001d8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R$\u0010(\u001a\u00020#2\u0006\u0010\u000b\u001a\u00020#8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R$\u0010.\u001a\u00020)2\u0006\u0010\u000b\u001a\u00020)8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R$\u00104\u001a\u00020/2\u0006\u0010\u000b\u001a\u00020/8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b0\u00101\"\u0004\b2\u00103R$\u0010:\u001a\u0002052\u0006\u0010\u000b\u001a\u0002058G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b6\u00107\"\u0004\b8\u00109R$\u0010@\u001a\u00020;2\u0006\u0010\u000b\u001a\u00020;8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R$\u0010F\u001a\u00020A2\u0006\u0010\u000b\u001a\u00020A8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER$\u0010L\u001a\u00020G2\u0006\u0010\u000b\u001a\u00020G8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR$\u0010R\u001a\u00020M2\u0006\u0010\u000b\u001a\u00020M8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR$\u0010X\u001a\u00020S2\u0006\u0010\u000b\u001a\u00020S8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR$\u0010^\u001a\u00020Y2\u0006\u0010\u000b\u001a\u00020Y8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R$\u0010d\u001a\u00020_2\u0006\u0010\u000b\u001a\u00020_8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR$\u0010j\u001a\u00020e2\u0006\u0010\u000b\u001a\u00020e8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bf\u0010g\"\u0004\bh\u0010iR$\u0010p\u001a\u00020k2\u0006\u0010\u000b\u001a\u00020k8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bl\u0010m\"\u0004\bn\u0010o¨\u0006q"}, d2 = {"Lcom/contentsquare/proto/sessionreplay/v1/g;", C4Constants.LogDomain.DEFAULT, "Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$Event$a;", "_builder", "<init>", "(Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$Event$a;)V", "Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$Event;", "a", "()Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$Event;", "Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$Event$a;", "Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$InsertionMutation;", "value", "getInsertionMutation", "()Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$InsertionMutation;", "h", "(Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$InsertionMutation;)V", "insertionMutation", "Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$RemovalMutation;", "getRemovalMutation", "()Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$RemovalMutation;", "n", "(Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$RemovalMutation;)V", "removalMutation", "Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$StyleMutation;", "getStyleMutation", "()Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$StyleMutation;", "p", "(Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$StyleMutation;)V", "styleMutation", "Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$TouchGesture;", "getTouchGesture", "()Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$TouchGesture;", "q", "(Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$TouchGesture;)V", "touchGesture", "Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$AppStateChange;", "getAppStateChange", "()Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$AppStateChange;", "b", "(Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$AppStateChange;)V", "appStateChange", "Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$ScreenView;", "getScreenView", "()Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$ScreenView;", "o", "(Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$ScreenView;)V", "screenView", "Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$EndOfScreenView;", "getEndOfScreenView", "()Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$EndOfScreenView;", "f", "(Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$EndOfScreenView;)V", "endOfScreenView", "Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$RecordingStart;", "getRecordingStart", "()Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$RecordingStart;", "m", "(Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$RecordingStart;)V", "recordingStart", "Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$QualitySettingsApplied;", "getQualitySettingsApplied", "()Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$QualitySettingsApplied;", "l", "(Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$QualitySettingsApplied;)V", "qualitySettingsApplied", "Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$NetworkRequestMetric;", "getNetworkRequestMetric", "()Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$NetworkRequestMetric;", "j", "(Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$NetworkRequestMetric;)V", "networkRequestMetric", "Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$WebviewEvent;", "getWebviewEvent", "()Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$WebviewEvent;", "r", "(Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$WebviewEvent;)V", "webviewEvent", "Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$OnlineAssets;", "getOnlineAssets", "()Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$OnlineAssets;", "k", "(Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$OnlineAssets;)V", "onlineAssets", "Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$Gesture;", "getGesture", "()Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$Gesture;", "g", "(Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$Gesture;)V", "gesture", "Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$Crash;", "getCrash", "()Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$Crash;", "d", "(Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$Crash;)V", "crash", "Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$AssetHashes;", "getAssetHashes", "()Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$AssetHashes;", "c", "(Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$AssetHashes;)V", "assetHashes", "Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$JsError;", "getJsError", "()Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$JsError;", "i", "(Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$JsError;)V", "jsError", "Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$CustomError;", "getCustomError", "()Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$CustomError;", "e", "(Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$CustomError;)V", "customError", "core_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class g {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final SessionRecordingV1$Event.a _builder;

    /* JADX INFO: renamed from: com.contentsquare.proto.sessionreplay.v1.g$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/contentsquare/proto/sessionreplay/v1/g$a;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$Event$a;", "builder", "Lcom/contentsquare/proto/sessionreplay/v1/g;", "a", "(Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$Event$a;)Lcom/contentsquare/proto/sessionreplay/v1/g;", "core_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @PublishedApi
        public final /* synthetic */ g a(SessionRecordingV1$Event.a builder) {
            Intrinsics.checkNotNullParameter(builder, "builder");
            return new g(builder, null);
        }

        private Companion() {
        }
    }

    public /* synthetic */ g(SessionRecordingV1$Event.a aVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar);
    }

    @PublishedApi
    public final /* synthetic */ SessionRecordingV1$Event a() {
        GeneratedMessageLite generatedMessageLiteG = this._builder.g();
        Intrinsics.checkNotNullExpressionValue(generatedMessageLiteG, "_builder.build()");
        return (SessionRecordingV1$Event) generatedMessageLiteG;
    }

    @JvmName(name = "setAppStateChange")
    public final void b(SessionRecordingV1$AppStateChange sessionRecordingV1$AppStateChange) {
        Intrinsics.checkNotNullParameter(sessionRecordingV1$AppStateChange, "value");
        this._builder.t(sessionRecordingV1$AppStateChange);
    }

    @JvmName(name = "setAssetHashes")
    public final void c(SessionRecordingV1$AssetHashes sessionRecordingV1$AssetHashes) {
        Intrinsics.checkNotNullParameter(sessionRecordingV1$AssetHashes, "value");
        this._builder.u(sessionRecordingV1$AssetHashes);
    }

    @JvmName(name = "setCrash")
    public final void d(SessionRecordingV1$Crash sessionRecordingV1$Crash) {
        Intrinsics.checkNotNullParameter(sessionRecordingV1$Crash, "value");
        this._builder.v(sessionRecordingV1$Crash);
    }

    @JvmName(name = "setCustomError")
    public final void e(SessionRecordingV1$CustomError sessionRecordingV1$CustomError) {
        Intrinsics.checkNotNullParameter(sessionRecordingV1$CustomError, "value");
        this._builder.w(sessionRecordingV1$CustomError);
    }

    @JvmName(name = "setEndOfScreenView")
    public final void f(SessionRecordingV1$EndOfScreenView sessionRecordingV1$EndOfScreenView) {
        Intrinsics.checkNotNullParameter(sessionRecordingV1$EndOfScreenView, "value");
        this._builder.x(sessionRecordingV1$EndOfScreenView);
    }

    @JvmName(name = "setGesture")
    public final void g(SessionRecordingV1$Gesture sessionRecordingV1$Gesture) {
        Intrinsics.checkNotNullParameter(sessionRecordingV1$Gesture, "value");
        this._builder.y(sessionRecordingV1$Gesture);
    }

    @JvmName(name = "setInsertionMutation")
    public final void h(SessionRecordingV1$InsertionMutation sessionRecordingV1$InsertionMutation) {
        Intrinsics.checkNotNullParameter(sessionRecordingV1$InsertionMutation, "value");
        this._builder.z(sessionRecordingV1$InsertionMutation);
    }

    @JvmName(name = "setJsError")
    public final void i(SessionRecordingV1$JsError sessionRecordingV1$JsError) {
        Intrinsics.checkNotNullParameter(sessionRecordingV1$JsError, "value");
        this._builder.C(sessionRecordingV1$JsError);
    }

    @JvmName(name = "setNetworkRequestMetric")
    public final void j(SessionRecordingV1$NetworkRequestMetric sessionRecordingV1$NetworkRequestMetric) {
        Intrinsics.checkNotNullParameter(sessionRecordingV1$NetworkRequestMetric, "value");
        this._builder.D(sessionRecordingV1$NetworkRequestMetric);
    }

    @JvmName(name = "setOnlineAssets")
    public final void k(SessionRecordingV1$OnlineAssets sessionRecordingV1$OnlineAssets) {
        Intrinsics.checkNotNullParameter(sessionRecordingV1$OnlineAssets, "value");
        this._builder.E(sessionRecordingV1$OnlineAssets);
    }

    @JvmName(name = "setQualitySettingsApplied")
    public final void l(SessionRecordingV1$QualitySettingsApplied sessionRecordingV1$QualitySettingsApplied) {
        Intrinsics.checkNotNullParameter(sessionRecordingV1$QualitySettingsApplied, "value");
        this._builder.G(sessionRecordingV1$QualitySettingsApplied);
    }

    @JvmName(name = "setRecordingStart")
    public final void m(SessionRecordingV1$RecordingStart sessionRecordingV1$RecordingStart) {
        Intrinsics.checkNotNullParameter(sessionRecordingV1$RecordingStart, "value");
        this._builder.H(sessionRecordingV1$RecordingStart);
    }

    @JvmName(name = "setRemovalMutation")
    public final void n(SessionRecordingV1$RemovalMutation sessionRecordingV1$RemovalMutation) {
        Intrinsics.checkNotNullParameter(sessionRecordingV1$RemovalMutation, "value");
        this._builder.I(sessionRecordingV1$RemovalMutation);
    }

    @JvmName(name = "setScreenView")
    public final void o(SessionRecordingV1$ScreenView sessionRecordingV1$ScreenView) {
        Intrinsics.checkNotNullParameter(sessionRecordingV1$ScreenView, "value");
        this._builder.J(sessionRecordingV1$ScreenView);
    }

    @JvmName(name = "setStyleMutation")
    public final void p(SessionRecordingV1$StyleMutation sessionRecordingV1$StyleMutation) {
        Intrinsics.checkNotNullParameter(sessionRecordingV1$StyleMutation, "value");
        this._builder.K(sessionRecordingV1$StyleMutation);
    }

    @JvmName(name = "setTouchGesture")
    public final void q(SessionRecordingV1$TouchGesture sessionRecordingV1$TouchGesture) {
        Intrinsics.checkNotNullParameter(sessionRecordingV1$TouchGesture, "value");
        this._builder.L(sessionRecordingV1$TouchGesture);
    }

    @JvmName(name = "setWebviewEvent")
    public final void r(SessionRecordingV1$WebviewEvent sessionRecordingV1$WebviewEvent) {
        Intrinsics.checkNotNullParameter(sessionRecordingV1$WebviewEvent, "value");
        this._builder.M(sessionRecordingV1$WebviewEvent);
    }

    private g(SessionRecordingV1$Event.a aVar) {
        this._builder = aVar;
    }
}
