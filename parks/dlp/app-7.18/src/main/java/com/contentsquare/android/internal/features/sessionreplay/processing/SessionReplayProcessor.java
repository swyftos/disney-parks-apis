package com.contentsquare.android.internal.features.sessionreplay.processing;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import androidx.annotation.MainThread;
import androidx.annotation.UiThread;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.profileinstaller.ProfileVerifier;
import com.amazonaws.services.s3.internal.Constants;
import com.contentsquare.android.api.bridge.flutter.FlutterInterface;
import com.contentsquare.android.api.bridge.xpf.BridgeManager;
import com.contentsquare.android.core.CoreModule;
import com.contentsquare.android.core.communication.HeapInterface;
import com.contentsquare.android.core.communication.compose.ComposeInterface;
import com.contentsquare.android.core.communication.sessionreplay.ViewLight;
import com.contentsquare.android.core.features.config.model.QualityLevel;
import com.contentsquare.android.core.features.logging.Logger;
import com.contentsquare.android.core.features.preferences.PreferencesKey;
import com.contentsquare.android.core.system.DeviceInfo;
import com.contentsquare.android.core.utils.JsonConfigFeatureFlagNames;
import com.contentsquare.android.core.utils.SystemInstantiable;
import com.contentsquare.android.sdk.AbstractC0211i6;
import com.contentsquare.android.sdk.AbstractRunnableC0327u3;
import com.contentsquare.android.sdk.C0126a1;
import com.contentsquare.android.sdk.C0137b2;
import com.contentsquare.android.sdk.C0147c2;
import com.contentsquare.android.sdk.C0148c3;
import com.contentsquare.android.sdk.C0160d5;
import com.contentsquare.android.sdk.C0170e5;
import com.contentsquare.android.sdk.C0201h6;
import com.contentsquare.android.sdk.C0219j4;
import com.contentsquare.android.sdk.C0221j6;
import com.contentsquare.android.sdk.C0236l1;
import com.contentsquare.android.sdk.C0246m1;
import com.contentsquare.android.sdk.C0255n0;
import com.contentsquare.android.sdk.C0279p4;
import com.contentsquare.android.sdk.C0286q1;
import com.contentsquare.android.sdk.C0289q4;
import com.contentsquare.android.sdk.C0295r1;
import com.contentsquare.android.sdk.C0323u;
import com.contentsquare.android.sdk.C0328u4;
import com.contentsquare.android.sdk.C0333v;
import com.contentsquare.android.sdk.C0335v1;
import com.contentsquare.android.sdk.C0341v7;
import com.contentsquare.android.sdk.C0342w;
import com.contentsquare.android.sdk.C0344w1;
import com.contentsquare.android.sdk.C0351x;
import com.contentsquare.android.sdk.C0352x0;
import com.contentsquare.android.sdk.C0354x2;
import com.contentsquare.android.sdk.C0358x6;
import com.contentsquare.android.sdk.C0359x7;
import com.contentsquare.android.sdk.C0360y;
import com.contentsquare.android.sdk.D5;
import com.contentsquare.android.sdk.E5;
import com.contentsquare.android.sdk.EnumC0181f6;
import com.contentsquare.android.sdk.G0;
import com.contentsquare.android.sdk.H1;
import com.contentsquare.android.sdk.I;
import com.contentsquare.android.sdk.I2;
import com.contentsquare.android.sdk.I6;
import com.contentsquare.android.sdk.InterfaceC0293q8;
import com.contentsquare.android.sdk.InterfaceRunnableC0245m0;
import com.contentsquare.android.sdk.InterfaceRunnableC0345w2;
import com.contentsquare.android.sdk.J1;
import com.contentsquare.android.sdk.J2;
import com.contentsquare.android.sdk.J4;
import com.contentsquare.android.sdk.J7;
import com.contentsquare.android.sdk.K5;
import com.contentsquare.android.sdk.L7;
import com.contentsquare.android.sdk.M2;
import com.contentsquare.android.sdk.N4;
import com.contentsquare.android.sdk.N5;
import com.contentsquare.android.sdk.O5;
import com.contentsquare.android.sdk.P5;
import com.contentsquare.android.sdk.Q;
import com.contentsquare.android.sdk.Q2;
import com.contentsquare.android.sdk.R3;
import com.contentsquare.android.sdk.R6;
import com.contentsquare.android.sdk.S;
import com.contentsquare.android.sdk.T4;
import com.contentsquare.android.sdk.U;
import com.contentsquare.android.sdk.U1;
import com.contentsquare.android.sdk.ViewTreeObserverOnPreDrawListenerC0337v3;
import com.contentsquare.android.sdk.W;
import com.contentsquare.android.sdk.Z1;
import com.contentsquare.android.sdk.Z2;
import com.contentsquare.proto.sessionreplay.v1.SessionRecordingV1;
import com.urbanairship.android.framework.proxy.proxies.LiveUpdateRequest;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.RejectedExecutionException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000ê\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b(\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 ¼\u00012\u00020\u00012\u00020\u0002:\u0002½\u0001B\u0091\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 \u0012\u0006\u0010#\u001a\u00020\"\u0012\b\b\u0002\u0010%\u001a\u00020$\u0012\b\b\u0002\u0010'\u001a\u00020&\u0012\b\b\u0002\u0010)\u001a\u00020(\u0012\u0006\u0010+\u001a\u00020*\u0012\n\b\u0002\u0010-\u001a\u0004\u0018\u00010,\u0012\n\b\u0002\u0010/\u001a\u0004\u0018\u00010.\u0012\b\b\u0002\u00101\u001a\u000200\u0012\b\b\u0002\u00103\u001a\u000202\u0012\b\b\u0002\u00105\u001a\u000204\u0012\b\b\u0002\u00107\u001a\u000206\u0012\u0006\u00109\u001a\u000208\u0012\b\b\u0002\u0010;\u001a\u00020:\u0012\b\b\u0002\u0010=\u001a\u00020<\u0012\b\b\u0002\u0010?\u001a\u00020>\u0012\b\b\u0002\u0010A\u001a\u00020@\u0012\b\b\u0002\u0010C\u001a\u00020B\u0012\b\b\u0002\u0010E\u001a\u00020D\u0012\b\b\u0002\u0010G\u001a\u00020F\u0012\b\b\u0002\u0010I\u001a\u00020H\u0012\b\b\u0002\u0010K\u001a\u00020J\u0012\b\b\u0002\u0010M\u001a\u00020L\u0012\b\b\u0002\u0010O\u001a\u00020N\u0012\b\b\u0002\u0010Q\u001a\u00020P\u0012\b\b\u0002\u0010S\u001a\u00020R\u0012\b\b\u0002\u0010U\u001a\u00020T\u0012\b\b\u0002\u0010W\u001a\u00020V¢\u0006\u0004\bX\u0010YJ\u000f\u0010[\u001a\u00020ZH\u0002¢\u0006\u0004\b[\u0010\\J=\u0010g\u001a\u00020Z2\u0006\u0010^\u001a\u00020]2\u0006\u0010`\u001a\u00020_2\u0006\u0010b\u001a\u00020a2\f\u0010d\u001a\b\u0012\u0004\u0012\u00020c0\u00192\u0006\u0010f\u001a\u00020eH\u0003¢\u0006\u0004\bg\u0010hJE\u0010n\u001a\u00020Z2\u0006\u0010i\u001a\u00020_2\u000e\u0010l\u001a\n\u0012\u0004\u0012\u00020k\u0018\u00010j2\u0006\u0010m\u001a\u00020a2\f\u0010d\u001a\b\u0012\u0004\u0012\u00020c0\u00192\u0006\u0010f\u001a\u00020eH\u0003¢\u0006\u0004\bn\u0010oJ%\u0010p\u001a\u00020Z2\f\u0010d\u001a\b\u0012\u0004\u0012\u00020c0\u00192\u0006\u0010i\u001a\u00020_H\u0002¢\u0006\u0004\bp\u0010qJ\u0017\u0010s\u001a\u00020r2\u0006\u0010m\u001a\u00020aH\u0002¢\u0006\u0004\bs\u0010tJ\u0017\u0010u\u001a\u00020Z2\u0006\u0010m\u001a\u00020aH\u0003¢\u0006\u0004\bu\u0010vJ\u000f\u0010w\u001a\u00020ZH\u0002¢\u0006\u0004\bw\u0010\\J\u0013\u0010x\u001a\u00020Z*\u00020_H\u0002¢\u0006\u0004\bx\u0010yJ\u0015\u0010{\u001a\u00020Z2\u0006\u0010z\u001a\u00020e¢\u0006\u0004\b{\u0010|J\r\u0010}\u001a\u00020Z¢\u0006\u0004\b}\u0010\\J\u0017\u0010~\u001a\u00020Z2\u0006\u0010b\u001a\u00020aH\u0016¢\u0006\u0004\b~\u0010vJ\u0018\u0010\u007f\u001a\u00020Z2\u0006\u0010^\u001a\u00020]H\u0017¢\u0006\u0005\b\u007f\u0010\u0080\u0001JR\u0010\u0083\u0001\u001a\u00020Z2\u0006\u0010i\u001a\u00020_2\b\u0010\u0082\u0001\u001a\u00030\u0081\u00012\u000e\u0010l\u001a\n\u0012\u0004\u0012\u00020k\u0018\u00010j2\u0006\u0010m\u001a\u00020a2\f\u0010d\u001a\b\u0012\u0004\u0012\u00020c0\u00192\u0006\u0010f\u001a\u00020eH\u0007¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001JM\u0010\u0086\u0001\u001a\u00020Z2\u0006\u0010i\u001a\u00020_2\b\u0010\u0082\u0001\u001a\u00030\u0081\u00012\t\u0010\u0085\u0001\u001a\u0004\u0018\u00010k2\u0006\u0010m\u001a\u00020a2\f\u0010d\u001a\b\u0012\u0004\u0012\u00020c0\u00192\u0006\u0010f\u001a\u00020eH\u0007¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J\u001b\u0010\u0089\u0001\u001a\u00020Z2\u0007\u0010\u0088\u0001\u001a\u00020rH\u0007¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J\u001a\u0010\u008d\u0001\u001a\u00020Z2\b\u0010\u008c\u0001\u001a\u00030\u008b\u0001¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001J\u0011\u0010\u008f\u0001\u001a\u00020ZH\u0007¢\u0006\u0005\b\u008f\u0001\u0010\\R\u0015\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0004\u0010\u0090\u0001R\u0015\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0006\u0010\u0091\u0001R\u0015\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\b\u0010\u0092\u0001R\u0015\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000e\u0010\u0093\u0001R\u0015\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0010\u0010\u0094\u0001R\u0015\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0012\u0010\u0095\u0001R\u0015\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0014\u0010\u0096\u0001R\u0015\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0016\u0010\u0097\u0001R\u0015\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0018\u0010\u0098\u0001R\u001b\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00198\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001b\u0010\u0099\u0001R\u0015\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001d\u0010\u009a\u0001R\u0015\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001f\u0010\u009b\u0001R\u0015\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b!\u0010\u009c\u0001R\u0015\u0010#\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b#\u0010\u009d\u0001R\u0015\u0010%\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b%\u0010\u009e\u0001R\u0015\u0010'\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b'\u0010\u009f\u0001R\u0015\u0010)\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b)\u0010 \u0001R\u0017\u0010-\u001a\u0004\u0018\u00010,8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b-\u0010¡\u0001R\u0017\u0010/\u001a\u0004\u0018\u00010.8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b/\u0010¢\u0001R\u0015\u00101\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b1\u0010£\u0001R\u0015\u00103\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b3\u0010¤\u0001R\u0015\u00105\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b5\u0010¥\u0001R\u0015\u00107\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b7\u0010¦\u0001R\u0015\u00109\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b9\u0010§\u0001R\u0015\u0010;\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b;\u0010¨\u0001R\u0015\u0010=\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b=\u0010©\u0001R\u0015\u0010?\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b?\u0010ª\u0001R\u0015\u0010C\u001a\u00020B8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bC\u0010«\u0001R\u0015\u0010G\u001a\u00020F8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bG\u0010¬\u0001R\u0015\u0010K\u001a\u00020J8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bK\u0010\u00ad\u0001R\u0015\u0010M\u001a\u00020L8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bM\u0010®\u0001R\u0015\u0010O\u001a\u00020N8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bO\u0010¯\u0001R\u0015\u0010Q\u001a\u00020P8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bQ\u0010°\u0001R\u0015\u0010S\u001a\u00020R8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bS\u0010±\u0001R\u0015\u0010U\u001a\u00020T8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bU\u0010²\u0001R\u0015\u0010W\u001a\u00020V8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bW\u0010³\u0001R\u0018\u0010µ\u0001\u001a\u00030´\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bµ\u0001\u0010¶\u0001R\u0018\u0010¸\u0001\u001a\u00030·\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¸\u0001\u0010¹\u0001R\u0019\u0010º\u0001\u001a\u00020e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bº\u0001\u0010»\u0001¨\u0006¾\u0001"}, d2 = {"Lcom/contentsquare/android/internal/features/sessionreplay/processing/SessionReplayProcessor;", "Lcom/contentsquare/android/sdk/u3;", "Lcom/contentsquare/android/sdk/O5;", "Landroid/app/Application;", "application", "Lcom/contentsquare/android/sdk/D5;", "sessionReplayConfiguration", "Lcom/contentsquare/android/sdk/N4;", "samplingMode", "Lcom/contentsquare/android/sdk/Z2;", "maskingParameter", "Lcom/contentsquare/android/core/system/DeviceInfo;", "deviceInfo", "Lcom/contentsquare/android/sdk/v3;", "onDrawObserver", "Lcom/contentsquare/android/sdk/M2;", "liveActivityProvider", "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "Lcom/contentsquare/android/sdk/j4;", "qualitySettings", "Lcom/contentsquare/android/sdk/U;", "batchStorageProcessor", "Lcom/contentsquare/android/sdk/H1;", "eventsProvidersManager", "", "Lcom/contentsquare/android/sdk/R6;", "stoppableEventProviders", "Lcom/contentsquare/android/sdk/q8;", "viewMutationEventProvider", "Lcom/contentsquare/android/sdk/I6;", "startStopEventProvider", "Lcom/contentsquare/android/sdk/I;", "appStateEventProvider", "Lcom/contentsquare/android/sdk/P5;", "sessionStateManager", "Landroid/os/Handler;", "mainThreadHandler", "Lcom/contentsquare/android/sdk/E5;", "lifecycleCallbacks", "Lcom/contentsquare/android/sdk/x7;", "throttleOperator", "Lcom/contentsquare/android/sdk/j6;", "srQuickLink", "Lcom/contentsquare/android/sdk/x;", "animationSupervisor", "Lcom/contentsquare/android/sdk/v;", "animationCompletionHandler", "Lcom/contentsquare/android/sdk/U1;", "forceMaskingResolver", "Lcom/contentsquare/android/sdk/u;", "androidViewToViewLightConverter", "Lcom/contentsquare/android/sdk/T4;", "screenCapturer", "Lcom/contentsquare/android/sdk/u4;", "recyclableViewAppearance", "Lcom/contentsquare/android/api/bridge/xpf/BridgeManager;", "bridgeManager", "Lcom/contentsquare/android/sdk/J1;", "eventsToBatchProcessor", "Lcom/contentsquare/android/sdk/q4;", "recordingTypeProvider", "Lcom/contentsquare/android/sdk/p4;", "recordingStartTimeProvider", "Lcom/contentsquare/android/sdk/J2;", "lastEventTimeTracker", "Lcom/contentsquare/android/sdk/I2;", "lastEventTimeProvider", "Lcom/contentsquare/android/sdk/q1;", "etrScreenEventTracker", "Lcom/contentsquare/android/sdk/r1;", "etrScreenEventUrlProvider", "Lcom/contentsquare/android/sdk/v1;", "etrSessionEventTracker", "Lcom/contentsquare/android/sdk/w1;", "etrSessionEventUrlProvider", "Lcom/contentsquare/android/sdk/x6;", "urlGenerator", "Lcom/contentsquare/android/sdk/S;", "batchDispatcher", "Lcom/contentsquare/android/sdk/e5;", "screenViewEventProvider", "Lcom/contentsquare/android/sdk/c2;", "gestureEventViewMapper", "Lcom/contentsquare/android/core/features/logging/Logger;", "logger", "Lcom/contentsquare/android/sdk/K5;", "sessionReplayTreeLogger", "<init>", "(Landroid/app/Application;Lcom/contentsquare/android/sdk/D5;Lcom/contentsquare/android/sdk/N4;Lcom/contentsquare/android/sdk/Z2;Lcom/contentsquare/android/core/system/DeviceInfo;Lcom/contentsquare/android/sdk/v3;Lcom/contentsquare/android/sdk/M2;Landroidx/lifecycle/LifecycleOwner;Lcom/contentsquare/android/sdk/j4;Lcom/contentsquare/android/sdk/U;Lcom/contentsquare/android/sdk/H1;Ljava/util/List;Lcom/contentsquare/android/sdk/q8;Lcom/contentsquare/android/sdk/I6;Lcom/contentsquare/android/sdk/I;Lcom/contentsquare/android/sdk/P5;Landroid/os/Handler;Lcom/contentsquare/android/sdk/E5;Lcom/contentsquare/android/sdk/x7;Lcom/contentsquare/android/sdk/j6;Lcom/contentsquare/android/sdk/x;Lcom/contentsquare/android/sdk/v;Lcom/contentsquare/android/sdk/U1;Lcom/contentsquare/android/sdk/u;Lcom/contentsquare/android/sdk/T4;Lcom/contentsquare/android/sdk/u4;Lcom/contentsquare/android/api/bridge/xpf/BridgeManager;Lcom/contentsquare/android/sdk/J1;Lcom/contentsquare/android/sdk/q4;Lcom/contentsquare/android/sdk/p4;Lcom/contentsquare/android/sdk/J2;Lcom/contentsquare/android/sdk/I2;Lcom/contentsquare/android/sdk/q1;Lcom/contentsquare/android/sdk/r1;Lcom/contentsquare/android/sdk/v1;Lcom/contentsquare/android/sdk/w1;Lcom/contentsquare/android/sdk/x6;Lcom/contentsquare/android/sdk/S;Lcom/contentsquare/android/sdk/e5;Lcom/contentsquare/android/sdk/c2;Lcom/contentsquare/android/core/features/logging/Logger;Lcom/contentsquare/android/sdk/K5;)V", "", "triggerSingleFrameProcessingManually", "()V", "Landroid/view/Window;", "window", "Lcom/contentsquare/android/core/communication/sessionreplay/ViewLight;", "currentViewLight", "Lcom/contentsquare/android/sdk/N5;", "currentSessionState", "Lcom/contentsquare/android/sdk/i6;", "srEvents", "", "shouldForceMasking", "captureAndProcessScreen", "(Landroid/view/Window;Lcom/contentsquare/android/core/communication/sessionreplay/ViewLight;Lcom/contentsquare/android/sdk/N5;Ljava/util/List;Z)V", "viewLight", "Lcom/contentsquare/android/sdk/a1;", "Lcom/contentsquare/android/sdk/T4$d;", "screenCaptureDeferredResult", "sessionState", "completeUiThreadProcess", "(Lcom/contentsquare/android/core/communication/sessionreplay/ViewLight;Lcom/contentsquare/android/sdk/a1;Lcom/contentsquare/android/sdk/N5;Ljava/util/List;Z)V", "mapGestureEventsToViewLight", "(Ljava/util/List;Lcom/contentsquare/android/core/communication/sessionreplay/ViewLight;)V", "Lcom/contentsquare/android/sdk/Q;", "createNewBatch", "(Lcom/contentsquare/android/sdk/N5;)Lcom/contentsquare/android/sdk/Q;", "flushCurrentEventBatch", "(Lcom/contentsquare/android/sdk/N5;)V", "startSessionReplayInFlutterIfNeeded", "setForceMaskingRecursively", "(Lcom/contentsquare/android/core/communication/sessionreplay/ViewLight;)V", "isNewSession", "startProcess", "(Z)V", "stopProcess", "onPreScreenNumberChange", "onDraw", "(Landroid/view/Window;)V", "", LiveUpdateRequest.TIMESTAMP, "switchToWorkerThread", "(Lcom/contentsquare/android/core/communication/sessionreplay/ViewLight;JLcom/contentsquare/android/sdk/a1;Lcom/contentsquare/android/sdk/N5;Ljava/util/List;Z)V", "screenCaptureResult", "createSrEvents", "(Lcom/contentsquare/android/core/communication/sessionreplay/ViewLight;JLcom/contentsquare/android/sdk/T4$d;Lcom/contentsquare/android/sdk/N5;Ljava/util/List;Z)V", "batchToStore", "storeAndSendSrEvents", "(Lcom/contentsquare/android/sdk/Q;)V", "Lcom/contentsquare/android/sdk/G0;", "crashEvent", "addCrashAndSaveToDisk", "(Lcom/contentsquare/android/sdk/G0;)V", "flushCurrentEventBatchAsync", "Landroid/app/Application;", "Lcom/contentsquare/android/sdk/D5;", "Lcom/contentsquare/android/sdk/N4;", "Lcom/contentsquare/android/sdk/v3;", "Lcom/contentsquare/android/sdk/M2;", "Landroidx/lifecycle/LifecycleOwner;", "Lcom/contentsquare/android/sdk/j4;", "Lcom/contentsquare/android/sdk/U;", "Lcom/contentsquare/android/sdk/H1;", "Ljava/util/List;", "Lcom/contentsquare/android/sdk/q8;", "Lcom/contentsquare/android/sdk/I6;", "Lcom/contentsquare/android/sdk/I;", "Lcom/contentsquare/android/sdk/P5;", "Landroid/os/Handler;", "Lcom/contentsquare/android/sdk/E5;", "Lcom/contentsquare/android/sdk/x7;", "Lcom/contentsquare/android/sdk/x;", "Lcom/contentsquare/android/sdk/v;", "Lcom/contentsquare/android/sdk/U1;", "Lcom/contentsquare/android/sdk/u;", "Lcom/contentsquare/android/sdk/T4;", "Lcom/contentsquare/android/sdk/u4;", "Lcom/contentsquare/android/api/bridge/xpf/BridgeManager;", "Lcom/contentsquare/android/sdk/J1;", "Lcom/contentsquare/android/sdk/q4;", "Lcom/contentsquare/android/sdk/p4;", "Lcom/contentsquare/android/sdk/I2;", "Lcom/contentsquare/android/sdk/r1;", "Lcom/contentsquare/android/sdk/w1;", "Lcom/contentsquare/android/sdk/x6;", "Lcom/contentsquare/android/sdk/S;", "Lcom/contentsquare/android/sdk/e5;", "Lcom/contentsquare/android/sdk/c2;", "Lcom/contentsquare/android/core/features/logging/Logger;", "Lcom/contentsquare/android/sdk/K5;", "", "batchModificationLock", "Ljava/lang/Object;", "Landroidx/lifecycle/LifecycleObserver;", "lifecycleObserver", "Landroidx/lifecycle/LifecycleObserver;", "isProcessStarted", "Z", "Companion", "a", "library_release"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nSessionReplayProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SessionReplayProcessor.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/SessionReplayProcessor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,571:1\n1855#2,2:572\n800#2,11:574\n1855#2,2:585\n*S KotlinDebug\n*F\n+ 1 SessionReplayProcessor.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/SessionReplayProcessor\n*L\n269#1:572,2\n487#1:574,11\n566#1:585,2\n*E\n"})
public final class SessionReplayProcessor extends AbstractRunnableC0327u3 implements O5 {
    private static final long SCREEN_CAPTURE_TIMEOUT_MILLIS = 1000;

    @NotNull
    private final C0323u androidViewToViewLightConverter;

    @Nullable
    private final C0333v animationCompletionHandler;

    @Nullable
    private final C0351x animationSupervisor;

    @NotNull
    private final I appStateEventProvider;

    @NotNull
    private final Application application;

    @NotNull
    private final S batchDispatcher;

    @NotNull
    private final Object batchModificationLock;

    @NotNull
    private final U batchStorageProcessor;

    @NotNull
    private final BridgeManager bridgeManager;

    @NotNull
    private final C0295r1 etrScreenEventUrlProvider;

    @NotNull
    private final C0344w1 etrSessionEventUrlProvider;

    @NotNull
    private final H1 eventsProvidersManager;

    @NotNull
    private final J1 eventsToBatchProcessor;

    @NotNull
    private final U1 forceMaskingResolver;

    @NotNull
    private final C0147c2 gestureEventViewMapper;
    private boolean isProcessStarted;

    @NotNull
    private final I2 lastEventTimeProvider;

    @NotNull
    private final E5 lifecycleCallbacks;

    @NotNull
    private final LifecycleObserver lifecycleObserver;

    @NotNull
    private final LifecycleOwner lifecycleOwner;

    @NotNull
    private final M2 liveActivityProvider;

    @NotNull
    private final Logger logger;

    @NotNull
    private final Handler mainThreadHandler;

    @NotNull
    private final ViewTreeObserverOnPreDrawListenerC0337v3 onDrawObserver;

    @NotNull
    private final C0219j4 qualitySettings;

    @NotNull
    private final C0279p4 recordingStartTimeProvider;

    @NotNull
    private final C0289q4 recordingTypeProvider;

    @NotNull
    private final C0328u4 recyclableViewAppearance;

    @NotNull
    private final N4 samplingMode;

    @NotNull
    private final T4 screenCapturer;

    @NotNull
    private final C0170e5 screenViewEventProvider;

    @NotNull
    private final D5 sessionReplayConfiguration;

    @NotNull
    private final K5 sessionReplayTreeLogger;

    @NotNull
    private final P5 sessionStateManager;

    @NotNull
    private final I6 startStopEventProvider;

    @NotNull
    private final List<R6> stoppableEventProviders;

    @NotNull
    private final C0359x7 throttleOperator;

    @NotNull
    private final C0358x6 urlGenerator;

    @NotNull
    private final InterfaceC0293q8 viewMutationEventProvider;

    /* JADX WARN: Multi-variable type inference failed */
    public SessionReplayProcessor(@NotNull Application application, @NotNull D5 d5, @NotNull N4 n4, @NotNull Z2 z2, @NotNull DeviceInfo deviceInfo, @NotNull ViewTreeObserverOnPreDrawListenerC0337v3 viewTreeObserverOnPreDrawListenerC0337v3, @NotNull M2 m2, @NotNull LifecycleOwner lifecycleOwner, @NotNull C0219j4 c0219j4, @NotNull U u, @NotNull H1 h1, @NotNull List<? extends R6> list, @NotNull InterfaceC0293q8 interfaceC0293q8, @NotNull I6 i6, @NotNull I i, @NotNull P5 p5, @NotNull Handler handler, @NotNull E5 e5, @NotNull C0359x7 c0359x7, @NotNull C0221j6 c0221j6, @Nullable C0351x c0351x, @Nullable C0333v c0333v, @NotNull U1 u1, @NotNull C0323u c0323u, @NotNull T4 t4, @NotNull C0328u4 c0328u4, @NotNull BridgeManager bridgeManager, @NotNull J1 j1, @NotNull C0289q4 c0289q4, @NotNull C0279p4 c0279p4, @NotNull J2 j2, @NotNull I2 i2, @NotNull C0286q1 c0286q1, @NotNull C0295r1 c0295r1, @NotNull C0335v1 c0335v1, @NotNull C0344w1 c0344w1, @NotNull C0358x6 c0358x6, @NotNull S s, @NotNull C0170e5 c0170e5, @NotNull C0147c2 c0147c2, @NotNull Logger logger, @NotNull K5 k5) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(d5, "sessionReplayConfiguration");
        Intrinsics.checkNotNullParameter(n4, "samplingMode");
        Intrinsics.checkNotNullParameter(z2, "maskingParameter");
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        Intrinsics.checkNotNullParameter(viewTreeObserverOnPreDrawListenerC0337v3, "onDrawObserver");
        Intrinsics.checkNotNullParameter(m2, "liveActivityProvider");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(c0219j4, "qualitySettings");
        Intrinsics.checkNotNullParameter(u, "batchStorageProcessor");
        Intrinsics.checkNotNullParameter(h1, "eventsProvidersManager");
        Intrinsics.checkNotNullParameter(list, "stoppableEventProviders");
        Intrinsics.checkNotNullParameter(interfaceC0293q8, "viewMutationEventProvider");
        Intrinsics.checkNotNullParameter(i6, "startStopEventProvider");
        Intrinsics.checkNotNullParameter(i, "appStateEventProvider");
        Intrinsics.checkNotNullParameter(p5, "sessionStateManager");
        Intrinsics.checkNotNullParameter(handler, "mainThreadHandler");
        Intrinsics.checkNotNullParameter(e5, "lifecycleCallbacks");
        Intrinsics.checkNotNullParameter(c0359x7, "throttleOperator");
        Intrinsics.checkNotNullParameter(c0221j6, "srQuickLink");
        Intrinsics.checkNotNullParameter(u1, "forceMaskingResolver");
        Intrinsics.checkNotNullParameter(c0323u, "androidViewToViewLightConverter");
        Intrinsics.checkNotNullParameter(t4, "screenCapturer");
        Intrinsics.checkNotNullParameter(c0328u4, "recyclableViewAppearance");
        Intrinsics.checkNotNullParameter(bridgeManager, "bridgeManager");
        Intrinsics.checkNotNullParameter(j1, "eventsToBatchProcessor");
        Intrinsics.checkNotNullParameter(c0289q4, "recordingTypeProvider");
        Intrinsics.checkNotNullParameter(c0279p4, "recordingStartTimeProvider");
        Intrinsics.checkNotNullParameter(j2, "lastEventTimeTracker");
        Intrinsics.checkNotNullParameter(i2, "lastEventTimeProvider");
        Intrinsics.checkNotNullParameter(c0286q1, "etrScreenEventTracker");
        Intrinsics.checkNotNullParameter(c0295r1, "etrScreenEventUrlProvider");
        Intrinsics.checkNotNullParameter(c0335v1, "etrSessionEventTracker");
        Intrinsics.checkNotNullParameter(c0344w1, "etrSessionEventUrlProvider");
        Intrinsics.checkNotNullParameter(c0358x6, "urlGenerator");
        Intrinsics.checkNotNullParameter(s, "batchDispatcher");
        Intrinsics.checkNotNullParameter(c0170e5, "screenViewEventProvider");
        Intrinsics.checkNotNullParameter(c0147c2, "gestureEventViewMapper");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(k5, "sessionReplayTreeLogger");
        this.application = application;
        this.sessionReplayConfiguration = d5;
        this.samplingMode = n4;
        this.onDrawObserver = viewTreeObserverOnPreDrawListenerC0337v3;
        this.liveActivityProvider = m2;
        this.lifecycleOwner = lifecycleOwner;
        this.qualitySettings = c0219j4;
        this.batchStorageProcessor = u;
        this.eventsProvidersManager = h1;
        this.stoppableEventProviders = list;
        this.viewMutationEventProvider = interfaceC0293q8;
        this.startStopEventProvider = i6;
        this.appStateEventProvider = i;
        this.sessionStateManager = p5;
        this.mainThreadHandler = handler;
        this.lifecycleCallbacks = e5;
        this.throttleOperator = c0359x7;
        this.animationSupervisor = c0351x;
        this.animationCompletionHandler = c0333v;
        this.forceMaskingResolver = u1;
        this.androidViewToViewLightConverter = c0323u;
        this.screenCapturer = t4;
        this.recyclableViewAppearance = c0328u4;
        this.bridgeManager = bridgeManager;
        this.eventsToBatchProcessor = j1;
        this.recordingTypeProvider = c0289q4;
        this.recordingStartTimeProvider = c0279p4;
        this.lastEventTimeProvider = i2;
        this.etrScreenEventUrlProvider = c0295r1;
        this.etrSessionEventUrlProvider = c0344w1;
        this.urlGenerator = c0358x6;
        this.batchDispatcher = s;
        this.screenViewEventProvider = c0170e5;
        this.gestureEventViewMapper = c0147c2;
        this.logger = logger;
        this.sessionReplayTreeLogger = k5;
        this.batchModificationLock = new Object();
        this.lifecycleObserver = new DefaultLifecycleObserver() { // from class: com.contentsquare.android.internal.features.sessionreplay.processing.SessionReplayProcessor$lifecycleObserver$1
            public final void onStart(@NotNull LifecycleOwner lifecycleOwner2) {
                Intrinsics.checkNotNullParameter(lifecycleOwner2, "owner");
                I i3 = this.a.appStateEventProvider;
                synchronized (i3) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    EnumC0181f6 enumC0181f6 = EnumC0181f6.FOREGROUND;
                    i3.a.a(new C0201h6(jCurrentTimeMillis, enumC0181f6));
                    i3.b.d("Session Replay state event added: " + enumC0181f6);
                }
            }

            public final void onStop(@NotNull LifecycleOwner lifecycleOwner2) {
                Intrinsics.checkNotNullParameter(lifecycleOwner2, "owner");
                I i3 = this.a.appStateEventProvider;
                synchronized (i3) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    EnumC0181f6 enumC0181f6 = EnumC0181f6.BACKGROUND;
                    i3.a.a(new C0201h6(jCurrentTimeMillis, enumC0181f6));
                    i3.b.d("Session Replay state event added: " + enumC0181f6);
                }
                this.a.flushCurrentEventBatchAsync();
            }
        };
        viewTreeObserverOnPreDrawListenerC0337v3.getClass();
        Intrinsics.checkNotNullParameter(this, "<set-?>");
        viewTreeObserverOnPreDrawListenerC0337v3.c = this;
        Intrinsics.checkNotNullParameter(c0359x7, "<set-?>");
        viewTreeObserverOnPreDrawListenerC0337v3.b = c0359x7;
        synchronized (j1) {
            Intrinsics.checkNotNullParameter(j2, "listener");
            j1.d.add(j2);
        }
        j1.a(c0286q1);
        j1.a(c0335v1);
        if (c0333v == null) {
            return;
        }
        Intrinsics.checkNotNullParameter(this, "<set-?>");
        c0333v.c = this;
    }

    @UiThread
    private final void captureAndProcessScreen(Window window, ViewLight currentViewLight, N5 currentSessionState, List<? extends AbstractC0211i6> srEvents, boolean shouldForceMasking) {
        T4 t4 = this.screenCapturer;
        C0219j4 c0219j4 = this.qualitySettings;
        c0219j4.getClass();
        float densityScaleDown = QualityLevel.values()[c0219j4.h].getDensityScaleDown();
        t4.getClass();
        Intrinsics.checkNotNullParameter(window, "window");
        completeUiThreadProcess(currentViewLight, t4.a.a(window, densityScaleDown), currentSessionState, srEvents, shouldForceMasking);
    }

    @UiThread
    private final void completeUiThreadProcess(ViewLight viewLight, C0126a1<T4.d> screenCaptureDeferredResult, N5 sessionState, List<? extends AbstractC0211i6> srEvents, boolean shouldForceMasking) {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.qualitySettings.b();
            this.logger.d("Switching to worker thread");
            switchToWorkerThread(viewLight, jCurrentTimeMillis, screenCaptureDeferredResult, sessionState, srEvents, shouldForceMasking);
        } catch (Exception e) {
            Q2.a(this.logger, "Something went wrong on completeUiThreadProcess.", e);
        }
    }

    private final Q createNewBatch(N5 sessionState) {
        Q qA;
        synchronized (this.batchModificationLock) {
            qA = this.eventsToBatchProcessor.a(this.urlGenerator.a(sessionState));
            this.eventsToBatchProcessor.a();
        }
        return qA;
    }

    @WorkerThread
    private final void flushCurrentEventBatch(N5 sessionState) {
        storeAndSendSrEvents(createNewBatch(sessionState));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void flushCurrentEventBatchAsync$lambda$13(SessionReplayProcessor sessionReplayProcessor, List list, N5 n5) {
        Intrinsics.checkNotNullParameter(sessionReplayProcessor, "this$0");
        Intrinsics.checkNotNullParameter(list, "$currentSrEvents");
        Intrinsics.checkNotNullParameter(n5, "$currentSessionState");
        synchronized (sessionReplayProcessor.batchModificationLock) {
            sessionReplayProcessor.eventsToBatchProcessor.a((List<? extends AbstractC0211i6>) list);
            sessionReplayProcessor.flushCurrentEventBatch(n5);
            Unit unit = Unit.INSTANCE;
        }
    }

    private final void mapGestureEventsToViewLight(List<? extends AbstractC0211i6> srEvents, ViewLight viewLight) {
        Object next;
        ArrayList<Z1> arrayList = new ArrayList();
        for (Object obj : srEvents) {
            if (obj instanceof Z1) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        this.gestureEventViewMapper.getClass();
        Intrinsics.checkNotNullParameter(arrayList, "gestureEvents");
        Intrinsics.checkNotNullParameter(viewLight, "viewLight");
        LinkedList<ViewLight> linkedListFlattenAndReverse = viewLight.flattenAndReverse(C0137b2.a);
        if (CollectionsKt.any(linkedListFlattenAndReverse)) {
            for (Z1 z1 : arrayList) {
                int i = z1.c;
                int i2 = z1.d;
                Iterator<T> it = linkedListFlattenAndReverse.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    ViewLight viewLight2 = (ViewLight) next;
                    int posX = viewLight2.getPosX();
                    int posY = viewLight2.getPosY();
                    int width = viewLight2.getWidth();
                    int height = viewLight2.getHeight();
                    if (i >= posX && i < posX + width && i2 >= posY && i2 < posY + height) {
                        break;
                    }
                }
                z1.b = (ViewLight) next;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onPreScreenNumberChange$lambda$6(SessionReplayProcessor sessionReplayProcessor, long j, List list, N5 n5) {
        Intrinsics.checkNotNullParameter(sessionReplayProcessor, "this$0");
        Intrinsics.checkNotNullParameter(list, "$currentSrEvents");
        Intrinsics.checkNotNullParameter(n5, "$currentSessionState");
        synchronized (sessionReplayProcessor.batchModificationLock) {
            sessionReplayProcessor.eventsToBatchProcessor.a((List<? extends AbstractC0211i6>) list);
            sessionReplayProcessor.screenViewEventProvider.a.a(CollectionsKt.listOf(new C0236l1(j)));
            sessionReplayProcessor.flushCurrentEventBatch(n5);
            sessionReplayProcessor.screenViewEventProvider.a.a(CollectionsKt.listOf(new C0160d5(j)));
            Unit unit = Unit.INSTANCE;
        }
        sessionReplayProcessor.recordingStartTimeProvider.a = j;
    }

    private final void setForceMaskingRecursively(ViewLight viewLight) {
        viewLight.setMasked(true);
        viewLight.setForceMasked(true);
        Iterator<T> it = viewLight.getChildren().iterator();
        while (it.hasNext()) {
            setForceMaskingRecursively((ViewLight) it.next());
        }
    }

    private final void startSessionReplayInFlutterIfNeeded() {
        if (!this.bridgeManager.isFlutterRegistered() || this.bridgeManager.isSessionReplayEnabled()) {
            return;
        }
        this.mainThreadHandler.post(new Runnable() { // from class: com.contentsquare.android.internal.features.sessionreplay.processing.SessionReplayProcessor$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                SessionReplayProcessor.startSessionReplayInFlutterIfNeeded$lambda$14(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startSessionReplayInFlutterIfNeeded$lambda$14(SessionReplayProcessor sessionReplayProcessor) {
        Intrinsics.checkNotNullParameter(sessionReplayProcessor, "this$0");
        if (sessionReplayProcessor.isProcessStarted && sessionReplayProcessor.bridgeManager.isFlutterRegistered() && !sessionReplayProcessor.bridgeManager.isSessionReplayEnabled()) {
            sessionReplayProcessor.bridgeManager.enableSessionReplay(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void storeAndSendSrEvents$lambda$10(SessionReplayProcessor sessionReplayProcessor, Q q) {
        Intrinsics.checkNotNullParameter(sessionReplayProcessor, "this$0");
        Intrinsics.checkNotNullParameter(q, "$batchToStore");
        try {
            sessionReplayProcessor.batchStorageProcessor.a(q);
            sessionReplayProcessor.batchDispatcher.a();
        } catch (Exception e) {
            Q2.a(sessionReplayProcessor.logger, "Something went wrong while trying to store or dispatch.", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void switchToWorkerThread$lambda$7(C0126a1 c0126a1, SessionReplayProcessor sessionReplayProcessor, ViewLight viewLight, long j, N5 n5, List list, boolean z) {
        Intrinsics.checkNotNullParameter(sessionReplayProcessor, "this$0");
        Intrinsics.checkNotNullParameter(viewLight, "$viewLight");
        Intrinsics.checkNotNullParameter(n5, "$sessionState");
        Intrinsics.checkNotNullParameter(list, "$srEvents");
        try {
            if (c0126a1 != null) {
                T4.d dVar = (T4.d) c0126a1.a();
                if (dVar != null) {
                    sessionReplayProcessor.createSrEvents(viewLight, j, dVar, n5, list, z);
                }
            } else {
                sessionReplayProcessor.createSrEvents(viewLight, j, null, n5, list, z);
            }
        } catch (Exception e) {
            Q2.a(sessionReplayProcessor.logger, "Something went wrong while processing sr events.", e);
        }
    }

    private final void triggerSingleFrameProcessingManually() {
        Handler handler = this.mainThreadHandler;
        AbstractRunnableC0327u3 abstractRunnableC0327u3 = this.onDrawObserver.c;
        if (abstractRunnableC0327u3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onDrawListener");
            abstractRunnableC0327u3 = null;
        }
        handler.post(abstractRunnableC0327u3);
    }

    public final void addCrashAndSaveToDisk(@NotNull G0 crashEvent) {
        Intrinsics.checkNotNullParameter(crashEvent, "crashEvent");
        synchronized (this.batchModificationLock) {
            this.eventsToBatchProcessor.a(this.eventsProvidersManager.a());
            this.eventsToBatchProcessor.a(CollectionsKt.listOf(crashEvent));
            this.screenViewEventProvider.a.a(CollectionsKt.listOf(new C0236l1(System.currentTimeMillis())));
            this.batchStorageProcessor.a(createNewBatch(this.sessionStateManager.a()));
            Unit unit = Unit.INSTANCE;
        }
    }

    @VisibleForTesting
    @WorkerThread
    public final void createSrEvents(@NotNull ViewLight viewLight, long timestamp, @Nullable T4.d screenCaptureResult, @NotNull N5 sessionState, @NotNull List<? extends AbstractC0211i6> srEvents, boolean shouldForceMasking) {
        J4 j4;
        Bitmap bitmap;
        Intrinsics.checkNotNullParameter(viewLight, "viewLight");
        Intrinsics.checkNotNullParameter(sessionState, "sessionState");
        Intrinsics.checkNotNullParameter(srEvents, "srEvents");
        if (shouldForceMasking && !this.bridgeManager.isFlutterRegistered()) {
            setForceMaskingRecursively(viewLight);
        }
        if (this.sessionReplayTreeLogger.a.getBoolean(PreferencesKey.DEVELOPER_SESSION_REPLAY_LOG_VIEWLIGHT_TREE, false)) {
            this.sessionReplayTreeLogger.d = (screenCaptureResult == null || (j4 = screenCaptureResult.a) == null || (bitmap = j4.c) == null) ? null : bitmap.copy(Bitmap.Config.RGB_565, false);
            K5 k5 = this.sessionReplayTreeLogger;
            k5.getClass();
            Intrinsics.checkNotNullParameter(viewLight, "viewLight");
            k5.c = viewLight;
        }
        if (screenCaptureResult != null) {
            C0328u4 c0328u4 = this.recyclableViewAppearance;
            c0328u4.getClass();
            Intrinsics.checkNotNullParameter(viewLight, "root");
            Intrinsics.checkNotNullParameter(screenCaptureResult, "screenCaptureResult");
            Pair<LinkedList<ViewLight>, LinkedList<ViewLight>> pairSplitFlattenAndReverse = viewLight.splitFlattenAndReverse();
            for (ViewLight viewLight2 : (LinkedList) pairSplitFlattenAndReverse.getFirst()) {
                Intrinsics.checkNotNullExpressionValue(viewLight2, "viewLight");
                c0328u4.a(viewLight2, screenCaptureResult);
            }
            for (ViewLight viewLight3 : (LinkedList) pairSplitFlattenAndReverse.getSecond()) {
                Intrinsics.checkNotNullExpressionValue(viewLight3, "viewLight");
                c0328u4.a(viewLight3, screenCaptureResult);
            }
            W w = c0328u4.d;
            w.a.putAll(w.b);
            w.b.clear();
        }
        if (this.sessionReplayTreeLogger.a.getBoolean(PreferencesKey.DEVELOPER_SESSION_REPLAY_LOG_VIEWLIGHT_TREE, false)) {
            K5 k6 = this.sessionReplayTreeLogger;
            k6.b.d("Saving frame to: " + k6.f.getAbsoluteFile());
            ViewLight viewLight4 = k6.c;
            if (viewLight4 != null) {
                String str = "frame_" + k6.e + ".proto";
                if (!k6.f.exists()) {
                    k6.f.mkdirs();
                }
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(new File(k6.f, str));
                    fileOutputStream.write(K5.a(viewLight4).toByteArray());
                    fileOutputStream.flush();
                    fileOutputStream.close();
                } catch (IOException e) {
                    k6.b.e(e.getMessage());
                }
            }
            if (k6.d != null) {
                String str2 = "frame_" + k6.e + ".png";
                if (!k6.f.exists()) {
                    k6.f.mkdirs();
                }
                try {
                    FileOutputStream fileOutputStream2 = new FileOutputStream(new File(k6.f, str2));
                    Bitmap bitmap2 = k6.d;
                    if (bitmap2 != null) {
                        bitmap2.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream2);
                    }
                    fileOutputStream2.flush();
                    fileOutputStream2.close();
                } catch (IOException e2) {
                    k6.b.e(e2.getMessage());
                }
            }
            k6.e++;
            k6.d = null;
            k6.c = null;
        }
        ArrayList arrayListA = this.viewMutationEventProvider.a(viewLight, timestamp);
        synchronized (this.batchModificationLock) {
            try {
                mapGestureEventsToViewLight(srEvents, viewLight);
                J1 j1 = this.eventsToBatchProcessor;
                if (j1.c.c > j1.a) {
                    flushCurrentEventBatch(sessionState);
                }
                this.eventsToBatchProcessor.a(srEvents);
                this.eventsToBatchProcessor.a(arrayListA);
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
        startSessionReplayInFlutterIfNeeded();
    }

    @MainThread
    public final void flushCurrentEventBatchAsync() {
        final List list;
        final N5 n5A = this.sessionStateManager.a();
        H1 h1 = this.eventsProvidersManager;
        synchronized (h1) {
            list = CollectionsKt.toList(h1.a);
            h1.a.clear();
        }
        C0341v7 c0341v7 = C0255n0.a;
        C0255n0.a(new InterfaceRunnableC0245m0() { // from class: com.contentsquare.android.internal.features.sessionreplay.processing.SessionReplayProcessor$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                SessionReplayProcessor.flushCurrentEventBatchAsync$lambda$13(this.f$0, list, n5A);
            }
        });
    }

    @Override // com.contentsquare.android.sdk.AbstractRunnableC0327u3
    @UiThread
    public void onDraw(@NotNull Window window) {
        List<? extends AbstractC0211i6> list;
        Intrinsics.checkNotNullParameter(window, "window");
        try {
            C0359x7 c0359x7 = this.throttleOperator;
            C0219j4 c0219j4 = this.qualitySettings;
            c0359x7.c = 1000 / c0219j4.g;
            R3 r3 = c0219j4.e;
            r3.a.getClass();
            r3.d = SystemClock.elapsedRealtime();
            C0351x c0351x = this.animationSupervisor;
            if (c0351x != null) {
                c0351x.a();
            }
            N5 n5A = this.sessionStateManager.a();
            C0323u c0323u = this.androidViewToViewLightConverter;
            View decorView = window.getDecorView();
            Intrinsics.checkNotNullExpressionValue(decorView, "window.decorView");
            ViewLight viewLightA = c0323u.a(decorView);
            U1 u1 = this.forceMaskingResolver;
            View decorView2 = window.getDecorView();
            Intrinsics.checkNotNullExpressionValue(decorView2, "window.decorView");
            boolean z = u1.a(decorView2) != 1;
            H1 h1 = this.eventsProvidersManager;
            synchronized (h1) {
                list = CollectionsKt.toList(h1.a);
                h1.a.clear();
            }
            if (!this.bridgeManager.isFlutterRegistered() || !this.bridgeManager.isSessionReplayEnabled()) {
                captureAndProcessScreen(window, viewLightA, n5A, list, z);
            } else if (FlutterInterface.isFirstFlutterEventAdded()) {
                completeUiThreadProcess(viewLightA, null, n5A, list, z);
            }
        } catch (Exception e) {
            Q2.a(this.logger, "Something went wrong in onDraw.", e);
        }
    }

    @Override // com.contentsquare.android.sdk.O5
    public void onPreScreenNumberChange(@NotNull final N5 currentSessionState) {
        final List list;
        Intrinsics.checkNotNullParameter(currentSessionState, "currentSessionState");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        H1 h1 = this.eventsProvidersManager;
        synchronized (h1) {
            list = CollectionsKt.toList(h1.a);
            h1.a.clear();
        }
        C0341v7 c0341v7 = C0255n0.a;
        C0255n0.a(new InterfaceRunnableC0245m0() { // from class: com.contentsquare.android.internal.features.sessionreplay.processing.SessionReplayProcessor$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                SessionReplayProcessor.onPreScreenNumberChange$lambda$6(this.f$0, jCurrentTimeMillis, list, currentSessionState);
            }
        });
        triggerSingleFrameProcessingManually();
    }

    public final void startProcess(boolean isNewSession) {
        this.startStopEventProvider.a(isNewSession);
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.recordingStartTimeProvider.a = jCurrentTimeMillis;
        synchronized (this.batchModificationLock) {
            this.screenViewEventProvider.a.a(CollectionsKt.listOf(new C0160d5(jCurrentTimeMillis)));
            Unit unit = Unit.INSTANCE;
        }
        this.bridgeManager.setSessionReplayCapture(this.onDrawObserver);
        C0333v c0333v = this.animationCompletionHandler;
        if (c0333v != null) {
            ViewTreeObserverOnPreDrawListenerC0337v3 viewTreeObserverOnPreDrawListenerC0337v3 = this.onDrawObserver;
            viewTreeObserverOnPreDrawListenerC0337v3.getClass();
            Intrinsics.checkNotNullParameter(c0333v, "onPreDrawListener");
            viewTreeObserverOnPreDrawListenerC0337v3.d.add(c0333v);
        }
        Activity activity = this.liveActivityProvider.a.get();
        if (activity != null) {
            ViewTreeObserverOnPreDrawListenerC0337v3 viewTreeObserverOnPreDrawListenerC0337v4 = this.onDrawObserver;
            viewTreeObserverOnPreDrawListenerC0337v4.getClass();
            Intrinsics.checkNotNullParameter(activity, "activity");
            ViewTreeObserver viewTreeObserverA = viewTreeObserverOnPreDrawListenerC0337v4.a();
            if (viewTreeObserverA != null) {
                viewTreeObserverA.removeOnPreDrawListener(viewTreeObserverOnPreDrawListenerC0337v4);
                viewTreeObserverOnPreDrawListenerC0337v4.a.d("Listener to onDraw removed.");
            }
            FlutterInterface.setOnFlutterEventListener(null);
            viewTreeObserverOnPreDrawListenerC0337v4.e = new WeakReference<>(activity.getWindow());
            ViewTreeObserver viewTreeObserverA2 = viewTreeObserverOnPreDrawListenerC0337v4.a();
            if (viewTreeObserverA2 != null) {
                viewTreeObserverA2.addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC0337v4);
                viewTreeObserverOnPreDrawListenerC0337v4.a.d("Listen to draws.");
            }
            FlutterInterface.setOnFlutterEventListener(viewTreeObserverOnPreDrawListenerC0337v4);
            this.onDrawObserver.onPreDraw();
        }
        this.lifecycleCallbacks.a();
        this.lifecycleOwner.getLifecycle().addObserver(this.lifecycleObserver);
        this.sessionStateManager.d = this;
        if (this.sessionReplayTreeLogger.a.getBoolean(PreferencesKey.DEVELOPER_SESSION_REPLAY_LOG_VIEWLIGHT_TREE, false) && isNewSession) {
            K5 k5 = this.sessionReplayTreeLogger;
            k5.d = null;
            k5.c = null;
            k5.e = 0;
            if (k5.f.exists()) {
                FilesKt.deleteRecursively(k5.f);
            }
        }
        this.isProcessStarted = true;
    }

    public final void stopProcess() {
        Iterator<T> it = this.stoppableEventProviders.iterator();
        while (it.hasNext()) {
            ((R6) it.next()).a();
        }
        H1 h1 = this.eventsProvidersManager;
        synchronized (h1) {
            h1.a.clear();
        }
        this.lifecycleCallbacks.b();
        C0333v c0333v = this.animationCompletionHandler;
        if (c0333v != null) {
            ViewTreeObserverOnPreDrawListenerC0337v3 viewTreeObserverOnPreDrawListenerC0337v3 = this.onDrawObserver;
            viewTreeObserverOnPreDrawListenerC0337v3.getClass();
            Intrinsics.checkNotNullParameter(c0333v, "onPreDrawListener");
            viewTreeObserverOnPreDrawListenerC0337v3.d.remove(c0333v);
        }
        ViewTreeObserverOnPreDrawListenerC0337v3 viewTreeObserverOnPreDrawListenerC0337v4 = this.onDrawObserver;
        ViewTreeObserver viewTreeObserverA = viewTreeObserverOnPreDrawListenerC0337v4.a();
        if (viewTreeObserverA != null) {
            viewTreeObserverA.removeOnPreDrawListener(viewTreeObserverOnPreDrawListenerC0337v4);
            viewTreeObserverOnPreDrawListenerC0337v4.a.d("Listener to onDraw removed.");
        }
        FlutterInterface.setOnFlutterEventListener(null);
        this.recyclableViewAppearance.c.a.evictAll();
        W w = this.recyclableViewAppearance.d;
        w.a.clear();
        w.b.clear();
        this.lifecycleOwner.getLifecycle().removeObserver(this.lifecycleObserver);
        this.bridgeManager.enableSessionReplay(false);
        this.bridgeManager.setSessionReplayCapture(null);
        this.sessionStateManager.d = null;
        this.isProcessStarted = false;
    }

    @VisibleForTesting
    public final void storeAndSendSrEvents(@NotNull final Q batchToStore) {
        boolean z;
        Intrinsics.checkNotNullParameter(batchToStore, "batchToStore");
        C0341v7 c0341v7 = C0354x2.a;
        InterfaceRunnableC0345w2 interfaceRunnableC0345w2 = new InterfaceRunnableC0345w2() { // from class: com.contentsquare.android.internal.features.sessionreplay.processing.SessionReplayProcessor$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                SessionReplayProcessor.storeAndSendSrEvents$lambda$10(this.f$0, batchToStore);
            }
        };
        Intrinsics.checkNotNullParameter(interfaceRunnableC0345w2, "task");
        C0341v7 c0341v8 = C0354x2.a;
        synchronized (c0341v8) {
            try {
                Intrinsics.checkNotNullParameter(interfaceRunnableC0345w2, "task");
                try {
                    c0341v8.a.execute(interfaceRunnableC0345w2);
                    z = true;
                } catch (RejectedExecutionException e) {
                    c0341v8.b.d(e, "addTask failed");
                    z = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            return;
        }
        C0354x2.b.e("the IOThreadPool is full, a task was skipped");
    }

    @UiThread
    @VisibleForTesting
    public final void switchToWorkerThread(@NotNull final ViewLight viewLight, final long timestamp, @Nullable final C0126a1<T4.d> screenCaptureDeferredResult, @NotNull final N5 sessionState, @NotNull final List<? extends AbstractC0211i6> srEvents, final boolean shouldForceMasking) {
        boolean z;
        Intrinsics.checkNotNullParameter(viewLight, "viewLight");
        Intrinsics.checkNotNullParameter(sessionState, "sessionState");
        Intrinsics.checkNotNullParameter(srEvents, "srEvents");
        C0341v7 c0341v7 = C0255n0.a;
        InterfaceRunnableC0245m0 interfaceRunnableC0245m0 = new InterfaceRunnableC0245m0() { // from class: com.contentsquare.android.internal.features.sessionreplay.processing.SessionReplayProcessor$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                SessionReplayProcessor.switchToWorkerThread$lambda$7(screenCaptureDeferredResult, this, viewLight, timestamp, sessionState, srEvents, shouldForceMasking);
            }
        };
        Intrinsics.checkNotNullParameter(interfaceRunnableC0245m0, "task");
        C0341v7 c0341v8 = C0255n0.a;
        synchronized (c0341v8) {
            Intrinsics.checkNotNullParameter(interfaceRunnableC0245m0, "task");
            try {
                c0341v8.a.execute(interfaceRunnableC0245m0);
                z = true;
            } catch (RejectedExecutionException e) {
                c0341v8.b.d(e, "addTask failed");
                z = false;
            }
        }
        if (z) {
            return;
        }
        C0255n0.b.e("the CPUThreadPool is full, a task was skipped");
    }

    public SessionReplayProcessor(Application application, D5 d5, N4 n4, Z2 z2, DeviceInfo deviceInfo, ViewTreeObserverOnPreDrawListenerC0337v3 viewTreeObserverOnPreDrawListenerC0337v3, M2 m2, LifecycleOwner lifecycleOwner, C0219j4 c0219j4, U u, H1 h1, List list, InterfaceC0293q8 interfaceC0293q8, I6 i6, I i, P5 p5, Handler handler, E5 e5, C0359x7 c0359x7, C0221j6 c0221j6, C0351x c0351x, C0333v c0333v, U1 u1, C0323u c0323u, T4 t4, C0328u4 c0328u4, BridgeManager bridgeManager, J1 j1, C0289q4 c0289q4, C0279p4 c0279p4, J2 j2, I2 i2, C0286q1 c0286q1, C0295r1 c0295r1, C0335v1 c0335v1, C0344w1 c0344w1, C0358x6 c0358x6, S s, C0170e5 c0170e5, C0147c2 c0147c2, Logger logger, K5 k5, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        C0351x c0351x2;
        C0323u c0323u2;
        J1 j3;
        C0358x6 c0358x7;
        K5 k6;
        Handler handler2 = (i3 & 65536) != 0 ? new Handler(Looper.getMainLooper()) : handler;
        E5 e6 = (i3 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CACHE_FILE_EXISTS_BUT_CANNOT_BE_READ) != 0 ? new E5(application, viewTreeObserverOnPreDrawListenerC0337v3) : e5;
        C0359x7 c0359x8 = (i3 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_UNSUPPORTED_API_VERSION) != 0 ? new C0359x7(new SystemInstantiable(), handler2, 200L) : c0359x7;
        ComposeInterface composeInterface = null;
        if ((i3 & Constants.MB) != 0) {
            CoreModule.Companion companion = CoreModule.INSTANCE;
            if (C0352x0.a(companion.getInstance(), JsonConfigFeatureFlagNames.SR_DETECT_ANIMATIONS) || companion.safeInstance(application).getPreferencesStore().getBoolean(PreferencesKey.DEVELOPER_SESSION_REPLAY_FORCE_ANIMATION_DETECTION, false)) {
                SystemInstantiable systemInstantiable = new SystemInstantiable();
                c0351x2 = new C0351x(systemInstantiable, new C0342w(), new C0360y(c0221j6, systemInstantiable));
            } else {
                c0351x2 = null;
            }
        } else {
            c0351x2 = c0351x;
        }
        C0333v c0333v2 = (i3 & 2097152) != 0 ? c0351x2 != null ? new C0333v(c0351x2, handler2) : null : c0333v;
        U1 u2 = (i3 & 4194304) != 0 ? new U1(d5, c0351x2) : u1;
        if ((i3 & 8388608) != 0) {
            SystemInstantiable systemInstantiable2 = new SystemInstantiable();
            CoreModule companion2 = CoreModule.INSTANCE.getInstance();
            if (companion2 != null && C0352x0.a(companion2, JsonConfigFeatureFlagNames.SR_JETPACK_COMPOSE)) {
                composeInterface = (ComposeInterface) C0148c3.c.getValue();
            }
            c0323u2 = new C0323u(systemInstantiable2, z2, composeInterface, c0351x2);
        } else {
            c0323u2 = c0323u;
        }
        T4 t5 = (i3 & 16777216) != 0 ? new T4() : t4;
        C0328u4 c0328u5 = (i3 & 33554432) != 0 ? new C0328u4() : c0328u4;
        if ((i3 & 134217728) != 0) {
            j3 = new J1(bridgeManager.isFlutterRegistered() ? SessionRecordingV1.EventPayload.Position.POSITION_RELATIVE : SessionRecordingV1.EventPayload.Position.POSITION_ABSOLUTE);
        } else {
            j3 = j1;
        }
        C0289q4 c0289q5 = (i3 & 268435456) != 0 ? new C0289q4(n4) : c0289q4;
        C0279p4 c0279p5 = (i3 & 536870912) != 0 ? new C0279p4() : c0279p4;
        J2 j4 = (i3 & 1073741824) != 0 ? new J2() : j2;
        I2 i5 = (i3 & Integer.MIN_VALUE) != 0 ? new I2(j4) : i2;
        C0286q1 c0286q2 = (i4 & 1) != 0 ? new C0286q1() : c0286q1;
        C0295r1 c0295r2 = (i4 & 2) != 0 ? new C0295r1(c0286q2) : c0295r1;
        C0335v1 c0335v2 = (i4 & 4) != 0 ? new C0335v1() : c0335v1;
        C0344w1 c0344w2 = (i4 & 8) != 0 ? new C0344w1(c0335v2) : c0344w1;
        if ((i4 & 16) != 0) {
            CoreModule.Companion companion3 = CoreModule.INSTANCE;
            c0358x7 = new C0358x6(d5, new C0246m1(companion3.safeInstance(application).getConfiguration(), companion3.safeInstance(application).getPreferencesStore()), new L7(companion3.safeInstance(application).getPreferencesStore()), CollectionsKt.listOf(new J7[]{c0289q5, c0279p5, i5, c0295r2, c0344w2}), (HeapInterface) C0148c3.d.getValue(), deviceInfo.getBuildInformation());
        } else {
            c0358x7 = c0358x6;
        }
        S s2 = (i4 & 32) != 0 ? new S(deviceInfo, d5, u) : s;
        C0170e5 c0170e6 = (i4 & 64) != 0 ? new C0170e5(j3) : c0170e5;
        C0147c2 c0147c3 = (i4 & 128) != 0 ? new C0147c2() : c0147c2;
        Logger logger2 = (i4 & 256) != 0 ? new Logger("SessionReplayProcessor") : logger;
        if ((i4 & 512) != 0) {
            Context applicationContext = application.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "application.applicationContext");
            k6 = new K5(applicationContext, CoreModule.INSTANCE.safeInstance(application).getPreferencesStore());
        } else {
            k6 = k5;
        }
        this(application, d5, n4, z2, deviceInfo, viewTreeObserverOnPreDrawListenerC0337v3, m2, lifecycleOwner, c0219j4, u, h1, list, interfaceC0293q8, i6, i, p5, handler2, e6, c0359x8, c0221j6, c0351x2, c0333v2, u2, c0323u2, t5, c0328u5, bridgeManager, j3, c0289q5, c0279p5, j4, i5, c0286q2, c0295r2, c0335v2, c0344w2, c0358x7, s2, c0170e6, c0147c3, logger2, k6);
    }
}
