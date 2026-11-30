package com.disney.wdpro.paymentsui.fragments;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.m0;
import androidx.lifecycle.f0;
import androidx.lifecycle.r0;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.park.actionsheet.anim.ActionSheetAnimator;
import com.disney.wdpro.paymentsui.fragments.PaymentFragment;
import java.io.IOException;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.z0;
import r30.BasicCardDetails;
import r30.DisplayCard;
import t30.v;
import t30.z;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000Ä\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b2\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 å\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\t2\u00020\n2\u00020\u000b2\u00020\f2\u00020\r2\u00020\u000e2\u00020\u000f2\u00020\u0010:\u0004¢\u0001\u009f\u0001B\u0007¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aH\u0082@¢\u0006\u0004\b\u001b\u0010\u001cJ+\u0010\"\u001a\u00020\u001a\"\b\b\u0000\u0010\u001e*\u00020\u001d2\u0006\u0010\u001f\u001a\u00028\u00002\b\b\u0002\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u001aH\u0002¢\u0006\u0004\b$\u0010\u0012J+\u0010%\u001a\u00020\u001a\"\b\b\u0000\u0010\u001e*\u00020\u001d2\u0006\u0010\u001f\u001a\u00028\u00002\b\b\u0002\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b%\u0010#J\u000f\u0010&\u001a\u00020\u001aH\u0002¢\u0006\u0004\b&\u0010\u0012J\u0017\u0010)\u001a\u00020\u001a2\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u001aH\u0002¢\u0006\u0004\b+\u0010\u0012J\u000f\u0010,\u001a\u00020\u001aH\u0002¢\u0006\u0004\b,\u0010\u0012J\u001b\u0010/\u001a\u00020\u001a2\n\b\u0002\u0010.\u001a\u0004\u0018\u00010-H\u0002¢\u0006\u0004\b/\u00100J\u0019\u00103\u001a\u00020\u001a2\b\u00102\u001a\u0004\u0018\u000101H\u0002¢\u0006\u0004\b3\u00104J\u000f\u00106\u001a\u000205H\u0016¢\u0006\u0004\b6\u00107J\u0019\u0010:\u001a\u00020\u001a2\b\u00109\u001a\u0004\u0018\u000108H\u0016¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020\u001aH\u0016¢\u0006\u0004\b<\u0010\u0012J\u000f\u0010=\u001a\u00020\u001aH\u0016¢\u0006\u0004\b=\u0010\u0012J-\u0010>\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u00109\u001a\u0004\u0018\u000108H\u0016¢\u0006\u0004\b>\u0010?J\u0017\u0010B\u001a\u00020\u001a2\u0006\u0010A\u001a\u00020@H\u0016¢\u0006\u0004\bB\u0010CJ\r\u0010D\u001a\u00020\u001a¢\u0006\u0004\bD\u0010\u0012J\u000f\u0010E\u001a\u00020\u001aH\u0016¢\u0006\u0004\bE\u0010\u0012J\u0017\u0010H\u001a\u00020\u001a2\u0006\u0010G\u001a\u00020FH\u0016¢\u0006\u0004\bH\u0010IJ#\u0010L\u001a\u00020\u001a2\u0012\u0010K\u001a\u000e\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u0002050JH\u0016¢\u0006\u0004\bL\u0010MJ!\u0010P\u001a\u00020\u001a2\u0006\u0010O\u001a\u00020N2\b\u0010.\u001a\u0004\u0018\u00010-H\u0016¢\u0006\u0004\bP\u0010QJ!\u0010R\u001a\u00020\u001a2\u0006\u0010O\u001a\u00020N2\b\u0010.\u001a\u0004\u0018\u00010-H\u0016¢\u0006\u0004\bR\u0010QJ\u000f\u0010S\u001a\u00020\u001aH\u0016¢\u0006\u0004\bS\u0010\u0012J!\u0010T\u001a\u00020\u001a2\u0006\u0010O\u001a\u00020N2\b\u0010.\u001a\u0004\u0018\u00010-H\u0016¢\u0006\u0004\bT\u0010QJ#\u0010V\u001a\u00020\u001a2\b\u0010U\u001a\u0004\u0018\u00010 2\b\u0010.\u001a\u0004\u0018\u00010-H\u0016¢\u0006\u0004\bV\u0010WJ#\u0010X\u001a\u00020\u001a2\b\u0010U\u001a\u0004\u0018\u00010 2\b\u0010.\u001a\u0004\u0018\u00010-H\u0016¢\u0006\u0004\bX\u0010WJ!\u0010Y\u001a\u00020\u001a2\b\u0010U\u001a\u0004\u0018\u00010 2\u0006\u0010.\u001a\u00020-H\u0016¢\u0006\u0004\bY\u0010WJ!\u0010Z\u001a\u00020\u001a2\b\u0010U\u001a\u0004\u0018\u00010 2\u0006\u0010.\u001a\u00020-H\u0016¢\u0006\u0004\bZ\u0010WJ\u0019\u0010[\u001a\u00020\u001a2\b\u0010.\u001a\u0004\u0018\u00010-H\u0016¢\u0006\u0004\b[\u00100J\u0019\u0010\\\u001a\u00020\u001a2\b\u0010.\u001a\u0004\u0018\u00010-H\u0016¢\u0006\u0004\b\\\u00100J\u0019\u0010]\u001a\u00020\u001a2\b\u0010.\u001a\u0004\u0018\u00010-H\u0016¢\u0006\u0004\b]\u00100J\u0019\u0010_\u001a\u00020\u001a2\b\u0010^\u001a\u0004\u0018\u00010-H\u0016¢\u0006\u0004\b_\u00100J\u001f\u0010b\u001a\u00020\u001a2\u0006\u0010`\u001a\u00020-2\u0006\u0010a\u001a\u000205H\u0016¢\u0006\u0004\bb\u0010cJ'\u0010e\u001a\u00020\u001a2\u0006\u0010`\u001a\u00020-2\u0006\u0010a\u001a\u0002052\u0006\u0010d\u001a\u000205H\u0016¢\u0006\u0004\be\u0010fJ\u000f\u0010g\u001a\u00020\u001aH\u0016¢\u0006\u0004\bg\u0010\u0012J\u0019\u0010h\u001a\u00020\u001a2\b\u0010.\u001a\u0004\u0018\u00010-H\u0016¢\u0006\u0004\bh\u00100J\u0017\u0010j\u001a\u00020\u001a2\u0006\u0010i\u001a\u00020 H\u0016¢\u0006\u0004\bj\u0010kJ\u0017\u0010m\u001a\u00020\u001a2\u0006\u0010l\u001a\u00020 H\u0016¢\u0006\u0004\bm\u0010kJ\u0019\u0010n\u001a\u00020\u001a2\b\u00102\u001a\u0004\u0018\u000101H\u0016¢\u0006\u0004\bn\u00104J\u000f\u0010o\u001a\u00020\u001aH\u0016¢\u0006\u0004\bo\u0010\u0012J\u0019\u0010p\u001a\u00020\u001a2\b\u00102\u001a\u0004\u0018\u000101H\u0016¢\u0006\u0004\bp\u00104J\u000f\u0010q\u001a\u00020\u001aH\u0016¢\u0006\u0004\bq\u0010\u0012J\u000f\u0010r\u001a\u00020\u001aH\u0016¢\u0006\u0004\br\u0010\u0012J\u000f\u0010s\u001a\u00020\u001aH\u0016¢\u0006\u0004\bs\u0010\u0012J\u000f\u0010t\u001a\u00020\u001aH\u0016¢\u0006\u0004\bt\u0010\u0012J\u000f\u0010u\u001a\u00020\u001aH\u0016¢\u0006\u0004\bu\u0010\u0012J\u000f\u0010v\u001a\u00020\u001aH\u0016¢\u0006\u0004\bv\u0010\u0012J\u000f\u0010w\u001a\u00020\u001aH\u0016¢\u0006\u0004\bw\u0010\u0012J\u000f\u0010x\u001a\u00020\u001aH\u0016¢\u0006\u0004\bx\u0010\u0012J\u000f\u0010y\u001a\u00020\u001aH\u0016¢\u0006\u0004\by\u0010\u0012J\u0017\u0010z\u001a\u00020\u001a2\u0006\u0010.\u001a\u00020-H\u0016¢\u0006\u0004\bz\u00100J\u000f\u0010{\u001a\u00020\u001aH\u0016¢\u0006\u0004\b{\u0010\u0012J\u000f\u0010|\u001a\u00020\u001aH\u0016¢\u0006\u0004\b|\u0010\u0012J\u0017\u0010}\u001a\u00020\u001a2\u0006\u0010.\u001a\u00020-H\u0016¢\u0006\u0004\b}\u00100J\u0017\u0010~\u001a\u00020\u001a2\u0006\u0010.\u001a\u00020-H\u0016¢\u0006\u0004\b~\u00100J\u0017\u0010\u007f\u001a\u00020\u001a2\u0006\u0010.\u001a\u00020-H\u0016¢\u0006\u0004\b\u007f\u00100J.\u0010\u0084\u0001\u001a\u00020\u001a2\u0007\u0010\u0080\u0001\u001a\u00020 2\u0011\u0010\u0083\u0001\u001a\f\u0012\u0005\u0012\u00030\u0082\u0001\u0018\u00010\u0081\u0001H\u0016¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J\u001a\u0010\u0086\u0001\u001a\u00020\u001a2\u0007\u0010\u0080\u0001\u001a\u00020 H\u0016¢\u0006\u0005\b\u0086\u0001\u0010kJ\u0019\u0010\u0087\u0001\u001a\u00020\u001a2\u0006\u0010^\u001a\u00020-H\u0016¢\u0006\u0005\b\u0087\u0001\u00100J'\u0010\u008b\u0001\u001a\u00020\u001a2\u0007\u0010\u0088\u0001\u001a\u00020 2\n\u0010\u008a\u0001\u001a\u0005\u0018\u00010\u0089\u0001H\u0016¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001J\u0011\u0010\u008d\u0001\u001a\u00020\u001aH\u0016¢\u0006\u0005\b\u008d\u0001\u0010\u0012J<\u0010\u0091\u0001\u001a\u00020\u001a2\u0007\u0010\u008e\u0001\u001a\u00020 2\n\u0010\u0083\u0001\u001a\u0005\u0018\u00010\u008f\u00012\n\u0010\u008a\u0001\u001a\u0005\u0018\u00010\u0089\u00012\u0007\u0010\u0090\u0001\u001a\u00020 H\u0016¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001J\u001a\u0010\u0094\u0001\u001a\u00020\u001a2\u0007\u0010\u0093\u0001\u001a\u00020-H\u0016¢\u0006\u0005\b\u0094\u0001\u00100J'\u0010\u0098\u0001\u001a\u00020\u001a2\u0007\u0010\u0095\u0001\u001a\u00020 2\n\u0010\u0097\u0001\u001a\u0005\u0018\u00010\u0096\u0001H\u0016¢\u0006\u0006\b\u0098\u0001\u0010\u0099\u0001J\u001c\u0010\u009c\u0001\u001a\u00020\u001a2\b\u0010\u009b\u0001\u001a\u00030\u009a\u0001H\u0016¢\u0006\u0006\b\u009c\u0001\u0010\u009d\u0001J1\u0010\u009f\u0001\u001a\u00020\u001a2\b\u0010\u009b\u0001\u001a\u00030\u009a\u00012\u0013\u0010\u009e\u0001\u001a\u000e\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u0002050JH\u0016¢\u0006\u0006\b\u009f\u0001\u0010 \u0001J\u0011\u0010¡\u0001\u001a\u00020\u001aH\u0016¢\u0006\u0005\b¡\u0001\u0010\u0012J\u001a\u0010¢\u0001\u001a\u00020\u001a2\u0006\u0010a\u001a\u000205H\u0016¢\u0006\u0006\b¢\u0001\u0010£\u0001J\u0011\u0010¤\u0001\u001a\u00020\u001aH\u0016¢\u0006\u0005\b¤\u0001\u0010\u0012J\u001a\u0010¦\u0001\u001a\u00020\u001a2\u0007\u0010¥\u0001\u001a\u00020 H\u0016¢\u0006\u0005\b¦\u0001\u0010kJ/\u0010¨\u0001\u001a\u00020\u001a2\u0006\u0010a\u001a\u0002052\u0007\u0010§\u0001\u001a\u0002052\n\u0010\u008a\u0001\u001a\u0005\u0018\u00010\u0089\u0001H\u0016¢\u0006\u0006\b¨\u0001\u0010©\u0001J\u001a\u0010«\u0001\u001a\u00020\u001a2\u0007\u0010ª\u0001\u001a\u00020 H\u0016¢\u0006\u0005\b«\u0001\u0010kJ\u0011\u0010¬\u0001\u001a\u00020\u001aH\u0016¢\u0006\u0005\b¬\u0001\u0010\u0012J\u0019\u0010\u00ad\u0001\u001a\u00020\u001a2\u0006\u0010^\u001a\u00020-H\u0016¢\u0006\u0005\b\u00ad\u0001\u00100R\u0019\u0010®\u0001\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b®\u0001\u0010¯\u0001R\u001c\u0010±\u0001\u001a\u0005\u0018\u00010°\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b±\u0001\u0010²\u0001R\u0019\u0010³\u0001\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b³\u0001\u0010¯\u0001R\u001a\u0010µ\u0001\u001a\u00030´\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bµ\u0001\u0010¶\u0001R\u0019\u0010·\u0001\u001a\u0002058\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b·\u0001\u0010¸\u0001R\u0019\u0010¹\u0001\u001a\u0002058\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¹\u0001\u0010¸\u0001R\u0019\u0010º\u0001\u001a\u0002058\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bº\u0001\u0010¸\u0001R\u0019\u0010»\u0001\u001a\u0002058\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b»\u0001\u0010¸\u0001R\u0019\u0010¼\u0001\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¼\u0001\u0010¯\u0001R\u0019\u0010½\u0001\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b½\u0001\u0010¯\u0001R\u0019\u0010¾\u0001\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¾\u0001\u0010¯\u0001R\u0019\u0010¿\u0001\u001a\u0002058\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¿\u0001\u0010¸\u0001R\u001b\u0010À\u0001\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÀ\u0001\u0010Á\u0001R\u001a\u0010Ã\u0001\u001a\u00030Â\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÃ\u0001\u0010Ä\u0001R\u001a\u0010Æ\u0001\u001a\u00030Å\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÆ\u0001\u0010Ç\u0001R\u001c\u0010É\u0001\u001a\u0005\u0018\u00010È\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÉ\u0001\u0010Ê\u0001R\u001c\u0010Ì\u0001\u001a\u0005\u0018\u00010Ë\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÌ\u0001\u0010Í\u0001R\u001c\u0010Ï\u0001\u001a\u0005\u0018\u00010Î\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÏ\u0001\u0010Ð\u0001R\u001c\u0010Ò\u0001\u001a\u0005\u0018\u00010Ñ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÒ\u0001\u0010Ó\u0001R\u001c\u0010Õ\u0001\u001a\u0005\u0018\u00010Ô\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÕ\u0001\u0010Ö\u0001R#\u0010Ù\u0001\u001a\f\u0012\u0005\u0012\u00030Ø\u0001\u0018\u00010×\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÙ\u0001\u0010Ú\u0001R\u001a\u0010Ý\u0001\u001a\u0005\u0018\u00010°\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\bÛ\u0001\u0010Ü\u0001R*\u0010ß\u0001\u001a\u00030Þ\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bß\u0001\u0010à\u0001\u001a\u0006\bá\u0001\u0010â\u0001\"\u0006\bã\u0001\u0010ä\u0001¨\u0006æ\u0001"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/PaymentFragment;", "Lcom/disney/wdpro/commons/f;", "Lcom/disney/wdpro/paymentsui/fragments/k$b;", "Lcom/disney/wdpro/paymentsui/fragments/m$b;", "Lcom/disney/wdpro/paymentsui/fragments/b$a;", "Lcom/disney/wdpro/paymentsui/fragments/d$b;", "Lcom/disney/wdpro/paymentsui/fragments/s$a;", "Lcom/disney/wdpro/paymentsui/fragments/a$b;", "Lcom/disney/wdpro/paymentsui/fragments/q$b;", "Lcom/disney/wdpro/paymentsui/fragments/n$a;", "Lcom/disney/wdpro/paymentsui/fragments/j$a;", "Lcom/disney/wdpro/paymentsui/fragments/e$a;", "Lcom/disney/wdpro/paymentsui/fragments/u$b;", "Lcom/disney/wdpro/paymentsui/fragments/g$a;", "Lcom/disney/wdpro/paymentsui/fragments/r$b;", "Lcom/disney/wdpro/paymentsui/fragments/p$b;", "Lcom/disney/wdpro/paymentsui/fragments/t$b;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "J2", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Landroid/view/View;", "", "z2", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/fragment/app/Fragment;", "T", "fragment", "", "addToBackStack", "F2", "(Landroidx/fragment/app/Fragment;Z)V", "D2", "H2", "E2", "", "sessionLength", "O2", "(D)V", "V1", "C2", "Lr30/b;", "displayCard", "A2", "(Lr30/b;)V", "Lcom/disney/wdpro/payments/models/a;", "address", "B2", "(Lcom/disney/wdpro/payments/models/a;)V", "", "getAnalyticsPageName", "()Ljava/lang/String;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onDestroyView", "onDestroy", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "w2", "navigateBack", "", "height", "P0", "(I)V", "", "images", "t0", "(Ljava/util/Map;)V", "Lcom/disney/wdpro/payments/models/n;", "session", "M", "(Lcom/disney/wdpro/payments/models/n;Lr30/b;)V", "N", "R1", "H0", "isSecRequired", "a0", "(Ljava/lang/Boolean;Lr30/b;)V", "L", "e2", "e1", "U", "R", "G", "card", "p", "pendingNewRewardsCard", "title", "I", "(Lr30/b;Ljava/lang/String;)V", "walletHeader", "l0", "(Lr30/b;Ljava/lang/String;Ljava/lang/String;)V", "h1", "T0", "shouldDisplay", "J0", "(Z)V", "showWarning", "D", "h2", "O1", "P", "E", "s0", "n", "u", "r1", "S0", "W", "Q", "h0", "a2", "l1", "x0", "H1", "Q1", "X1", "ready", "", "Lr30/a;", "cards", "e", "(ZLjava/util/List;)V", "g", "h", "loaded", "", "error", "f", "(ZLjava/lang/Throwable;)V", "F", "processed", "Lcom/disney/wdpro/payments/models/m;", "canRetry", "d", "(ZLcom/disney/wdpro/payments/models/m;Ljava/lang/Throwable;Z)V", "removed", "m1", "isAvailable", "Lg30/a;", "cardTypeToPreSelect", "B", "(ZLg30/a;)V", "Ln30/c;", "event", "o", "(Ln30/c;)V", "contextMap", "a", "(Ln30/c;Ljava/util/Map;)V", "q", "b", "(Ljava/lang/String;)V", "t", "loading", "i", "subtitle", "j0", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V", "compact", "c", "y", "v", "isCurrentlyCompact", "Z", "Lnp/m;", "_binding", "Lnp/m;", "retainData", "Lv30/c;", "viewModel", "Lv30/c;", "sessionToken", "Ljava/lang/String;", "clientId", "authToken", "hmac", "useLoader", "displayAsNested", "displayFormOnly", "hmacVersion", "rootView", "Landroid/view/View;", "Ln30/a;", "displayStyle", "Ln30/a;", "Lcom/disney/wdpro/paymentsui/fragments/PaymentFragment$b;", "onPaymentReadyListener", "Lcom/disney/wdpro/paymentsui/fragments/PaymentFragment$b;", "Lcom/disney/wdpro/paymentsui/fragments/k;", "payFrag", "Lcom/disney/wdpro/paymentsui/fragments/k;", "Lcom/disney/wdpro/paymentsui/fragments/m;", "payCompactFrag", "Lcom/disney/wdpro/paymentsui/fragments/m;", "Lcom/disney/wdpro/paymentsui/fragments/d;", "creditCompactFrag", "Lcom/disney/wdpro/paymentsui/fragments/d;", "Lcom/disney/wdpro/paymentsui/fragments/b;", "creditFrag", "Lcom/disney/wdpro/paymentsui/fragments/b;", "Lcom/disney/wdpro/paymentsui/fragments/p;", "oneClickFrag", "Lcom/disney/wdpro/paymentsui/fragments/p;", "Ljava/lang/Class;", "Ls30/a;", "analyticsService", "Ljava/lang/Class;", "x2", "()Lnp/m;", "binding", "Lv30/d;", "viewModelFactory", "Lv30/d;", "y2", "()Lv30/d;", "setViewModelFactory", "(Lv30/d;)V", "Companion", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPaymentFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PaymentFragment.kt\ncom/disney/wdpro/paymentsui/fragments/PaymentFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,957:1\n1#2:958\n*E\n"})
public final class PaymentFragment extends com.disney.wdpro.commons.f implements k.b, m.b, com.disney.wdpro.paymentsui.fragments.b.a, com.disney.wdpro.paymentsui.fragments.d.b, s.a, a.b, q.b, n.a, j.a, com.disney.wdpro.paymentsui.fragments.e.a, u.b, com.disney.wdpro.paymentsui.fragments.g.a, r.b, p.b, t.b {
    private np.m _binding;
    private Class<s30.a> analyticsService;
    private String authToken;
    private String clientId;
    private com.disney.wdpro.paymentsui.fragments.d creditCompactFrag;
    private com.disney.wdpro.paymentsui.fragments.b creditFrag;
    private boolean displayAsNested;
    private boolean displayFormOnly;
    private String hmac;
    private boolean isCurrentlyCompact;
    private b onPaymentReadyListener;
    private p oneClickFrag;
    private m payCompactFrag;
    private k payFrag;
    private boolean retainData;
    private View rootView;
    private String sessionToken;
    private boolean useLoader;
    private v30.c viewModel;
    private String hmacVersion = "0";
    private n30.a displayStyle = n30.a.HYPERION;

    @Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J'\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H&¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0002H&¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00022\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H&¢\u0006\u0004\b\u0014\u0010\u0015J5\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00172\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0018\u001a\u00020\u0002H&¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ+\u0010\"\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u001b2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020 0\u001fH\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\u00072\u0006\u0010$\u001a\u00020 H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0007H\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010+\u001a\u00020\u00072\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b+\u0010,J\u0017\u0010.\u001a\u00020\u00072\u0006\u0010-\u001a\u00020\u0002H\u0016¢\u0006\u0004\b.\u0010\fJ\u0017\u00100\u001a\u00020\u00072\u0006\u0010/\u001a\u00020\u0002H\u0016¢\u0006\u0004\b0\u0010\fJ\u000f\u00101\u001a\u00020\u0007H\u0016¢\u0006\u0004\b1\u0010(J\u0017\u00102\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b2\u0010\u0010J!\u00106\u001a\u00020\u00072\u0006\u00103\u001a\u00020\u00022\b\u00105\u001a\u0004\u0018\u000104H\u0016¢\u0006\u0004\b6\u00107¨\u00068À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/PaymentFragment$b;", "Lt30/v;", "", "ready", "", "Lr30/a;", "cards", "", "e", "(ZLjava/util/List;)V", "canModify", "g", "(Z)V", "Lr30/b;", "card", "h", "(Lr30/b;)V", "loaded", "", "error", "f", "(ZLjava/lang/Throwable;)V", "processed", "Lcom/disney/wdpro/payments/models/m;", "canRetry", "d", "(ZLcom/disney/wdpro/payments/models/m;Ljava/lang/Throwable;Z)V", "Ln30/c;", "event", "o", "(Ln30/c;)V", "", "", "contextMap", "a", "(Ln30/c;Ljava/util/Map;)V", "title", "b", "(Ljava/lang/String;)V", "V1", "()V", "", "minutes", "j1", "(D)V", "loading", "i", "compact", "c", "y", "v", "available", "Lg30/a;", "cardTypeToPreSelect", "B", "(ZLg30/a;)V", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public interface b extends v {
        default void B(boolean available, g30.a cardTypeToPreSelect) {
        }

        default void V1() {
        }

        default void a(n30.c event, Map<String, String> contextMap) {
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(contextMap, "contextMap");
        }

        default void b(String title) {
            Intrinsics.checkNotNullParameter(title, "title");
        }

        default void c(boolean compact) {
        }

        void d(boolean processed, com.disney.wdpro.payments.models.m cards, Throwable error, boolean canRetry);

        void e(boolean ready, List<BasicCardDetails> cards);

        void f(boolean loaded, Throwable error);

        void g(boolean canModify);

        void h(DisplayCard card);

        default void i(boolean loading) {
        }

        default void j1(double minutes) {
        }

        default void o(n30.c event) {
            Intrinsics.checkNotNullParameter(event, "event");
        }

        default void v(DisplayCard card) {
            Intrinsics.checkNotNullParameter(card, "card");
        }

        default void y() {
        }
    }

    @Metadata(k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class c {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[n30.a.values().length];
            try {
                iArr[n30.a.HYPERION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[n30.a.SHOP_DISNEY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[n30.a.ONE_CLICK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Metadata(k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.paymentsui.fragments.PaymentFragment", f = "PaymentFragment.kt", i = {}, l = {216}, m = "initDeviceId", n = {}, s = {}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
    static final class d extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PaymentFragment.this.z2(this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.paymentsui.fragments.PaymentFragment$onReviewOrder$1", f = "PaymentFragment.kt", i = {0, 0}, l = {474}, m = "invokeSuspend", n = {"it", "$i$a$-let-PaymentFragment$onReviewOrder$1$1"}, s = {"L$0", "I$0"}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
    static final class e extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int I$0;
        Object L$0;
        int label;

        e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PaymentFragment.this.new e(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            m mVar;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                m mVar2 = PaymentFragment.this.payCompactFrag;
                if (mVar2 != null) {
                    PaymentFragment paymentFragment = PaymentFragment.this;
                    mVar2.Z2(n30.b.Review);
                    PaymentFragment.G2(paymentFragment, mVar2, false, 2, null);
                    this.L$0 = mVar2;
                    this.I$0 = 0;
                    this.label = 1;
                    if (z0.b(200L, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    mVar = mVar2;
                }
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mVar = (m) this.L$0;
            ResultKt.throwOnFailure(obj);
            mVar.h3(n30.b.Review);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.paymentsui.fragments.PaymentFragment$setupView$8$1", f = "PaymentFragment.kt", i = {}, l = {208}, m = "invokeSuspend", n = {}, s = {}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
    static final class f extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        f(Continuation<? super f> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PaymentFragment.this.new f(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                PaymentFragment paymentFragment = PaymentFragment.this;
                this.label = 1;
                if (paymentFragment.z2(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"kotlin/concurrent/TimersKt$timerTask$1", "Ljava/util/TimerTask;", "", "run", "()V", "kotlin-stdlib"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTimer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Timer.kt\nkotlin/concurrent/TimersKt$timerTask$1\n+ 2 PaymentFragment.kt\ncom/disney/wdpro/paymentsui/fragments/PaymentFragment\n*L\n1#1,148:1\n290#2,2:149\n*E\n"})
    public static final class g extends TimerTask {
        public g() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            PaymentFragment.this.V1();
        }
    }

    private final void A2(DisplayCard displayCard) {
        com.disney.wdpro.paymentsui.fragments.d dVarB = com.disney.wdpro.paymentsui.fragments.d.Companion.b(com.disney.wdpro.paymentsui.fragments.d.INSTANCE, displayCard, null, null, 6, null);
        this.creditCompactFrag = dVarB;
        if (dVarB != null) {
            G2(this, dVarB, false, 2, null);
        }
    }

    private final void B2(com.disney.wdpro.payments.models.a address) {
        G2(this, a.INSTANCE.a(address), false, 2, null);
    }

    private final void C2() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString("token");
            if (string != null) {
                this.sessionToken = string;
            }
            String string2 = arguments.getString("clientId");
            if (string2 != null) {
                this.clientId = string2;
            }
            String string3 = arguments.getString("authToken");
            if (string3 != null) {
                this.authToken = string3;
            }
            String string4 = arguments.getString("hmacToken");
            if (string4 != null) {
                this.hmac = string4;
            }
            this.useLoader = arguments.getBoolean("useLoader");
            this.displayAsNested = arguments.getBoolean("displayAsNested");
            Serializable serializable = arguments.getSerializable("displayStlye");
            if (serializable != null) {
                Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type com.disney.wdpro.paymentsui.constants.PaymentDisplayType");
                this.displayStyle = (n30.a) serializable;
            }
            this.displayFormOnly = arguments.getBoolean("displayFormOnly");
            String string5 = arguments.getString("hmacVersion");
            if (string5 != null) {
                this.hmacVersion = string5;
            }
            this.retainData = arguments.getBoolean("shouldRetainData");
            Serializable serializable2 = arguments.getSerializable("clientInterface");
            if (serializable2 != null) {
                Intrinsics.checkNotNull(serializable2, "null cannot be cast to non-null type java.lang.Class<com.disney.wdpro.paymentsui.service.DpayAnalyticsService>");
                this.analyticsService = (Class) serializable2;
            }
        }
    }

    private final void D2() {
        if (this.displayStyle == n30.a.SHOP_DISNEY) {
            if (this.payCompactFrag != null) {
                n();
            }
        } else {
            k kVar = this.payFrag;
            if (kVar != null) {
                kVar.Y3(!t30.e.INSTANCE.L());
            }
        }
    }

    private final void E2() {
        getChildFragmentManager().h1();
    }

    private final <T extends Fragment> void F2(T fragment, boolean addToBackStack) {
        m0 m0VarR = getChildFragmentManager().r();
        m0VarR.w(pm.f.payment_checkout_fragment, fragment, fragment.getClass().getSimpleName());
        if (addToBackStack) {
            m0VarR.i(fragment.getClass().getSimpleName());
        }
        m0VarR.k();
    }

    static /* synthetic */ void G2(PaymentFragment paymentFragment, Fragment fragment, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        paymentFragment.F2(fragment, z);
    }

    private final <T extends Fragment> void H2(T fragment, boolean addToBackStack) {
        int iX0 = getChildFragmentManager().x0();
        for (int i = 0; i < iX0; i++) {
            getChildFragmentManager().h1();
        }
        F2(fragment, addToBackStack);
    }

    static /* synthetic */ void I2(PaymentFragment paymentFragment, Fragment fragment, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        paymentFragment.H2(fragment, z);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    private final View J2(LayoutInflater inflater, ViewGroup container) throws NoWhenBranchMatchedException, IOException {
        String str;
        String str2;
        String str3;
        String str4;
        v30.c cVar;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        String str14;
        String str15;
        String str16;
        v30.c cVar2 = this.viewModel;
        v30.c cVar3 = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        if (cVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            cVar2 = null;
        }
        cVar2.C0().observe(requireActivity(), new o(new Function1() { // from class: p30.d8
            public final Object invoke(Object obj) {
                return PaymentFragment.K2(this.a, (Double) obj);
            }
        }));
        v30.c cVar4 = this.viewModel;
        if (cVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            cVar4 = null;
        }
        cVar4.e0().observe(getViewLifecycleOwner(), new z(new Function1() { // from class: p30.e8
            public final Object invoke(Object obj) {
                return PaymentFragment.L2(this.a, (Throwable) obj);
            }
        }));
        v30.c cVar5 = this.viewModel;
        if (cVar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            cVar5 = null;
        }
        cVar5.d0().observe(getViewLifecycleOwner(), new z(new Function1() { // from class: p30.f8
            public final Object invoke(Object obj) {
                return PaymentFragment.M2(this.a, ((Boolean) obj).booleanValue());
            }
        }));
        this._binding = np.m.c(inflater, container, false);
        np.m mVar = get_binding();
        this.rootView = mVar != null ? mVar.b() : null;
        v30.c cVar6 = this.viewModel;
        if (cVar6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            cVar6 = null;
        }
        cVar6.q1(this.displayStyle);
        int i = c.$EnumSwitchMapping$0[this.displayStyle.ordinal()];
        boolean z = true;
        char c2 = 1;
        if (i != 1) {
            if (i == 2) {
                m.Companion companion = m.INSTANCE;
                String str17 = this.sessionToken;
                if (str17 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sessionToken");
                    str9 = null;
                } else {
                    str9 = str17;
                }
                String str18 = this.clientId;
                if (str18 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clientId");
                    str10 = null;
                } else {
                    str10 = str18;
                }
                String str19 = this.authToken;
                if (str19 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("authToken");
                    str11 = null;
                } else {
                    str11 = str19;
                }
                String str20 = this.hmac;
                if (str20 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("hmac");
                    str12 = null;
                } else {
                    str12 = str20;
                }
                m mVarA = companion.a(str9, str10, str11, str12, this.useLoader, this.displayAsNested, this.displayStyle, this.hmacVersion);
                G2(this, mVarA, false, 2, null);
                this.payCompactFrag = mVarA;
            } else {
                if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                p.Companion companion2 = p.INSTANCE;
                String str21 = this.sessionToken;
                if (str21 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sessionToken");
                    str13 = null;
                } else {
                    str13 = str21;
                }
                String str22 = this.clientId;
                if (str22 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clientId");
                    str14 = null;
                } else {
                    str14 = str22;
                }
                String str23 = this.authToken;
                if (str23 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("authToken");
                    str15 = null;
                } else {
                    str15 = str23;
                }
                String str24 = this.hmac;
                if (str24 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("hmac");
                    str16 = null;
                } else {
                    str16 = str24;
                }
                p pVarA = companion2.a(str13, str14, str15, str16, this.useLoader, true, this.displayStyle, this.hmacVersion);
                G2(this, pVarA, false, 2, null);
                this.oneClickFrag = pVarA;
            }
        } else if (this.displayFormOnly) {
            com.disney.wdpro.paymentsui.fragments.b bVar = new com.disney.wdpro.paymentsui.fragments.b(objArr2 == true ? 1 : 0, z, c2 == true ? 1 : 0, objArr == true ? 1 : 0);
            bVar.l4(null, requireActivity());
            G2(this, bVar, false, 2, null);
            this.creditFrag = bVar;
            v30.c cVar7 = this.viewModel;
            if (cVar7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                cVar = null;
            } else {
                cVar = cVar7;
            }
            String str25 = this.sessionToken;
            if (str25 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sessionToken");
                str5 = null;
            } else {
                str5 = str25;
            }
            String str26 = this.clientId;
            if (str26 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clientId");
                str6 = null;
            } else {
                str6 = str26;
            }
            String str27 = this.authToken;
            if (str27 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("authToken");
                str7 = null;
            } else {
                str7 = str27;
            }
            String str28 = this.hmac;
            if (str28 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("hmac");
                str8 = null;
            } else {
                str8 = str28;
            }
            cVar.c1(str5, str6, str7, str8, this.hmacVersion);
        } else {
            k.Companion companion3 = k.INSTANCE;
            String str29 = this.sessionToken;
            if (str29 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sessionToken");
                str = null;
            } else {
                str = str29;
            }
            String str30 = this.clientId;
            if (str30 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clientId");
                str2 = null;
            } else {
                str2 = str30;
            }
            String str31 = this.authToken;
            if (str31 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("authToken");
                str3 = null;
            } else {
                str3 = str31;
            }
            String str32 = this.hmac;
            if (str32 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("hmac");
                str4 = null;
            } else {
                str4 = str32;
            }
            k kVarA = companion3.a(str, str2, str3, str4, this.useLoader, this.displayAsNested, this.displayStyle, this.hmacVersion, this.analyticsService);
            G2(this, kVarA, false, 2, null);
            this.payFrag = kVarA;
        }
        v30.c cVar8 = this.viewModel;
        if (cVar8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            cVar3 = cVar8;
        }
        r0<com.disney.wdpro.payments.models.n> r0VarA0 = cVar3.A0();
        if (r0VarA0 != null) {
            r0VarA0.observe(getViewLifecycleOwner(), new o(new Function1() { // from class: p30.g8
                public final Object invoke(Object obj) {
                    return PaymentFragment.N2(this.a, (com.disney.wdpro.payments.models.n) obj);
                }
            }));
        }
        return this.rootView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit K2(PaymentFragment paymentFragment, Double d2) {
        b bVar = paymentFragment.onPaymentReadyListener;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentReadyListener");
            bVar = null;
        }
        Intrinsics.checkNotNull(d2);
        bVar.j1(d2.doubleValue());
        paymentFragment.O2(d2.doubleValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit L2(PaymentFragment paymentFragment, Throwable th) {
        Intrinsics.checkNotNullParameter(th, "it");
        t30.e.INSTANCE.l0(true);
        paymentFragment.D2();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit M2(PaymentFragment paymentFragment, boolean z) {
        if (z) {
            paymentFragment.D2();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit N2(PaymentFragment paymentFragment, com.disney.wdpro.payments.models.n nVar) {
        t30.e eVar = t30.e.INSTANCE;
        eVar.k0(System.currentTimeMillis());
        v30.c cVar = paymentFragment.viewModel;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            cVar = null;
        }
        if (cVar.getSessionLoaded() && eVar.x().z()) {
            kotlinx.coroutines.i.d(f0.a(paymentFragment), (CoroutineContext) null, (kotlinx.coroutines.r0) null, paymentFragment.new f(null), 3, (Object) null);
        }
        return Unit.INSTANCE;
    }

    private final void O2(double sessionLength) {
        double d2 = sessionLength * ((double) 60000);
        v30.c cVar = this.viewModel;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            cVar = null;
        }
        new Timer().schedule(new g(), (long) (d2 - cVar.getAlertTimeInMs()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void V1() {
        b bVar = this.onPaymentReadyListener;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentReadyListener");
            bVar = null;
        }
        bVar.V1();
    }

    /* JADX INFO: renamed from: x2, reason: from getter */
    private final np.m get_binding() {
        return this._binding;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object z2(Continuation<? super Unit> continuation) {
        d dVar;
        t30.e eVar;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i = dVar.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                dVar.label = i - Integer.MIN_VALUE;
            } else {
                dVar = new d(continuation);
            }
        } else {
            dVar = new d(continuation);
        }
        Object obj = dVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = dVar.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            t30.e eVar2 = t30.e.INSTANCE;
            t30.r.Companion companion = t30.r.INSTANCE;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            v30.c cVar = this.viewModel;
            if (cVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                cVar = null;
            }
            dVar.L$0 = eVar2;
            dVar.label = 1;
            Object objG = companion.g(contextRequireContext, cVar, dVar);
            if (objG == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = objG;
            eVar = eVar2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            eVar = (t30.e) dVar.L$0;
            ResultKt.throwOnFailure(obj);
        }
        eVar.h0((t30.r) obj);
        return Unit.INSTANCE;
    }

    @Override // com.disney.wdpro.paymentsui.fragments.k.b
    public void B(boolean isAvailable, g30.a cardTypeToPreSelect) {
        b bVar = this.onPaymentReadyListener;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentReadyListener");
            bVar = null;
        }
        bVar.B(isAvailable, cardTypeToPreSelect);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.s.a
    public void D(boolean showWarning) {
    }

    @Override // com.disney.wdpro.paymentsui.fragments.m.b, com.disney.wdpro.paymentsui.fragments.u.b
    public void E() {
        I2(this, new n(), false, 2, null);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.k.b, com.disney.wdpro.paymentsui.fragments.t.b
    public void F() {
        v30.c cVar = this.viewModel;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            cVar = null;
        }
        cVar.X();
        if (this.displayStyle == n30.a.SHOP_DISNEY) {
            E2();
            return;
        }
        k kVar = this.payFrag;
        if (kVar != null) {
            F2(kVar, false);
        }
    }

    @Override // com.disney.wdpro.paymentsui.fragments.d.b, com.disney.wdpro.paymentsui.fragments.r.b
    public void G(DisplayCard displayCard) {
        m mVar = this.payCompactFrag;
        if (mVar != null) {
            I2(this, mVar, false, 2, null);
            if (displayCard != null) {
                mVar.i3(displayCard);
            }
        }
    }

    @Override // com.disney.wdpro.paymentsui.fragments.q.b
    public void H0(com.disney.wdpro.payments.models.n session, DisplayCard displayCard) {
        Intrinsics.checkNotNullParameter(session, "session");
        A2(displayCard);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.u.b
    public void H1(DisplayCard displayCard) {
        Intrinsics.checkNotNullParameter(displayCard, "displayCard");
        Boolean bool = Boolean.FALSE;
        String strS = t30.d.s();
        if (strS == null) {
            strS = "";
        }
        G2(this, new com.disney.wdpro.paymentsui.fragments.g(bool, strS, displayCard, i.a.ADD_SAVED_CARD_TO_ORDER), false, 2, null);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.u.b
    public void I(DisplayCard pendingNewRewardsCard, String title) {
        Intrinsics.checkNotNullParameter(pendingNewRewardsCard, "pendingNewRewardsCard");
        Intrinsics.checkNotNullParameter(title, "title");
        com.disney.wdpro.paymentsui.fragments.d dVarB = com.disney.wdpro.paymentsui.fragments.d.Companion.b(com.disney.wdpro.paymentsui.fragments.d.INSTANCE, null, pendingNewRewardsCard, title, 1, null);
        this.creditCompactFrag = dVarB;
        if (dVarB != null) {
            G2(this, dVarB, false, 2, null);
        }
    }

    @Override // com.disney.wdpro.paymentsui.fragments.s.a
    public void J0(boolean shouldDisplay) {
    }

    @Override // com.disney.wdpro.paymentsui.fragments.q.b
    public void L(Boolean isSecRequired, DisplayCard displayCard) {
        String str = t30.e.INSTANCE.m("m").get("GIFT_CARD");
        if (str == null) {
            str = "";
        }
        G2(this, new com.disney.wdpro.paymentsui.fragments.e(isSecRequired, str, null, i.a.ADD_NEW_CARD_TO_ORDER, 4, null), false, 2, null);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.k.b
    public void M(com.disney.wdpro.payments.models.n session, DisplayCard displayCard) throws IOException {
        Intrinsics.checkNotNullParameter(session, "session");
        com.disney.wdpro.paymentsui.fragments.b bVar = new com.disney.wdpro.paymentsui.fragments.b(session, false, 2, null);
        bVar.l4(displayCard, getActivity());
        G2(this, bVar, false, 2, null);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.n.a
    public void N(com.disney.wdpro.payments.models.n session, DisplayCard displayCard) {
        Intrinsics.checkNotNullParameter(session, "session");
        A2(displayCard);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.d.b
    public void O1() {
        G2(this, j.INSTANCE.a(), false, 2, null);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.j.a
    public void P(com.disney.wdpro.payments.models.a address) {
        B2(address);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.d.b
    public void P0(int height) {
        FrameLayout frameLayout;
        np.m mVar = get_binding();
        if (mVar == null || (frameLayout = mVar.paymentCheckoutFragment) == null) {
            return;
        }
        frameLayout.scrollTo(0, height);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.n.a
    public void Q() {
        I2(this, q.INSTANCE.a(false), false, 2, null);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.u.b
    public void Q1(DisplayCard displayCard) {
        Intrinsics.checkNotNullParameter(displayCard, "displayCard");
        Boolean bool = Boolean.FALSE;
        String strS = t30.d.s();
        if (strS == null) {
            strS = "";
        }
        G2(this, new com.disney.wdpro.paymentsui.fragments.g(bool, strS, displayCard, i.a.EDIT_FROM_WALLET), false, 2, null);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.d.b
    public void R(DisplayCard displayCard) {
        m mVar = this.payCompactFrag;
        if (mVar != null) {
            I2(this, mVar, false, 2, null);
            if (displayCard != null) {
                mVar.Y2(displayCard);
            }
        }
    }

    @Override // com.disney.wdpro.paymentsui.fragments.n.a
    public void R1() {
        kotlinx.coroutines.i.d(f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new e(null), 3, (Object) null);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.n.a
    public void S0() {
        F2(r.INSTANCE.a(true, false, true), true);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.s.a
    public void T0(DisplayCard displayCard) {
        k kVar;
        E2();
        if (displayCard == null || (kVar = this.payFrag) == null) {
            return;
        }
        k.r4(kVar, displayCard, false, 2, null);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.b.a
    public void U(DisplayCard displayCard) {
        k kVar;
        getChildFragmentManager().h1();
        if (displayCard == null || (kVar = this.payFrag) == null) {
            return;
        }
        k.r4(kVar, displayCard, false, 2, null);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.n.a
    public void W() {
        G2(this, q.INSTANCE.a(false), false, 2, null);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.u.b
    public void X1(DisplayCard displayCard) {
        Intrinsics.checkNotNullParameter(displayCard, "displayCard");
        Boolean bool = Boolean.FALSE;
        String strQ = t30.d.q();
        if (strQ == null) {
            strQ = "";
        }
        G2(this, new com.disney.wdpro.paymentsui.fragments.e(bool, strQ, displayCard, i.a.EDIT_FROM_WALLET), false, 2, null);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.k.b, com.disney.wdpro.paymentsui.fragments.m.b, com.disney.wdpro.paymentsui.fragments.b.a
    public void a(n30.c event, Map<String, String> contextMap) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(contextMap, "contextMap");
        b bVar = this.onPaymentReadyListener;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentReadyListener");
            bVar = null;
        }
        bVar.a(event, contextMap);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.q.b
    public void a0(Boolean isSecRequired, DisplayCard displayCard) {
        String str = t30.e.INSTANCE.m("m").get("REWARDS_CARD");
        if (str == null) {
            str = "";
        }
        G2(this, new com.disney.wdpro.paymentsui.fragments.g(isSecRequired, str, null, null, 12, null), false, 2, null);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.u.b
    public void a2(DisplayCard displayCard) {
        Intrinsics.checkNotNullParameter(displayCard, "displayCard");
        A2(displayCard);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.k.b, com.disney.wdpro.paymentsui.fragments.m.b, com.disney.wdpro.paymentsui.fragments.d.b, com.disney.wdpro.paymentsui.fragments.a.b, com.disney.wdpro.paymentsui.fragments.q.b, com.disney.wdpro.paymentsui.fragments.n.a, com.disney.wdpro.paymentsui.fragments.j.a, com.disney.wdpro.paymentsui.fragments.e.a, com.disney.wdpro.paymentsui.fragments.u.b
    public void b(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        b bVar = this.onPaymentReadyListener;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentReadyListener");
            bVar = null;
        }
        bVar.b(title);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.m.b, com.disney.wdpro.paymentsui.fragments.q.b, com.disney.wdpro.paymentsui.fragments.n.a, com.disney.wdpro.paymentsui.fragments.u.b
    public void c(boolean compact) {
        this.isCurrentlyCompact = compact;
        b bVar = this.onPaymentReadyListener;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentReadyListener");
            bVar = null;
        }
        bVar.c(compact);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.k.b, com.disney.wdpro.paymentsui.fragments.m.b, com.disney.wdpro.paymentsui.fragments.b.a
    public void d(boolean processed, com.disney.wdpro.payments.models.m cards, Throwable error, boolean canRetry) {
        b bVar = this.onPaymentReadyListener;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentReadyListener");
            bVar = null;
        }
        bVar.d(processed, cards, error, canRetry);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.k.b, com.disney.wdpro.paymentsui.fragments.m.b, com.disney.wdpro.paymentsui.fragments.b.a
    public void e(boolean ready, List<BasicCardDetails> cards) {
        b bVar = this.onPaymentReadyListener;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentReadyListener");
            bVar = null;
        }
        bVar.e(ready, cards);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.n.a
    public void e1(Boolean isSecRequired, DisplayCard displayCard) {
        Intrinsics.checkNotNullParameter(displayCard, "displayCard");
        String str = t30.e.INSTANCE.m("m").get("REWARDS_CARD");
        if (str == null) {
            str = "";
        }
        G2(this, new com.disney.wdpro.paymentsui.fragments.g(isSecRequired, str, displayCard, i.a.EDIT_FROM_PAYMENT_DETAILS), false, 2, null);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.n.a
    public void e2(Boolean isSecRequired, DisplayCard displayCard) {
        Intrinsics.checkNotNullParameter(displayCard, "displayCard");
        String str = t30.e.INSTANCE.m("m").get("GIFT_CARD");
        if (str == null) {
            str = "";
        }
        G2(this, new com.disney.wdpro.paymentsui.fragments.e(isSecRequired, str, displayCard, i.a.EDIT_FROM_PAYMENT_DETAILS), false, 2, null);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.k.b, com.disney.wdpro.paymentsui.fragments.m.b, com.disney.wdpro.paymentsui.fragments.b.a
    public void f(boolean loaded, Throwable error) {
        b bVar = this.onPaymentReadyListener;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentReadyListener");
            bVar = null;
        }
        bVar.f(loaded, error);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.k.b, com.disney.wdpro.paymentsui.fragments.m.b, com.disney.wdpro.paymentsui.fragments.p.b
    public void g(boolean ready) {
        b bVar = this.onPaymentReadyListener;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentReadyListener");
            bVar = null;
        }
        bVar.g(ready);
    }

    public String getAnalyticsPageName() {
        return "ignore";
    }

    @Override // com.disney.wdpro.paymentsui.fragments.k.b, com.disney.wdpro.paymentsui.fragments.e.a, com.disney.wdpro.paymentsui.fragments.g.a
    public void h(DisplayCard card) {
        Intrinsics.checkNotNullParameter(card, "card");
        b bVar = this.onPaymentReadyListener;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentReadyListener");
            bVar = null;
        }
        bVar.h(card);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.m.b
    public void h0() {
        I2(this, q.INSTANCE.a(false), false, 2, null);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.g.a
    public void h1() {
        m mVar = this.payCompactFrag;
        if (mVar != null) {
            mVar.h3(n30.b.UnReview);
            I2(this, mVar, false, 2, null);
        }
    }

    @Override // com.disney.wdpro.paymentsui.fragments.d.b
    public void h2(com.disney.wdpro.payments.models.a address) {
        B2(address);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.d.b, com.disney.wdpro.paymentsui.fragments.e.a, com.disney.wdpro.paymentsui.fragments.g.a
    public void i(boolean loading) {
        b bVar = this.onPaymentReadyListener;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentReadyListener");
            bVar = null;
        }
        bVar.i(loading);
    }

    @Override // t30.v
    public void j0(String title, String subtitle, Throwable error) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        b bVar = this.onPaymentReadyListener;
        b bVar2 = null;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentReadyListener");
            bVar = null;
        }
        bVar.i(false);
        b bVar3 = this.onPaymentReadyListener;
        if (bVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentReadyListener");
        } else {
            bVar2 = bVar3;
        }
        bVar2.j0(title, subtitle, error);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.g.a
    public void l0(DisplayCard pendingNewRewardsCard, String title, String walletHeader) {
        Intrinsics.checkNotNullParameter(pendingNewRewardsCard, "pendingNewRewardsCard");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(walletHeader, "walletHeader");
        G2(this, u.INSTANCE.a(pendingNewRewardsCard, title, walletHeader), false, 2, null);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.u.b
    public void l1() {
        G2(this, q.INSTANCE.a(true), false, 2, null);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.b.a
    public void m1(DisplayCard removed) {
        Intrinsics.checkNotNullParameter(removed, "removed");
        v30.c cVar = this.viewModel;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            cVar = null;
        }
        String strO = removed.getDetails().o();
        Intrinsics.checkNotNullExpressionValue(strO, "getCardToken(...)");
        cVar.m1(strO);
        navigateBack();
    }

    @Override // com.disney.wdpro.paymentsui.fragments.m.b, com.disney.wdpro.paymentsui.fragments.n.a, com.disney.wdpro.paymentsui.fragments.r.b
    public void n() {
        I2(this, u.Companion.b(u.INSTANCE, null, null, null, 7, null), false, 2, null);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.d.b, com.disney.wdpro.paymentsui.fragments.j.a, com.disney.wdpro.paymentsui.fragments.e.a, com.disney.wdpro.paymentsui.fragments.g.a, com.disney.wdpro.paymentsui.fragments.r.b
    public void navigateBack() {
        E2();
    }

    @Override // com.disney.wdpro.paymentsui.fragments.k.b, com.disney.wdpro.paymentsui.fragments.n.a
    public void o(n30.c event) {
        Intrinsics.checkNotNullParameter(event, "event");
        b bVar = this.onPaymentReadyListener;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentReadyListener");
            bVar = null;
        }
        bVar.o(event);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        if (context instanceof b) {
            this.onPaymentReadyListener = (b) context;
            return;
        }
        throw new RuntimeException(context + " must implement onPaymentReadyListener");
    }

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        androidx.fragment.app.r rVarRequireActivity = requireActivity();
        y2();
        this.viewModel = (v30.c) v1.d(rVarRequireActivity, (u1.c) null).a(v30.c.class);
        C2();
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        super/*androidx.fragment.app.Fragment*/.onCreateView(inflater, container, savedInstanceState);
        return J2(inflater, container);
    }

    public void onDestroy() {
        super/*androidx.fragment.app.Fragment*/.onDestroy();
        if (this.retainData) {
            return;
        }
        y2();
        throw null;
    }

    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
    }

    @Override // com.disney.wdpro.paymentsui.fragments.e.a
    public void p(DisplayCard card) {
        m mVar = this.payCompactFrag;
        if (mVar != null) {
            I2(this, mVar, false, 2, null);
            if (card != null) {
                mVar.i3(card);
            }
        }
    }

    @Override // com.disney.wdpro.paymentsui.fragments.d.b, com.disney.wdpro.paymentsui.fragments.q.b, com.disney.wdpro.paymentsui.fragments.u.b
    public void q() {
        n30.a aVar = this.displayStyle;
        if (aVar == n30.a.SHOP_DISNEY) {
            G2(this, t.INSTANCE.a(aVar, this.analyticsService), false, 2, null);
        } else {
            I2(this, t.INSTANCE.a(aVar, this.analyticsService), false, 2, null);
        }
    }

    @Override // com.disney.wdpro.paymentsui.fragments.u.b
    public void r1() {
        F2(r.INSTANCE.a(true, false, false), true);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.a.b
    public void s0() {
        E2();
    }

    @Override // com.disney.wdpro.paymentsui.fragments.k.b, com.disney.wdpro.paymentsui.fragments.t.b
    public void t() {
        k kVar = this.payFrag;
        if (kVar != null) {
            F2(kVar, false);
        }
        v30.c cVar = this.viewModel;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            cVar = null;
        }
        cVar.g1();
    }

    @Override // com.disney.wdpro.paymentsui.fragments.k.b
    public void t0(Map<String, String> images) {
        Intrinsics.checkNotNullParameter(images, "images");
        String str = images.get("GIFT_CARD");
        if (str == null) {
            str = "";
        }
        String str2 = images.get("REWARDS_CARD");
        G2(this, new s(str, str2 != null ? str2 : "", true, this.analyticsService), false, 2, null);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.m.b, com.disney.wdpro.paymentsui.fragments.n.a
    public void u() {
        G2(this, u.Companion.b(u.INSTANCE, null, null, null, 7, null), false, 2, null);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.p.b
    public void v(DisplayCard card) {
        Intrinsics.checkNotNullParameter(card, "card");
        b bVar = this.onPaymentReadyListener;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentReadyListener");
            bVar = null;
        }
        bVar.v(card);
    }

    public final void w2() {
        this.retainData = false;
        y2();
        throw null;
    }

    @Override // com.disney.wdpro.paymentsui.fragments.u.b
    public void x0() {
        m mVar = this.payCompactFrag;
        if (mVar != null) {
            mVar.h3(n30.b.UnReview);
            I2(this, mVar, false, 2, null);
        }
    }

    @Override // com.disney.wdpro.paymentsui.fragments.d.b
    public void y() {
        b bVar = this.onPaymentReadyListener;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentReadyListener");
            bVar = null;
        }
        bVar.y();
    }

    public final v30.d y2() {
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }
}
