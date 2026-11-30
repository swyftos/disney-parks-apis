package com.disney.wdpro.self_encode_core;

import android.app.Activity;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.wdpro.self_encode_core.encode.Encoder;
import com.disney.wdpro.self_encode_core.encode.EncoderState;
import com.disney.wdpro.self_encode_core.encode.TrackError;
import com.disney.wdpro.self_encode_core.encode.TrackResponse;
import com.disney.wdpro.self_encode_core.interfaces.EncodeRemote;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* JADX INFO: compiled from: NfcEncoder.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rJ\u0006\u0010\u000e\u001a\u00020\u000bJ\u0018\u0010\u000f\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0010\u001a\u00020\u0011J\u0018\u0010\u0012\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0013\u001a\u00020\u0014J\u0019\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u0007H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u0017J\u000e\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u001aJ\u0010\u0010\u001b\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/self_encode_core/NfcEncoder;", "", "encoder", "Lcom/disney/wdpro/self_encode_core/encode/Encoder;", "(Lcom/disney/wdpro/self_encode_core/encode/Encoder;)V", "encoderState", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lcom/disney/wdpro/self_encode_core/encode/EncoderState;", "getEncoderState", "()Lkotlinx/coroutines/flow/MutableSharedFlow;", "enableScanWithOutListener", "", "activity", "Landroid/app/Activity;", "onCleared", "onTrackError", "trackError", "Lcom/disney/wdpro/self_encode_core/encode/TrackError;", "onTrackInfo", "trackResponse", "Lcom/disney/wdpro/self_encode_core/encode/TrackResponse;", "sendEncoderState", "state", "(Lcom/disney/wdpro/self_encode_core/encode/EncoderState;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setEncodeRemote", "encodeRemote", "Lcom/disney/wdpro/self_encode_core/interfaces/EncodeRemote;", "startScan", "self-encode-core_release"}, k = 1, mv = {1, 8, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class NfcEncoder {
    private final Encoder encoder;
    private final MutableSharedFlow<EncoderState> encoderState;

    @Inject
    public NfcEncoder(Encoder encoder) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        this.encoder = encoder;
        this.encoderState = SharedFlowKt.MutableSharedFlow$default(0, 0, (BufferOverflow) null, 7, (Object) null);
    }

    public final MutableSharedFlow<EncoderState> getEncoderState() {
        return this.encoderState;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object sendEncoderState(EncoderState encoderState, Continuation<? super Unit> continuation) {
        Object objEmit = this.encoderState.emit(encoderState, continuation);
        return objEmit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : Unit.INSTANCE;
    }

    public final void setEncodeRemote(EncodeRemote encodeRemote) {
        Intrinsics.checkNotNullParameter(encodeRemote, "encodeRemote");
        this.encoder.setEncodeRemote(encodeRemote);
    }

    /* JADX INFO: renamed from: com.disney.wdpro.self_encode_core.NfcEncoder$startScan$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: NfcEncoder.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    /* synthetic */ class C01391 extends FunctionReferenceImpl implements Function2<EncoderState, Continuation<? super Unit>, Object>, SuspendFunction {
        C01391(Object obj) {
            super(2, obj, NfcEncoder.class, "sendEncoderState", "sendEncoderState(Lcom/disney/wdpro/self_encode_core/encode/EncoderState;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        public final Object invoke(EncoderState encoderState, Continuation<? super Unit> continuation) {
            return ((NfcEncoder) this.receiver).sendEncoderState(encoderState, continuation);
        }
    }

    public final void startScan(Activity activity) {
        this.encoder.startScan(activity, new C01391(this));
    }

    /* JADX INFO: renamed from: com.disney.wdpro.self_encode_core.NfcEncoder$onTrackError$1, reason: invalid class name */
    /* JADX INFO: compiled from: NfcEncoder.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function2<EncoderState, Continuation<? super Unit>, Object>, SuspendFunction {
        AnonymousClass1(Object obj) {
            super(2, obj, NfcEncoder.class, "sendEncoderState", "sendEncoderState(Lcom/disney/wdpro/self_encode_core/encode/EncoderState;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        public final Object invoke(EncoderState encoderState, Continuation<? super Unit> continuation) {
            return ((NfcEncoder) this.receiver).sendEncoderState(encoderState, continuation);
        }
    }

    public final void onTrackError(Activity activity, TrackError trackError) {
        Intrinsics.checkNotNullParameter(trackError, "trackError");
        this.encoder.onTrackError(activity, trackError, new AnonymousClass1(this));
    }

    /* JADX INFO: renamed from: com.disney.wdpro.self_encode_core.NfcEncoder$onTrackInfo$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: NfcEncoder.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    /* synthetic */ class C01381 extends FunctionReferenceImpl implements Function2<EncoderState, Continuation<? super Unit>, Object>, SuspendFunction {
        C01381(Object obj) {
            super(2, obj, NfcEncoder.class, "sendEncoderState", "sendEncoderState(Lcom/disney/wdpro/self_encode_core/encode/EncoderState;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        public final Object invoke(EncoderState encoderState, Continuation<? super Unit> continuation) {
            return ((NfcEncoder) this.receiver).sendEncoderState(encoderState, continuation);
        }
    }

    public final void onTrackInfo(Activity activity, TrackResponse trackResponse) {
        Intrinsics.checkNotNullParameter(trackResponse, "trackResponse");
        this.encoder.onTrackInfo(activity, trackResponse, new C01381(this));
    }

    public final void enableScanWithOutListener(Activity activity) {
        this.encoder.enableScanWithOutListener(activity);
    }

    public final void onCleared() {
        this.encoder.onCleared();
    }
}
