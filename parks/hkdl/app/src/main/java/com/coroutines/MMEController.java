package com.coroutines;

import android.app.Application;
import android.content.Context;
import android.content.pm.PackageManager;
import androidx.fragment.app.r;
import com.coroutines.uba.Uba;
import com.coroutines.uba.UbaUrlNotSetException;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import rrdmyaixwdidvtq.i0;
import rrdmyaixwdidvtq.k0;
import rrdmyaixwdidvtq.n0;
import rrdmyaixwdidvtq.q0;
import rrdmyaixwdidvtq.αίαίίίί;
import rrdmyaixwdidvtq.ψψψψψψξ;
import s.f;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u0082\u00012\u00020\u0001:\u0002\u0082\u0001B\u0013\b\u0000\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J}\u0010\u0015\u001a\u00020\u00142\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00072\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\t2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016Jg\u0010\u0018\u001a\u00020\u00142\u0014\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u00072\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\t2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J9\u0010\u001d\u001a\u00020\u00142\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u00072\u0012\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u00060\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u007f\u0010(\u001a\u00020\u00142\b\u0010 \u001a\u0004\u0018\u00010\u001f2\u0006\u0010!\u001a\u00020\u00072\b\u0010\"\u001a\u0004\u0018\u00010\u00072\b\u0010#\u001a\u0004\u0018\u00010\u00072\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t2\b\u0010$\u001a\u0004\u0018\u00010\u00072\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020\u00072\u0018\u0010\u0013\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\t0\u001bH\u0002¢\u0006\u0004\b(\u0010)J\u0011\u0010-\u001a\u0004\u0018\u00010*H\u0000¢\u0006\u0004\b+\u0010,J?\u0010.\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u00072\u0006\u0010&\u001a\u00020%2\b\u0010#\u001a\u0004\u0018\u00010\u00072\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b.\u0010/J_\u0010.\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u00072\u0006\u0010&\u001a\u00020%2\b\u0010#\u001a\u0004\u0018\u00010\u00072\b\u0010\"\u001a\u0004\u0018\u00010\u00072\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b.\u00100JU\u0010.\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u00072\u0006\u0010&\u001a\u00020%2\b\u0010#\u001a\u0004\u0018\u00010\u00072\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b.\u00101J\u001f\u00102\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b2\u00103J'\u00102\u001a\u00020\u00142\b\u00105\u001a\u0004\u0018\u0001042\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b2\u00106J\u001f\u00107\u001a\u00020\u00142\b\u0010\f\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b7\u00103J)\u00107\u001a\u00020\u00142\b\u0010\u000b\u001a\u0004\u0018\u00010\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b7\u00108J/\u00107\u001a\u00020\u00142\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b7\u00109J9\u00107\u001a\u00020\u00142\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b7\u0010:JO\u00107\u001a\u00020\u00142\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b7\u0010;Je\u00107\u001a\u00020\u00142\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u00072\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\t2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b7\u0010<Jy\u00107\u001a\u00020\u00142\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u00072\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\t2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b7\u0010\u0016J5\u0010=\u001a\u00020\u00142\u0014\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b=\u0010>J?\u0010=\u001a\u00020\u00142\u0014\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b=\u0010?J]\u0010=\u001a\u00020\u00142\u0016\b\u0002\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00072\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\t2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b=\u0010@Ji\u0010=\u001a\u00020\u00142\u0016\b\u0002\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00072\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\t2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b=\u0010\u0019J\u0015\u0010B\u001a\u00020\u00072\u0006\u0010A\u001a\u00020\u0007¢\u0006\u0004\bB\u0010CJ+\u0010E\u001a\u00020\u00142\f\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\bE\u00109J5\u0010E\u001a\u00020\u00142\f\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\u0010F\u001a\u0004\u0018\u00010\u00072\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\bE\u0010:J\u0015\u0010H\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020G¢\u0006\u0004\bH\u0010IJ\u001d\u0010H\u001a\u00020\u00142\u0006\u0010J\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020G¢\u0006\u0004\bH\u0010KJ\u0015\u0010M\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020L¢\u0006\u0004\bM\u0010NJ\u001d\u0010M\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020L¢\u0006\u0004\bM\u0010OJ\u0015\u0010Q\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020P¢\u0006\u0004\bQ\u0010RJ5\u0010X\u001a\u00020\u00072\u0006\u0010S\u001a\u00020\u00072\u0006\u0010T\u001a\u00020%2\u0016\u0010W\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010V0U\"\u0004\u0018\u00010V¢\u0006\u0004\bX\u0010YJ-\u0010Z\u001a\u00020%2\u0006\u0010S\u001a\u00020\u00072\u0016\u0010W\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010V0U\"\u0004\u0018\u00010V¢\u0006\u0004\bZ\u0010[J5\u0010\\\u001a\u00020\u00072\u0006\u0010S\u001a\u00020\u00072\u0006\u0010T\u001a\u00020%2\u0016\u0010W\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010V0U\"\u0004\u0018\u00010V¢\u0006\u0004\b\\\u0010YJ-\u0010]\u001a\u00020\u00072\u0006\u0010S\u001a\u00020\u00072\u0016\u0010W\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010V0U\"\u0004\u0018\u00010V¢\u0006\u0004\b]\u0010^J-\u0010d\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010`\u001a\u00020_2\u0006\u0010b\u001a\u00020a2\u0006\u0010\u0013\u001a\u00020c¢\u0006\u0004\bd\u0010eJe\u0010.\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u00072\u0006\u0010&\u001a\u00020%2\b\u0010#\u001a\u0004\u0018\u00010\u00072\b\u0010\"\u001a\u0004\u0018\u00010\u00072\u0006\u0010\f\u001a\u00020\u00072\b\u0010$\u001a\u0004\u0018\u00010\u00072\u0018\u0010\u0013\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\t0\u001b¢\u0006\u0004\b.\u0010fJ{\u0010.\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u00072\u0006\u0010&\u001a\u00020%2\b\u0010#\u001a\u0004\u0018\u00010\u00072\b\u0010\"\u001a\u0004\u0018\u00010\u00072\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u00072\b\u0010$\u001a\u0004\u0018\u00010\u00072\u0018\u0010\u0013\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\t0\u001b¢\u0006\u0004\b.\u0010gJ;\u0010h\u001a\u00020\u00142\b\u0010$\u001a\u0004\u0018\u00010\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u00072\u0018\u0010\u0013\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\t0\u001b¢\u0006\u0004\bh\u0010\u001eJ)\u0010i\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\u00072\u0012\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u00060\u001b¢\u0006\u0004\bi\u0010jJ1\u0010i\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\u0012\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u00060\u001b¢\u0006\u0004\bi\u0010\u001eJ?\u0010m\u001a\u00020\u00142\u0006\u0010k\u001a\u00020\u00072\u0006\u0010l\u001a\u00020\u001c2\u0006\u0010\f\u001a\u00020\u00072\u0018\u0010\u0013\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\t0\u001b¢\u0006\u0004\bm\u0010nJS\u0010m\u001a\u00020\u00142\u0006\u0010k\u001a\u00020\u00072\u0006\u0010l\u001a\u00020\u001c2\u0006\u0010\f\u001a\u00020\u00072\b\u0010o\u001a\u0004\u0018\u00010\u00072\b\u0010p\u001a\u0004\u0018\u00010\u00072\u0018\u0010\u0013\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\t0\u001b¢\u0006\u0004\bm\u0010qJi\u0010m\u001a\u00020\u00142\u0006\u0010k\u001a\u00020\u00072\u0006\u0010l\u001a\u00020\u001c2\u0006\u0010\f\u001a\u00020\u00072\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t2\b\u0010o\u001a\u0004\u0018\u00010\u00072\b\u0010p\u001a\u0004\u0018\u00010\u00072\u0018\u0010\u0013\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\t0\u001b¢\u0006\u0004\bm\u0010rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010sR\u001b\u00105\u001a\u0002048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bt\u0010u\u001a\u0004\bv\u0010wR\u001b\u0010|\u001a\u00020x8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\by\u0010u\u001a\u0004\bz\u0010{R\u001d\u0010\u0081\u0001\u001a\u00020}8BX\u0082\u0084\u0002¢\u0006\r\n\u0004\b~\u0010u\u001a\u0005\b\u007f\u0010\u0080\u0001¨\u0006\u0083\u0001"}, d2 = {"Lcom/inmobile/MMEController;", MMEConstants.EMPTY, "Lkotlinx/coroutines/p0;", "scope", "<init>", "(Lkotlinx/coroutines/p0;)V", MMEConstants.EMPTY, MMEConstants.EMPTY, "logSelectionList", MMEConstants.EMPTY, "customMap", "transactionId", "serverURL", "Lcom/inmobile/MMEConstants$DISCLOSURES;", MMEConstants.EMPTY, "disclosureMap", "Lcom/inmobile/MMEConstants$MLEventType;", "eventType", "Lcom/inmobile/InMobileStringObjectMapCallback;", "callback", MMEConstants.EMPTY, "doSendLogs", "(Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lcom/inmobile/MMEConstants$MLEventType;Lcom/inmobile/InMobileStringObjectMapCallback;)V", "customLogMap", "doSendCustomLog", "(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lcom/inmobile/MMEConstants$MLEventType;Lcom/inmobile/InMobileStringObjectMapCallback;)V", "uID", "Lcom/inmobile/InMobileCallback;", "Lcom/inmobile/InAuthenticateMessage;", "doGetPendingMessagesFromServer", "(Ljava/lang/String;Ljava/lang/String;Lcom/inmobile/InMobileCallback;)V", "Landroid/app/Application;", "application", "accountGUID", "advertisingID", "applicationID", "deviceToken", MMEConstants.EMPTY, "serverKeysMessage", "serverUrl", "doInitiate", "(Landroid/app/Application;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;[BLjava/lang/String;Lcom/inmobile/InMobileCallback;)V", "Lcom/inmobile/uba/Uba;", "getUbaInstanceInternal$sse_stNormalRelease", "()Lcom/inmobile/uba/Uba;", "getUbaInstanceInternal", "initiate", "(Landroid/app/Application;Ljava/lang/String;[BLjava/lang/String;Ljava/lang/String;Lcom/inmobile/InMobileStringObjectMapCallback;)V", "(Landroid/app/Application;Ljava/lang/String;[BLjava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Lcom/inmobile/InMobileStringObjectMapCallback;)V", "(Landroid/app/Application;Ljava/lang/String;[BLjava/lang/String;Ljava/util/Map;Ljava/lang/String;Lcom/inmobile/InMobileStringObjectMapCallback;)V", "unregister", "(Ljava/lang/String;Lcom/inmobile/InMobileStringObjectMapCallback;)V", "Landroid/content/Context;", "context", "(Landroid/content/Context;Ljava/lang/String;Lcom/inmobile/InMobileStringObjectMapCallback;)V", "sendLogs", "(Ljava/lang/String;Ljava/lang/String;Lcom/inmobile/InMobileStringObjectMapCallback;)V", "(Ljava/util/List;Ljava/lang/String;Lcom/inmobile/InMobileStringObjectMapCallback;)V", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lcom/inmobile/InMobileStringObjectMapCallback;)V", "(Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lcom/inmobile/InMobileStringObjectMapCallback;)V", "(Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lcom/inmobile/InMobileStringObjectMapCallback;)V", "sendCustomLog", "(Ljava/util/Map;Ljava/lang/String;Lcom/inmobile/InMobileStringObjectMapCallback;)V", "(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lcom/inmobile/InMobileStringObjectMapCallback;)V", "(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lcom/inmobile/InMobileStringObjectMapCallback;)V", "signatureFile", "requestListVersion", "(Ljava/lang/String;)Ljava/lang/String;", "requestSelectionList", "requestListUpdate", "deltaVersion", "Lcom/inmobile/InMobileRootLogCallback;", "getRootDetectionState", "(Lcom/inmobile/InMobileRootLogCallback;)V", "findHiddenBinaries", "(ZLcom/inmobile/InMobileRootLogCallback;)V", "Lcom/inmobile/InMobileLocalModelLogCallback;", "getLocalModelState", "(Lcom/inmobile/InMobileLocalModelLogCallback;)V", "(Lcom/inmobile/MMEConstants$MLEventType;Lcom/inmobile/InMobileLocalModelLogCallback;)V", "Lcom/inmobile/InMobileMalwareLogCallback;", "getMalwareDetectionState", "(Lcom/inmobile/InMobileMalwareLogCallback;)V", "filename", "data", MMEConstants.EMPTY, "Lcom/inmobile/WhiteboxPolicy;", "policies", "whiteBoxCreateItem", "(Ljava/lang/String;[B[Lcom/inmobile/WhiteboxPolicy;)Ljava/lang/String;", "whiteBoxReadItem", "(Ljava/lang/String;[Lcom/inmobile/WhiteboxPolicy;)[B", "whiteBoxUpdateItem", "whiteBoxDestroyItem", "(Ljava/lang/String;[Lcom/inmobile/WhiteboxPolicy;)Ljava/lang/String;", "Landroidx/fragment/app/r;", "activity", "Ls/f$d;", "promptInfo", "Ls/f$a;", "authenticate", "(Landroid/app/Application;Landroidx/fragment/app/r;Ls/f$d;Ls/f$a;)V", "(Landroid/app/Application;Ljava/lang/String;[BLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/inmobile/InMobileCallback;)V", "(Landroid/app/Application;Ljava/lang/String;[BLjava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lcom/inmobile/InMobileCallback;)V", "updateDeviceToken", "getPendingMessagesFromServer", "(Ljava/lang/String;Lcom/inmobile/InMobileCallback;)V", "response", "inAuthenticateMessage", "sendCustomerResponse", "(Ljava/lang/String;Lcom/inmobile/InAuthenticateMessage;Ljava/lang/String;Lcom/inmobile/InMobileCallback;)V", "eventId", "priority", "(Ljava/lang/String;Lcom/inmobile/InAuthenticateMessage;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/inmobile/InMobileCallback;)V", "(Ljava/lang/String;Lcom/inmobile/InAuthenticateMessage;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lcom/inmobile/InMobileCallback;)V", "Lkotlinx/coroutines/p0;", "context$delegate", "Lkotlin/Lazy;", "getContext", "()Landroid/content/Context;", "Lcom/inmobile/sse/core/api/ApiCore;", "apiCore$delegate", "getApiCore", "()Lcom/inmobile/sse/core/api/ApiCore;", "apiCore", "Lcom/inmobile/sse/MMECommon;", "delegate$delegate", "getDelegate", "()Lcom/inmobile/sse/MMECommon;", "delegate", "Companion", "sse_stNormalRelease"}, k = 1, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
public final class MMEController {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<MMEController> instance$delegate = LazyKt.lazy(new Function0<MMEController>() { // from class: com.inmobile.MMEController$Companion$instance$2
        static {
            int iM224041A041A041A = m224041A041A041A();
            int iM225041A = (iM224041A041A041A * (m225041A() + iM224041A041A041A)) % m223041A041A();
        }

        /* JADX INFO: renamed from: К041A041A041A041AКК, reason: contains not printable characters */
        public static int m222041A041A041A041A() {
            return 0;
        }

        /* JADX INFO: renamed from: К041AККК041AК, reason: contains not printable characters */
        public static int m223041A041A() {
            return 2;
        }

        /* JADX INFO: renamed from: КК041A041A041AКК, reason: contains not printable characters */
        public static int m224041A041A041A() {
            return 2;
        }

        /* JADX INFO: renamed from: ККККК041AК, reason: contains not printable characters */
        public static int m225041A() {
            return 1;
        }

        public final MMEController invoke() {
            p0 p0Var = null;
            MMEController mMEController = new MMEController(p0Var, 1, p0Var);
            if (((m224041A041A041A() + m225041A()) * m224041A041A041A()) % m223041A041A() != m222041A041A041A041A()) {
                int iM224041A041A041A = m224041A041A041A();
                int iM225041A = (iM224041A041A041A * (m225041A() + iM224041A041A041A)) % m223041A041A();
            }
            return mMEController;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public /* bridge */ /* synthetic */ Object m226invoke() {
            MMEController mMEControllerInvoke = invoke();
            int iM224041A041A041A = (m224041A041A041A() + m225041A()) * m224041A041A041A();
            int iM224041A041A041A2 = m224041A041A041A();
            int iM225041A = (iM224041A041A041A2 * (m225041A() + iM224041A041A041A2)) % m223041A041A();
            int iM223041A041A = iM224041A041A041A % m223041A041A();
            m222041A041A041A041A();
            return mMEControllerInvoke;
        }
    });
    private static final Object lockUba;

    /* JADX INFO: renamed from: К041A041AКККК, reason: contains not printable characters */
    public static int f153041A041A = 0;

    /* JADX INFO: renamed from: К041AККККК, reason: contains not printable characters */
    public static int f154041A = 2;

    /* JADX INFO: renamed from: ѶѶ04760476047604760476, reason: contains not printable characters */
    public static int f15504760476047604760476 = 1;

    /* JADX INFO: renamed from: ѶѶѶ0476047604760476, reason: contains not printable characters */
    public static int f1560476047604760476 = 1;

    /* JADX INFO: renamed from: apiCore$delegate, reason: from kotlin metadata */
    private final Lazy apiCore;

    /* JADX INFO: renamed from: context$delegate, reason: from kotlin metadata */
    private final Lazy context;

    /* JADX INFO: renamed from: delegate$delegate, reason: from kotlin metadata */
    private final Lazy delegate;
    private final kotlinx.coroutines.p0 scope;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\n\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0007R!\u0010\u0003\u001a\u00020\u00048FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\b\u0010\t\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0013"}, d2 = {"Lcom/inmobile/MMEController$Companion;", MMEConstants.EMPTY, "()V", "instance", "Lcom/inmobile/MMEController;", "getInstance$annotations", "getInstance", "()Lcom/inmobile/MMEController;", "instance$delegate", "Lkotlin/Lazy;", "lockUba", "getLockUba$sse_stNormalRelease", "()Ljava/lang/Object;", "getInstanceSuspendable", "Lcom/inmobile/MMEControllerSuspendable;", "context", "Landroid/content/Context;", "getUbaInstance", "Lcom/inmobile/uba/Uba;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: К041AК041A041AКК, reason: contains not printable characters */
        public static int f157041A041A041A = 0;

        /* JADX INFO: renamed from: КК041A041AККК, reason: contains not printable characters */
        public static int f158041A041A = 34;

        /* JADX INFO: renamed from: КК041AК041AКК, reason: contains not printable characters */
        public static int f159041A041A = 1;

        /* JADX INFO: renamed from: КККК041AКК, reason: contains not printable characters */
        public static int f160041A = 2;

        private Companion() {
        }

        @JvmStatic
        public static /* synthetic */ void getInstance$annotations() {
        }

        /* JADX INFO: renamed from: К041A041A041AККК, reason: contains not printable characters */
        public static int m218041A041A041A() {
            return 1;
        }

        /* JADX INFO: renamed from: К041A041AК041AКК, reason: contains not printable characters */
        public static int m219041A041A041A() {
            return 2;
        }

        /* JADX INFO: renamed from: К041AКК041AКК, reason: contains not printable characters */
        public static int m220041A041A() {
            return 53;
        }

        /* JADX INFO: renamed from: ККК041A041AКК, reason: contains not printable characters */
        public static int m221041A041A() {
            return 0;
        }

        public final MMEController getInstance() {
            int i = f158041A041A;
            if ((i * (m218041A041A041A() + i)) % f160041A != 0) {
                f158041A041A = m220041A041A();
                f160041A = 17;
            }
            Lazy lazy = MMEController.instance$delegate;
            int i2 = f158041A041A;
            if ((i2 * (f159041A041A + i2)) % m219041A041A041A() != 0) {
                f158041A041A = 44;
                f159041A041A = 5;
            }
            return (MMEController) lazy.getValue();
        }

        public final MMEControllerSuspendable getInstanceSuspendable(Context context) {
            int i = f158041A041A;
            if ((i * (f159041A041A + i)) % f160041A != 0) {
                f158041A041A = m220041A041A();
                f159041A041A = m220041A041A();
            }
            Intrinsics.checkNotNullParameter(context, "context");
            MMEControllerSuspendable mMEControllerSuspendableP = k0.a.a(context).p();
            if (((f158041A041A + m218041A041A041A()) * f158041A041A) % f160041A != m221041A041A()) {
                f158041A041A = 32;
                f159041A041A = m220041A041A();
            }
            return mMEControllerSuspendableP;
        }

        public final Object getLockUba$sse_stNormalRelease() {
            Object objAccess$getLockUba$cp = MMEController.access$getLockUba$cp();
            int i = f158041A041A;
            int i2 = f159041A041A;
            int i3 = f160041A;
            if (((i + i2) * i) % i3 != 0) {
                if ((i * (i2 + i)) % i3 != 0) {
                    f158041A041A = 61;
                    f159041A041A = m220041A041A();
                }
                f158041A041A = m220041A041A();
                f159041A041A = 32;
            }
            return objAccess$getLockUba$cp;
        }

        @JvmStatic
        public final Uba getUbaInstance() throws SDKLicenseException, SdkNotRegisteredException, PackageManager.NameNotFoundException, UbaUrlNotSetException {
            int i = f158041A041A;
            if (((f159041A041A + i) * i) % f160041A != f157041A041A041A) {
                f158041A041A = 66;
                f157041A041A041A = m220041A041A();
            }
            Uba ubaInstanceInternal$sse_stNormalRelease = getInstance().getUbaInstanceInternal$sse_stNormalRelease();
            int i2 = f158041A041A;
            if (((f159041A041A + i2) * i2) % f160041A != m221041A041A()) {
                f158041A041A = 4;
                f157041A041A041A = 68;
            }
            return ubaInstanceInternal$sse_stNormalRelease;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MMEController$θθθθθππ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010$\u0010\u0000\u001aD\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00040\u0004\u0018\u0001 \u0003* \u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00050\u0001H\u008a@"}, d2 = {"<anonymous>", MMEConstants.EMPTY, MMEConstants.EMPTY, "kotlin.jvm.PlatformType", MMEConstants.EMPTY, MMEConstants.EMPTY}, k = 3, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MMEController$requestListUpdate$1", f = "MMEController.kt", i = {}, l = {759}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0028 extends SuspendLambda implements Function1<Continuation<? super Map<String, Object>>, Object> {

        /* JADX INFO: renamed from: Ч042704270427Ч04270427, reason: contains not printable characters */
        public int f16104270427042704270427;

        /* JADX INFO: renamed from: Ч04270427Ч042704270427, reason: contains not printable characters */
        public final /* synthetic */ String f16204270427042704270427;

        /* JADX INFO: renamed from: Ч0427ЧЧ042704270427, reason: contains not printable characters */
        public final /* synthetic */ List<String> f1630427042704270427;

        /* JADX INFO: renamed from: ЧЧ0427Ч042704270427, reason: contains not printable characters */
        public final /* synthetic */ String f1640427042704270427;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0028(List<String> list, String str, String str2, Continuation<? super C0028> continuation) {
            super(1, continuation);
            this.f1630427042704270427 = list;
            this.f1640427042704270427 = str;
            this.f16204270427042704270427 = str2;
        }

        /* JADX INFO: renamed from: Н041D041D041DННН, reason: contains not printable characters */
        public static int m227041D041D041D() {
            return 2;
        }

        /* JADX INFO: renamed from: Н041DН041DННН, reason: contains not printable characters */
        public static int m228041D041D() {
            return 0;
        }

        /* JADX INFO: renamed from: НН041D041DННН, reason: contains not printable characters */
        public static int m229041D041D() {
            return 1;
        }

        /* JADX INFO: renamed from: ННН041DННН, reason: contains not printable characters */
        public static int m230041D() {
            return 40;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            int iM230041D = m230041D();
            if ((iM230041D * (m229041D041D() + iM230041D)) % m227041D041D041D() != 0) {
                int iM230041D2 = ((m230041D() + m229041D041D()) * m230041D()) % m227041D041D041D();
                m228041D041D();
            }
            return MMEController.this.new C0028(this.f1630427042704270427, this.f1640427042704270427, this.f16204270427042704270427, continuation);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM230041D = m230041D();
            int iM229041D041D = (iM230041D * (m229041D041D() + iM230041D)) % m227041D041D041D();
            Object objM2310400040004000400 = m2310400040004000400((Continuation) obj);
            int iM230041D2 = ((m230041D() + m229041D041D()) * m230041D()) % m227041D041D041D();
            m228041D041D();
            return objM2310400040004000400;
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f16104270427042704270427;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            αίαίίίί r7 = MMEController.access$getDelegate(MMEController.this);
            List<String> list = this.f1630427042704270427;
            int iM230041D = m230041D();
            int iM229041D041D = (iM230041D * (m229041D041D() + iM230041D)) % m227041D041D041D();
            String str = this.f1640427042704270427;
            String str2 = this.f16204270427042704270427;
            this.f16104270427042704270427 = 1;
            int iM230041D2 = ((m230041D() + m229041D041D()) * m230041D()) % m227041D041D041D();
            m228041D041D();
            Object objF = r7.f(list, str, str2, this);
            return objF == coroutine_suspended ? coroutine_suspended : objF;
        }

        /* JADX INFO: renamed from: Ѐ0400ЀЀ040004000400, reason: contains not printable characters */
        public final Object m2310400040004000400(Continuation<? super Map<String, Object>> continuation) {
            C0028 c0028Create = create(continuation);
            int iM230041D = ((m230041D() + m229041D041D()) * m230041D()) % m227041D041D041D();
            m228041D041D();
            int iM230041D2 = m230041D();
            int iM229041D041D = (iM230041D2 * (m229041D041D() + iM230041D2)) % m227041D041D041D();
            return c0028Create.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MMEController$θθθθπθπ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", MMEConstants.EMPTY, "Lcom/inmobile/InAuthenticateMessage;"}, k = 3, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MMEController$doGetPendingMessagesFromServer$1", f = "MMEController.kt", i = {}, l = {1135}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0029 extends SuspendLambda implements Function1<Continuation<? super List<? extends InAuthenticateMessage>>, Object> {

        /* JADX INFO: renamed from: Ч04270427ЧЧ0427Ч, reason: contains not printable characters */
        public final /* synthetic */ String f166042704270427;

        /* JADX INFO: renamed from: Ч0427ЧЧЧ0427Ч, reason: contains not printable characters */
        public int f16704270427;

        /* JADX INFO: renamed from: ЧЧЧ0427Ч0427Ч, reason: contains not printable characters */
        public final /* synthetic */ String f16904270427;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0029(String str, String str2, Continuation<? super C0029> continuation) {
            super(1, continuation);
            this.f166042704270427 = str;
            this.f16904270427 = str2;
        }

        /* JADX INFO: renamed from: К041A041AККК041A, reason: contains not printable characters */
        public static int m232041A041A041A() {
            return 1;
        }

        /* JADX INFO: renamed from: К041AК041AКК041A, reason: contains not printable characters */
        public static int m233041A041A041A() {
            return 0;
        }

        /* JADX INFO: renamed from: КК041AККК041A, reason: contains not printable characters */
        public static int m234041A041A() {
            return 47;
        }

        /* JADX INFO: renamed from: ККК041AКК041A, reason: contains not printable characters */
        public static int m235041A041A() {
            return 2;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            C0029 c0029 = MMEController.this.new C0029(this.f166042704270427, this.f16904270427, continuation);
            if (((m234041A041A() + m232041A041A041A()) * m234041A041A()) % m235041A041A() != m233041A041A041A()) {
                int iM234041A041A = ((m234041A041A() + m232041A041A041A()) * m234041A041A()) % m235041A041A();
                m233041A041A041A();
            }
            return c0029;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM234041A041A = m234041A041A();
            int iM232041A041A041A = (iM234041A041A * (m232041A041A041A() + iM234041A041A)) % m235041A041A();
            int iM234041A041A2 = m234041A041A();
            int iM232041A041A041A2 = (iM234041A041A2 * (m232041A041A041A() + iM234041A041A2)) % m235041A041A();
            return m236040004000400((Continuation) obj);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f16704270427;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                int iM234041A041A = ((m234041A041A() + m232041A041A041A()) * m234041A041A()) % m235041A041A();
                m233041A041A041A();
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
            int iM234041A041A2 = m234041A041A();
            int iM232041A041A041A = (iM234041A041A2 * (m232041A041A041A() + iM234041A041A2)) % m235041A041A();
            αίαίίίί r5 = MMEController.access$getDelegate(MMEController.this);
            String str = this.f166042704270427;
            String str2 = this.f16904270427;
            this.f16704270427 = 1;
            Object objH = r5.h(str, str2, this);
            return objH == coroutine_suspended ? coroutine_suspended : objH;
        }

        /* JADX INFO: renamed from: Ѐ0400ЀЀЀ04000400, reason: contains not printable characters */
        public final Object m236040004000400(Continuation<? super List<InAuthenticateMessage>> continuation) {
            int iM234041A041A = ((m234041A041A() + m232041A041A041A()) * m234041A041A()) % m235041A041A();
            m233041A041A041A();
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MMEController$θθθθπππ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", MMEConstants.EMPTY}, k = 3, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MMEController$whiteBoxUpdateItem$1", f = "MMEController.kt", i = {}, l = {910}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0030 extends SuspendLambda implements Function1<Continuation<? super String>, Object> {

        /* JADX INFO: renamed from: Ѵ04740474047404740474Ѵ, reason: contains not printable characters */
        public final /* synthetic */ byte[] f17004740474047404740474;

        /* JADX INFO: renamed from: ѴѴ0474047404740474Ѵ, reason: contains not printable characters */
        public final /* synthetic */ String f1720474047404740474;

        /* JADX INFO: renamed from: ѴѴѴ047404740474Ѵ, reason: contains not printable characters */
        public int f173047404740474;

        /* JADX INFO: renamed from: ѴѴѴѴѴѴ0474, reason: contains not printable characters */
        public final /* synthetic */ WhiteboxPolicy[] f1740474;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0030(String str, byte[] bArr, WhiteboxPolicy[] whiteboxPolicyArr, Continuation<? super C0030> continuation) {
            super(1, continuation);
            this.f1720474047404740474 = str;
            this.f17004740474047404740474 = bArr;
            this.f1740474 = whiteboxPolicyArr;
        }

        /* JADX INFO: renamed from: Н041D041D041DНН041D, reason: contains not printable characters */
        public static int m237041D041D041D041D() {
            return 0;
        }

        /* JADX INFO: renamed from: Н041DН041DНН041D, reason: contains not printable characters */
        public static int m238041D041D041D() {
            return 1;
        }

        /* JADX INFO: renamed from: НН041D041DНН041D, reason: contains not printable characters */
        public static int m239041D041D041D() {
            return 2;
        }

        /* JADX INFO: renamed from: ННН041DНН041D, reason: contains not printable characters */
        public static int m240041D041D() {
            return 43;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            C0030 c0030 = MMEController.this.new C0030(this.f1720474047404740474, this.f17004740474047404740474, this.f1740474, continuation);
            if (((m240041D041D() + m238041D041D041D()) * m240041D041D()) % m239041D041D041D() != m237041D041D041D041D()) {
                int iM240041D041D = ((m240041D041D() + m238041D041D041D()) * m240041D041D()) % m239041D041D041D();
                m237041D041D041D041D();
            }
            return c0030;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            if (((m240041D041D() + m238041D041D041D()) * m240041D041D()) % m239041D041D041D() != m237041D041D041D041D()) {
                int iM240041D041D = m240041D041D();
                int iM238041D041D041D = (iM240041D041D * (m238041D041D041D() + iM240041D041D)) % m239041D041D041D();
            }
            return m24104080408((Continuation) obj);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int iM240041D041D = m240041D041D();
            int iM238041D041D041D = (iM240041D041D * (m238041D041D041D() + iM240041D041D)) % m239041D041D041D();
            int i = this.f173047404740474;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return MMEConstants.STORAGE_TYPE_SSE;
            }
            ResultKt.throwOnFailure(obj);
            ψψψψψψξ r8 = MMEController.access$getApiCore(MMEController.this);
            String str = this.f1720474047404740474;
            byte[] bArr = this.f17004740474047404740474;
            WhiteboxPolicy[] whiteboxPolicyArr = this.f1740474;
            int iM240041D041D2 = m240041D041D();
            int iM238041D041D041D2 = (iM240041D041D2 * (m238041D041D041D() + iM240041D041D2)) % m239041D041D041D();
            WhiteboxPolicy[] whiteboxPolicyArr2 = (WhiteboxPolicy[]) Arrays.copyOf(whiteboxPolicyArr, this.f1740474.length);
            this.f173047404740474 = 1;
            return r8.O(str, bArr, whiteboxPolicyArr2, this) == coroutine_suspended ? coroutine_suspended : MMEConstants.STORAGE_TYPE_SSE;
        }

        /* JADX INFO: renamed from: Ј04080408ЈЈЈЈ, reason: contains not printable characters */
        public final Object m24104080408(Continuation<? super String> continuation) {
            C0030 c0030Create = create(continuation);
            if (((m240041D041D() + m238041D041D041D()) * m240041D041D()) % m239041D041D041D() != m237041D041D041D041D()) {
                int iM240041D041D = ((m240041D041D() + m238041D041D041D()) * m240041D041D()) % m239041D041D041D();
                m237041D041D041D041D();
            }
            return c0030Create.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MMEController$θθθπθθπ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/inmobile/sse/core/api/ApiCore;", "invoke"}, k = 3, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
    public static final class C0031 extends Lambda implements Function0<ψψψψψψξ> {

        /* JADX INFO: renamed from: Ч0427ЧЧ0427ЧЧ, reason: contains not printable characters */
        public static final C0031 f17504270427 = new C0031();

        static {
            int iM244041A041A = ((m244041A041A() + m242041A041A041A()) * m244041A041A()) % m245041A041A();
            m243041A041A041A();
        }

        public C0031() {
            super(0);
        }

        /* JADX INFO: renamed from: К041A041AКК041AК, reason: contains not printable characters */
        public static int m242041A041A041A() {
            return 1;
        }

        /* JADX INFO: renamed from: К041AК041AК041AК, reason: contains not printable characters */
        public static int m243041A041A041A() {
            return 0;
        }

        /* JADX INFO: renamed from: КК041AКК041AК, reason: contains not printable characters */
        public static int m244041A041A() {
            return 83;
        }

        /* JADX INFO: renamed from: ККК041AК041AК, reason: contains not printable characters */
        public static int m245041A041A() {
            return 2;
        }

        /* JADX INFO: renamed from: Ѐ0400Ѐ04000400Ѐ0400, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public final ψψψψψψξ invoke() {
            n0 n0VarA = n0.u.a();
            int iM244041A041A = m244041A041A();
            int iM242041A041A041A = (iM244041A041A * (m242041A041A041A() + iM244041A041A)) % m245041A041A();
            int iM244041A041A2 = m244041A041A();
            int iM242041A041A041A2 = (iM244041A041A2 * (m242041A041A041A() + iM244041A041A2)) % m245041A041A();
            return n0VarA.b();
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MMEController$θθθπθππ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\u0010\u0000\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", MMEConstants.EMPTY, MMEConstants.EMPTY, MMEConstants.EMPTY}, k = 3, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MMEController$updateDeviceToken$1", f = "MMEController.kt", i = {}, l = {1076}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0032 extends SuspendLambda implements Function1<Continuation<? super Map<String, ?>>, Object> {

        /* JADX INFO: renamed from: Ѵ04740474Ѵ0474ѴѴ, reason: contains not printable characters */
        public int f176047404740474;

        /* JADX INFO: renamed from: Ѵ0474Ѵ04740474ѴѴ, reason: contains not printable characters */
        public final /* synthetic */ String f177047404740474;

        /* JADX INFO: renamed from: ѴѴ047404740474ѴѴ, reason: contains not printable characters */
        public final /* synthetic */ String f178047404740474;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0032(String str, String str2, Continuation<? super C0032> continuation) {
            super(1, continuation);
            this.f177047404740474 = str;
            this.f178047404740474 = str2;
        }

        /* JADX INFO: renamed from: Н041D041D041DН041DН, reason: contains not printable characters */
        public static int m247041D041D041D041D() {
            return 0;
        }

        /* JADX INFO: renamed from: Н041DН041DН041DН, reason: contains not printable characters */
        public static int m248041D041D041D() {
            return 1;
        }

        /* JADX INFO: renamed from: НН041D041DН041DН, reason: contains not printable characters */
        public static int m249041D041D041D() {
            return 2;
        }

        /* JADX INFO: renamed from: ННН041DН041DН, reason: contains not printable characters */
        public static int m250041D041D() {
            return 48;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            C0032 c0032 = MMEController.this.new C0032(this.f177047404740474, this.f178047404740474, continuation);
            int iM250041D041D = m250041D041D();
            if ((iM250041D041D * (m248041D041D041D() + iM250041D041D)) % m249041D041D041D() != 0) {
                int iM250041D041D2 = ((m250041D041D() + m248041D041D041D()) * m250041D041D()) % m249041D041D041D();
                m247041D041D041D041D();
            }
            return c0032;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM250041D041D = m250041D041D();
            int iM248041D041D041D = m248041D041D041D() + iM250041D041D;
            int iM250041D041D2 = ((m250041D041D() + m248041D041D041D()) * m250041D041D()) % m249041D041D041D();
            m247041D041D041D041D();
            int iM249041D041D041D = (iM250041D041D * iM248041D041D041D) % m249041D041D041D();
            return m25104000400040004000400((Continuation) obj);
        }

        public final Object invokeSuspend(Object obj) {
            int iM250041D041D = m250041D041D();
            int iM248041D041D041D = (iM250041D041D * (m248041D041D041D() + iM250041D041D)) % m249041D041D041D();
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f176047404740474;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                αίαίίίί r5 = MMEController.access$getDelegate(MMEController.this);
                String str = this.f177047404740474;
                String str2 = this.f178047404740474;
                this.f176047404740474 = 1;
                if (r5.j(str, str2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return MapsKt.emptyMap();
        }

        /* JADX INFO: renamed from: Ѐ0400Ѐ0400040004000400, reason: contains not printable characters */
        public final Object m25104000400040004000400(Continuation<? super Map<String, ?>> continuation) {
            C0032 c0032Create = create(continuation);
            Unit unit = Unit.INSTANCE;
            int iM250041D041D = ((m250041D041D() + m248041D041D041D()) * m250041D041D()) % m249041D041D041D();
            m247041D041D041D041D();
            return c0032Create.invokeSuspend(unit);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MMEController$θθθππθπ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", "Lcom/inmobile/MLScoringLog;"}, k = 3, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MMEController$getLocalModelState$1", f = "MMEController.kt", i = {}, l = {816}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0033 extends SuspendLambda implements Function1<Continuation<? super MLScoringLog>, Object> {

        /* JADX INFO: renamed from: ЧЧ042704270427Ч0427, reason: contains not printable characters */
        public int f1810427042704270427;

        /* JADX INFO: renamed from: ЧЧЧЧЧ04270427, reason: contains not printable characters */
        public final /* synthetic */ MMEConstants.MLEventType f18204270427;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0033(MMEConstants.MLEventType mLEventType, Continuation<? super C0033> continuation) {
            super(1, continuation);
            this.f18204270427 = mLEventType;
        }

        /* JADX INFO: renamed from: К041A041AКК041A041A, reason: contains not printable characters */
        public static int m252041A041A041A041A() {
            return 0;
        }

        /* JADX INFO: renamed from: К041AК041AК041A041A, reason: contains not printable characters */
        public static int m253041A041A041A041A() {
            return 2;
        }

        /* JADX INFO: renamed from: КК041AКК041A041A, reason: contains not printable characters */
        public static int m254041A041A041A() {
            return 25;
        }

        /* JADX INFO: renamed from: ККК041AК041A041A, reason: contains not printable characters */
        public static int m255041A041A041A() {
            return 1;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            int iM254041A041A041A = m254041A041A041A();
            int iM255041A041A041A = (iM254041A041A041A * (m255041A041A041A() + iM254041A041A041A)) % m253041A041A041A041A();
            C0033 c0033 = MMEController.this.new C0033(this.f18204270427, continuation);
            int iM254041A041A041A2 = ((m254041A041A041A() + m255041A041A041A()) * m254041A041A041A()) % m253041A041A041A041A();
            m252041A041A041A041A();
            return c0033;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            Continuation<? super MLScoringLog> continuation = (Continuation) obj;
            if (((m254041A041A041A() + m255041A041A041A()) * m254041A041A041A()) % m253041A041A041A041A() != m252041A041A041A041A()) {
                int iM254041A041A041A = m254041A041A041A();
                int iM255041A041A041A = (iM254041A041A041A * (m255041A041A041A() + iM254041A041A041A)) % m253041A041A041A041A();
            }
            return m2560400040004000400(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f1810427042704270427;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            int iM254041A041A041A = ((m254041A041A041A() + m255041A041A041A()) * m254041A041A041A()) % m253041A041A041A041A();
            m252041A041A041A041A();
            ResultKt.throwOnFailure(obj);
            ψψψψψψξ r5 = MMEController.access$getApiCore(MMEController.this);
            int iM254041A041A041A2 = ((m254041A041A041A() + m255041A041A041A()) * m254041A041A041A()) % m253041A041A041A041A();
            m252041A041A041A041A();
            MMEConstants.MLEventType mLEventType = this.f18204270427;
            this.f1810427042704270427 = 1;
            Object objT = r5.t(mLEventType, this);
            return objT == coroutine_suspended ? coroutine_suspended : objT;
        }

        /* JADX INFO: renamed from: Ѐ0400Ѐ0400Ѐ04000400, reason: contains not printable characters */
        public final Object m2560400040004000400(Continuation<? super MLScoringLog> continuation) {
            C0033 c0033Create = create(continuation);
            int iM254041A041A041A = m254041A041A041A();
            int iM255041A041A041A = (iM254041A041A041A * (m255041A041A041A() + iM254041A041A041A)) % m253041A041A041A041A();
            int iM254041A041A041A2 = m254041A041A041A();
            int iM255041A041A041A2 = (iM254041A041A041A2 * (m255041A041A041A() + iM254041A041A041A2)) % m253041A041A041A041A();
            return c0033Create.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MMEController$θθπθθππ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\u0010\u0000\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", MMEConstants.EMPTY, MMEConstants.EMPTY, MMEConstants.EMPTY}, k = 3, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MMEController$sendCustomerResponse$1", f = "MMEController.kt", i = {}, l = {1204}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0034 extends SuspendLambda implements Function1<Continuation<? super Map<String, ?>>, Object> {

        /* JADX INFO: renamed from: Ѵ047404740474ѴѴѴ, reason: contains not printable characters */
        public final /* synthetic */ String f183047404740474;

        /* JADX INFO: renamed from: Ѵ04740474ѴѴѴѴ, reason: contains not printable characters */
        public final /* synthetic */ String f18404740474;

        /* JADX INFO: renamed from: Ѵ0474Ѵ0474ѴѴѴ, reason: contains not printable characters */
        public final /* synthetic */ String f18504740474;

        /* JADX INFO: renamed from: Ѵ0474ѴѴѴѴѴ, reason: contains not printable characters */
        public int f1860474;

        /* JADX INFO: renamed from: ѴѴ04740474ѴѴѴ, reason: contains not printable characters */
        public final /* synthetic */ String f18704740474;

        /* JADX INFO: renamed from: ѴѴѴ0474ѴѴѴ, reason: contains not printable characters */
        public final /* synthetic */ InAuthenticateMessage f1890474;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0034(String str, InAuthenticateMessage inAuthenticateMessage, String str2, String str3, String str4, Continuation<? super C0034> continuation) {
            super(1, continuation);
            this.f18404740474 = str;
            this.f1890474 = inAuthenticateMessage;
            this.f18504740474 = str2;
            this.f18704740474 = str3;
            this.f183047404740474 = str4;
        }

        /* JADX INFO: renamed from: Н041D041D041D041DНН, reason: contains not printable characters */
        public static int m257041D041D041D041D() {
            return 0;
        }

        /* JADX INFO: renamed from: Н041DН041D041DНН, reason: contains not printable characters */
        public static int m258041D041D041D() {
            return 1;
        }

        /* JADX INFO: renamed from: НН041D041D041DНН, reason: contains not printable characters */
        public static int m259041D041D041D() {
            return 2;
        }

        /* JADX INFO: renamed from: ННН041D041DНН, reason: contains not printable characters */
        public static int m260041D041D() {
            return 64;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            C0034 c0034 = MMEController.this.new C0034(this.f18404740474, this.f1890474, this.f18504740474, this.f18704740474, this.f183047404740474, continuation);
            int iM260041D041D = m260041D041D();
            int iM258041D041D041D = (iM260041D041D * (m258041D041D041D() + iM260041D041D)) % m259041D041D041D();
            int iM260041D041D2 = ((m260041D041D() + m258041D041D041D()) * m260041D041D()) % m259041D041D041D();
            m257041D041D041D041D();
            return c0034;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM260041D041D = ((m260041D041D() + m258041D041D041D()) * m260041D041D()) % m259041D041D041D();
            m257041D041D041D041D();
            int iM260041D041D2 = ((m260041D041D() + m258041D041D041D()) * m260041D041D()) % m259041D041D041D();
            m257041D041D041D041D();
            return m26104000400040004000400((Continuation) obj);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f1860474;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            αίαίίίί r3 = MMEController.access$getDelegate(MMEController.this);
            String str = this.f18404740474;
            InAuthenticateMessage inAuthenticateMessage = this.f1890474;
            String str2 = this.f18504740474;
            String str3 = this.f18704740474;
            String priority = this.f183047404740474;
            if (priority == null) {
                priority = inAuthenticateMessage.getPriority();
            }
            this.f1860474 = 1;
            Object objI = r3.i(str, inAuthenticateMessage, str2, str3, priority, this);
            return objI == coroutine_suspended ? coroutine_suspended : objI;
        }

        /* JADX INFO: renamed from: Ѐ04000400Ѐ040004000400, reason: contains not printable characters */
        public final Object m26104000400040004000400(Continuation<? super Map<String, ?>> continuation) {
            Object objInvokeSuspend = create(continuation).invokeSuspend(Unit.INSTANCE);
            int iM260041D041D = (m260041D041D() + m258041D041D041D()) * m260041D041D();
            int iM259041D041D041D = m259041D041D041D();
            int iM260041D041D2 = m260041D041D();
            int iM258041D041D041D = (iM260041D041D2 * (m258041D041D041D() + iM260041D041D2)) % m259041D041D041D();
            int i = iM260041D041D % iM259041D041D041D;
            m257041D041D041D041D();
            return objInvokeSuspend;
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MMEController$θθπθπθπ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010$\u0010\u0000\u001aD\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00040\u0004\u0018\u0001 \u0003* \u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00050\u0001H\u008a@"}, d2 = {"<anonymous>", MMEConstants.EMPTY, MMEConstants.EMPTY, "kotlin.jvm.PlatformType", MMEConstants.EMPTY, MMEConstants.EMPTY}, k = 3, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MMEController$doSendCustomLog$1", f = "MMEController.kt", i = {}, l = {670}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0035 extends SuspendLambda implements Function1<Continuation<? super Map<String, Object>>, Object> {

        /* JADX INFO: renamed from: Ч04270427042704270427Ч, reason: contains not printable characters */
        public int f19004270427042704270427;

        /* JADX INFO: renamed from: Ч04270427ЧЧЧ0427, reason: contains not printable characters */
        public final /* synthetic */ String f191042704270427;

        /* JADX INFO: renamed from: Ч0427Ч0427ЧЧ0427, reason: contains not printable characters */
        public final /* synthetic */ MMEConstants.MLEventType f192042704270427;

        /* JADX INFO: renamed from: Ч0427ЧЧЧЧ0427, reason: contains not printable characters */
        public final /* synthetic */ Map<String, String> f19304270427;

        /* JADX INFO: renamed from: ЧЧ0427ЧЧЧ0427, reason: contains not printable characters */
        public final /* synthetic */ MMEController f19404270427;

        /* JADX INFO: renamed from: ЧЧЧ0427ЧЧ0427, reason: contains not printable characters */
        public final /* synthetic */ Map<MMEConstants.DISCLOSURES, Boolean> f19504270427;

        /* JADX INFO: renamed from: ЧЧЧЧЧЧ0427, reason: contains not printable characters */
        public final /* synthetic */ String f1960427;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0035(String str, Map<String, String> map, MMEController mMEController, String str2, Map<MMEConstants.DISCLOSURES, Boolean> map2, MMEConstants.MLEventType mLEventType, Continuation<? super C0035> continuation) {
            super(1, continuation);
            this.f1960427 = str;
            this.f19304270427 = map;
            this.f19404270427 = mMEController;
            this.f191042704270427 = str2;
            this.f19504270427 = map2;
            this.f192042704270427 = mLEventType;
        }

        /* JADX INFO: renamed from: К041A041AК041AК041A, reason: contains not printable characters */
        public static int m262041A041A041A041A() {
            return 0;
        }

        /* JADX INFO: renamed from: К041AК041A041AК041A, reason: contains not printable characters */
        public static int m263041A041A041A041A() {
            return 2;
        }

        /* JADX INFO: renamed from: КК041AК041AК041A, reason: contains not printable characters */
        public static int m264041A041A041A() {
            return 60;
        }

        /* JADX INFO: renamed from: ККК041A041AК041A, reason: contains not printable characters */
        public static int m265041A041A041A() {
            return 1;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            C0035 c0035 = new C0035(this.f1960427, this.f19304270427, this.f19404270427, this.f191042704270427, this.f19504270427, this.f192042704270427, continuation);
            int iM264041A041A041A = m264041A041A041A() + m265041A041A041A();
            int iM264041A041A041A2 = m264041A041A041A();
            int iM264041A041A041A3 = ((m264041A041A041A() + m265041A041A041A()) * m264041A041A041A()) % m263041A041A041A041A();
            m262041A041A041A041A();
            int iM263041A041A041A041A = (iM264041A041A041A * iM264041A041A041A2) % m263041A041A041A041A();
            m262041A041A041A041A();
            return c0035;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM264041A041A041A = m264041A041A041A();
            if ((iM264041A041A041A * (m265041A041A041A() + iM264041A041A041A)) % m263041A041A041A041A() != 0) {
                int iM264041A041A041A2 = ((m264041A041A041A() + m265041A041A041A()) * m264041A041A041A()) % m263041A041A041A041A();
                m262041A041A041A041A();
            }
            return m2660400040004000400((Continuation) obj);
        }

        public final Object invokeSuspend(Object obj) throws InvalidParameterException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f19004270427042704270427;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            String str = this.f1960427;
            if (str == null || str.length() == 0) {
                throw new InvalidParameterException(MMEConstants.MISSING_PARAMETER_SERVER_URL, "ServerURL parameter is null or empty");
            }
            Map<String, String> map = this.f19304270427;
            if (map == null || map.isEmpty()) {
                throw new InvalidParameterException(MMEConstants.MISSING_PARAMETER_CUSTOMLOG, "CustomLog parameter is null or empty");
            }
            αίαίίίί r3 = MMEController.access$getDelegate(this.f19404270427);
            List listEmptyList = CollectionsKt.emptyList();
            Map<String, String> map2 = this.f19304270427;
            String str2 = this.f191042704270427;
            String str3 = this.f1960427;
            Map<MMEConstants.DISCLOSURES, Boolean> map3 = this.f19504270427;
            MMEConstants.MLEventType mLEventType = this.f192042704270427;
            this.f19004270427042704270427 = 1;
            Object objM = r3.m(listEmptyList, map2, str2, str3, map3, mLEventType, this);
            int iM264041A041A041A = m264041A041A041A();
            int iM265041A041A041A = (iM264041A041A041A * (m265041A041A041A() + iM264041A041A041A)) % m263041A041A041A041A();
            return objM == coroutine_suspended ? coroutine_suspended : objM;
        }

        /* JADX INFO: renamed from: Ѐ04000400ЀЀ04000400, reason: contains not printable characters */
        public final Object m2660400040004000400(Continuation<? super Map<String, Object>> continuation) {
            C0035 c0035Create = create(continuation);
            int iM264041A041A041A = m264041A041A041A();
            if ((iM264041A041A041A * (m265041A041A041A() + iM264041A041A041A)) % m263041A041A041A041A() != 0) {
                int iM264041A041A041A2 = ((m264041A041A041A() + m265041A041A041A()) * m264041A041A041A()) % m263041A041A041A041A();
                m262041A041A041A041A();
            }
            return c0035Create.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MMEController$θθππθθπ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroid/content/Context;", "invoke"}, k = 3, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
    public static final class C0036 extends Lambda implements Function0<Context> {

        /* JADX INFO: renamed from: Ч0427042704270427ЧЧ, reason: contains not printable characters */
        public static final C0036 f1970427042704270427 = new C0036();

        public C0036() {
            super(0);
        }

        /* JADX INFO: renamed from: К041A041AК041A041AК, reason: contains not printable characters */
        public static int m267041A041A041A041A() {
            return 0;
        }

        /* JADX INFO: renamed from: К041AК041A041A041AК, reason: contains not printable characters */
        public static int m268041A041A041A041A() {
            return 2;
        }

        /* JADX INFO: renamed from: КК041AК041A041AК, reason: contains not printable characters */
        public static int m269041A041A041A() {
            return 82;
        }

        /* JADX INFO: renamed from: ККК041A041A041AК, reason: contains not printable characters */
        public static int m270041A041A041A() {
            return 1;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            Context contextM27104000400040004000400 = m27104000400040004000400();
            int iM269041A041A041A = m269041A041A041A();
            if ((iM269041A041A041A * (m270041A041A041A() + iM269041A041A041A)) % m268041A041A041A041A() != 0) {
                int iM269041A041A041A2 = m269041A041A041A();
                int iM270041A041A041A = (iM269041A041A041A2 * (m270041A041A041A() + iM269041A041A041A2)) % m268041A041A041A041A();
            }
            return contextM27104000400040004000400;
        }

        /* JADX INFO: renamed from: Ѐ0400040004000400Ѐ0400, reason: contains not printable characters */
        public final Context m27104000400040004000400() {
            Context contextG = n0.u.a().g();
            int iM269041A041A041A = ((m269041A041A041A() + m270041A041A041A()) * m269041A041A041A()) % m268041A041A041A041A();
            int iM269041A041A041A2 = ((m269041A041A041A() + m270041A041A041A()) * m269041A041A041A()) % m268041A041A041A041A();
            m267041A041A041A041A();
            m267041A041A041A041A();
            return contextG;
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MMEController$θθππθππ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", MMEConstants.EMPTY}, k = 3, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MMEController$whiteBoxDestroyItem$1", f = "MMEController.kt", i = {}, l = {934}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0037 extends SuspendLambda implements Function1<Continuation<? super String>, Object> {

        /* JADX INFO: renamed from: Ѵ047404740474Ѵ0474Ѵ, reason: contains not printable characters */
        public final /* synthetic */ WhiteboxPolicy[] f1980474047404740474;

        /* JADX INFO: renamed from: ѴѴ04740474Ѵ0474Ѵ, reason: contains not printable characters */
        public final /* synthetic */ String f200047404740474;

        /* JADX INFO: renamed from: ѴѴѴ0474Ѵ0474Ѵ, reason: contains not printable characters */
        public int f20104740474;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0037(String str, WhiteboxPolicy[] whiteboxPolicyArr, Continuation<? super C0037> continuation) {
            super(1, continuation);
            this.f200047404740474 = str;
            this.f1980474047404740474 = whiteboxPolicyArr;
        }

        /* JADX INFO: renamed from: Н041D041D041D041D041DН, reason: contains not printable characters */
        public static int m272041D041D041D041D041D() {
            return 2;
        }

        /* JADX INFO: renamed from: Н041DН041D041D041DН, reason: contains not printable characters */
        public static int m273041D041D041D041D() {
            return 0;
        }

        /* JADX INFO: renamed from: НН041D041D041D041DН, reason: contains not printable characters */
        public static int m274041D041D041D041D() {
            return 1;
        }

        /* JADX INFO: renamed from: ННН041D041D041DН, reason: contains not printable characters */
        public static int m275041D041D041D() {
            return 87;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            C0037 c0037 = MMEController.this.new C0037(this.f200047404740474, this.f1980474047404740474, continuation);
            int iM275041D041D041D = ((m275041D041D041D() + m274041D041D041D041D()) * m275041D041D041D()) % m272041D041D041D041D041D();
            m273041D041D041D041D();
            return c0037;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM275041D041D041D = m275041D041D041D();
            int iM274041D041D041D041D = (iM275041D041D041D * (m274041D041D041D041D() + iM275041D041D041D)) % m272041D041D041D041D041D();
            int iM275041D041D041D2 = m275041D041D041D();
            int iM274041D041D041D041D2 = (iM275041D041D041D2 * (m274041D041D041D041D() + iM275041D041D041D2)) % m272041D041D041D041D041D();
            return m2760408((Continuation) obj);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f20104740474;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ψψψψψψξ r6 = MMEController.access$getApiCore(MMEController.this);
                String str = this.f200047404740474;
                WhiteboxPolicy[] whiteboxPolicyArr = this.f1980474047404740474;
                WhiteboxPolicy[] whiteboxPolicyArr2 = (WhiteboxPolicy[]) Arrays.copyOf(whiteboxPolicyArr, whiteboxPolicyArr.length);
                this.f20104740474 = 1;
                return r6.Q(str, whiteboxPolicyArr2, this) == coroutine_suspended ? coroutine_suspended : MMEConstants.SUCCESS;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                int iM275041D041D041D = ((m275041D041D041D() + m274041D041D041D041D()) * m275041D041D041D()) % m272041D041D041D041D041D();
                m273041D041D041D041D();
                return MMEConstants.SUCCESS;
            }
            IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            int iM275041D041D041D2 = ((m275041D041D041D() + m274041D041D041D041D()) * m275041D041D041D()) % m272041D041D041D041D041D();
            m273041D041D041D041D();
            throw illegalStateException;
        }

        /* JADX INFO: renamed from: Ј0408ЈЈЈЈЈ, reason: contains not printable characters */
        public final Object m2760408(Continuation<? super String> continuation) {
            int iM275041D041D041D = m275041D041D041D();
            int iM274041D041D041D041D = (iM275041D041D041D * (m274041D041D041D041D() + iM275041D041D041D)) % m272041D041D041D041D041D();
            Object objInvokeSuspend = create(continuation).invokeSuspend(Unit.INSTANCE);
            int iM275041D041D041D2 = ((m275041D041D041D() + m274041D041D041D041D()) * m275041D041D041D()) % m272041D041D041D041D041D();
            m273041D041D041D041D();
            return objInvokeSuspend;
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MMEController$θθπππθπ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", "Lcom/inmobile/RootLog;"}, k = 3, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MMEController$getRootDetectionState$1", f = "MMEController.kt", i = {}, l = {802}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0038 extends SuspendLambda implements Function1<Continuation<? super RootLog>, Object> {

        /* JADX INFO: renamed from: Ч04270427ЧЧ04270427, reason: contains not printable characters */
        public int f2020427042704270427;

        /* JADX INFO: renamed from: Ч0427Ч0427Ч04270427, reason: contains not printable characters */
        public final /* synthetic */ boolean f2030427042704270427;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0038(boolean z, Continuation<? super C0038> continuation) {
            super(1, continuation);
            this.f2030427042704270427 = z;
        }

        /* JADX INFO: renamed from: К041A041AК041A041A041A, reason: contains not printable characters */
        public static int m277041A041A041A041A041A() {
            return 1;
        }

        /* JADX INFO: renamed from: К041AК041A041A041A041A, reason: contains not printable characters */
        public static int m278041A041A041A041A041A() {
            return 0;
        }

        /* JADX INFO: renamed from: КК041AК041A041A041A, reason: contains not printable characters */
        public static int m279041A041A041A041A() {
            return 61;
        }

        /* JADX INFO: renamed from: ККК041A041A041A041A, reason: contains not printable characters */
        public static int m280041A041A041A041A() {
            return 2;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            C0038 c0038 = MMEController.this.new C0038(this.f2030427042704270427, continuation);
            if (((m279041A041A041A041A() + m277041A041A041A041A041A()) * m279041A041A041A041A()) % m280041A041A041A041A() != m278041A041A041A041A041A()) {
                int iM279041A041A041A041A = m279041A041A041A041A();
                int iM277041A041A041A041A041A = (iM279041A041A041A041A * (m277041A041A041A041A041A() + iM279041A041A041A041A)) % m280041A041A041A041A();
            }
            return c0038;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM279041A041A041A041A = m279041A041A041A041A();
            int iM277041A041A041A041A041A = m277041A041A041A041A041A();
            int iM279041A041A041A041A2 = ((m279041A041A041A041A() + m277041A041A041A041A041A()) * m279041A041A041A041A()) % m280041A041A041A041A();
            m278041A041A041A041A041A();
            int iM279041A041A041A041A3 = ((iM279041A041A041A041A + iM277041A041A041A041A041A) * m279041A041A041A041A()) % m280041A041A041A041A();
            m278041A041A041A041A041A();
            return m28104000400040004000400((Continuation) obj);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f2020427042704270427;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ψψψψψψξ r4 = MMEController.access$getApiCore(MMEController.this);
                boolean z = this.f2030427042704270427;
                this.f2020427042704270427 = 1;
                Object objG = r4.G(z, this);
                return objG == coroutine_suspended ? coroutine_suspended : objG;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            int iM279041A041A041A041A = m279041A041A041A041A();
            int iM277041A041A041A041A041A = (iM279041A041A041A041A * (m277041A041A041A041A041A() + iM279041A041A041A041A)) % m280041A041A041A041A();
            int iM279041A041A041A041A2 = m279041A041A041A041A();
            int iM277041A041A041A041A041A2 = (iM279041A041A041A041A2 * (m277041A041A041A041A041A() + iM279041A041A041A041A2)) % m280041A041A041A041A();
            throw illegalStateException;
        }

        /* JADX INFO: renamed from: Ѐ040004000400Ѐ04000400, reason: contains not printable characters */
        public final Object m28104000400040004000400(Continuation<? super RootLog> continuation) {
            Object objInvokeSuspend = create(continuation).invokeSuspend(Unit.INSTANCE);
            int iM279041A041A041A041A = ((m279041A041A041A041A() + m277041A041A041A041A041A()) * m279041A041A041A041A()) % m280041A041A041A041A();
            m278041A041A041A041A041A();
            return objInvokeSuspend;
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MMEController$θπθθθππ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", MMEConstants.EMPTY}, k = 3, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MMEController$requestListVersion$1", f = "MMEController.kt", i = {}, l = {697}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0039 extends SuspendLambda implements Function1<Continuation<? super String>, Object> {

        /* JADX INFO: renamed from: ЧЧ04270427042704270427, reason: contains not printable characters */
        public final /* synthetic */ String f20604270427042704270427;

        /* JADX INFO: renamed from: ЧЧЧ0427042704270427, reason: contains not printable characters */
        public int f2070427042704270427;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0039(String str, Continuation<? super C0039> continuation) {
            super(1, continuation);
            this.f20604270427042704270427 = str;
        }

        /* JADX INFO: renamed from: Н041D041DН041DНН, reason: contains not printable characters */
        public static int m282041D041D041D() {
            return 2;
        }

        /* JADX INFO: renamed from: Н041DНН041DНН, reason: contains not printable characters */
        public static int m283041D041D() {
            return 0;
        }

        /* JADX INFO: renamed from: НН041DН041DНН, reason: contains not printable characters */
        public static int m284041D041D() {
            return 1;
        }

        /* JADX INFO: renamed from: НННН041DНН, reason: contains not printable characters */
        public static int m285041D() {
            return 65;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            C0039 c0039 = MMEController.this.new C0039(this.f20604270427042704270427, continuation);
            int iM285041D = m285041D();
            int iM284041D041D = (iM285041D * (m284041D041D() + iM285041D)) % m282041D041D041D();
            return c0039;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM285041D = ((m285041D() + m284041D041D()) * m285041D()) % m282041D041D041D();
            m283041D041D();
            int iM285041D2 = ((m285041D() + m284041D041D()) * m285041D()) % m282041D041D041D();
            m283041D041D();
            return m2860400040004000400((Continuation) obj);
        }

        public final Object invokeSuspend(Object obj) throws InMobileFailedException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f2070427042704270427;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                int iM285041D = ((m285041D() + m284041D041D()) * m285041D()) % m282041D041D041D();
                m283041D041D();
                ψψψψψψξ r4 = MMEController.access$getApiCore(MMEController.this);
                String str = this.f20604270427042704270427;
                this.f2070427042704270427 = 1;
                obj = r4.j(str, this);
                int iM285041D2 = ((m285041D() + m284041D041D()) * m285041D()) % m282041D041D041D();
                m283041D041D();
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            String str2 = (String) obj;
            if (str2 != null) {
                return str2;
            }
            throw new InMobileFailedException(MMEConstants.MISSING_SIGFILE, "Could not find a valid sigfile");
        }

        /* JADX INFO: renamed from: ЀЀ0400Ѐ040004000400, reason: contains not printable characters */
        public final Object m2860400040004000400(Continuation<? super String> continuation) {
            C0039 c0039Create = create(continuation);
            Unit unit = Unit.INSTANCE;
            int iM285041D = m285041D();
            int iM285041D2 = m285041D();
            int iM284041D041D = (iM285041D2 * (m284041D041D() + iM285041D2)) % m282041D041D041D();
            int iM284041D041D2 = ((iM285041D + m284041D041D()) * m285041D()) % m282041D041D041D();
            m283041D041D();
            return c0039Create.invokeSuspend(unit);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MMEController$θπθθπθπ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\u0010\u0000\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", MMEConstants.EMPTY, MMEConstants.EMPTY, MMEConstants.EMPTY}, k = 3, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MMEController$doInitiate$1", f = "MMEController.kt", i = {}, l = {1275}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0040 extends SuspendLambda implements Function1<Continuation<? super Map<String, ?>>, Object> {

        /* JADX INFO: renamed from: Ч042704270427Ч0427Ч, reason: contains not printable characters */
        public final /* synthetic */ MMEController f2080427042704270427;

        /* JADX INFO: renamed from: Ч04270427Ч04270427Ч, reason: contains not printable characters */
        public final /* synthetic */ String f2090427042704270427;

        /* JADX INFO: renamed from: Ч0427Ч042704270427Ч, reason: contains not printable characters */
        public final /* synthetic */ String f2100427042704270427;

        /* JADX INFO: renamed from: Ч0427Ч0427Ч0427Ч, reason: contains not printable characters */
        public int f211042704270427;

        /* JADX INFO: renamed from: Ч0427ЧЧ04270427Ч, reason: contains not printable characters */
        public final /* synthetic */ byte[] f212042704270427;

        /* JADX INFO: renamed from: ЧЧ0427042704270427Ч, reason: contains not printable characters */
        public final /* synthetic */ String f2130427042704270427;

        /* JADX INFO: renamed from: ЧЧ04270427Ч0427Ч, reason: contains not printable characters */
        public final /* synthetic */ Application f214042704270427;

        /* JADX INFO: renamed from: ЧЧ0427Ч04270427Ч, reason: contains not printable characters */
        public final /* synthetic */ String f215042704270427;

        /* JADX INFO: renamed from: ЧЧЧ042704270427Ч, reason: contains not printable characters */
        public final /* synthetic */ Map<String, String> f216042704270427;

        /* JADX INFO: renamed from: ЧЧЧЧ04270427Ч, reason: contains not printable characters */
        public final /* synthetic */ String f21704270427;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0040(Application application, MMEController mMEController, String str, byte[] bArr, String str2, String str3, Map<String, String> map, String str4, String str5, Continuation<? super C0040> continuation) {
            super(1, continuation);
            this.f214042704270427 = application;
            this.f2080427042704270427 = mMEController;
            this.f21704270427 = str;
            this.f212042704270427 = bArr;
            this.f215042704270427 = str2;
            this.f2090427042704270427 = str3;
            this.f216042704270427 = map;
            this.f2100427042704270427 = str4;
            this.f2130427042704270427 = str5;
        }

        /* JADX INFO: renamed from: К041A041A041AКК041A, reason: contains not printable characters */
        public static int m287041A041A041A041A() {
            return 0;
        }

        /* JADX INFO: renamed from: К041AКК041AК041A, reason: contains not printable characters */
        public static int m288041A041A041A() {
            return 2;
        }

        /* JADX INFO: renamed from: КК041A041AКК041A, reason: contains not printable characters */
        public static int m289041A041A041A() {
            return 19;
        }

        /* JADX INFO: renamed from: КККК041AК041A, reason: contains not printable characters */
        public static int m290041A041A() {
            return 1;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            C0040 c0040 = new C0040(this.f214042704270427, this.f2080427042704270427, this.f21704270427, this.f212042704270427, this.f215042704270427, this.f2090427042704270427, this.f216042704270427, this.f2100427042704270427, this.f2130427042704270427, continuation);
            int iM289041A041A041A = ((m289041A041A041A() + m290041A041A()) * m289041A041A041A()) % m288041A041A041A();
            int iM289041A041A041A2 = ((m289041A041A041A() + m290041A041A()) * m289041A041A041A()) % m288041A041A041A();
            m287041A041A041A041A();
            m287041A041A041A041A();
            return c0040;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM289041A041A041A = m289041A041A041A();
            int iM289041A041A041A2 = ((m289041A041A041A() + m290041A041A()) * m289041A041A041A()) % m288041A041A041A();
            m287041A041A041A041A();
            int iM290041A041A = (iM289041A041A041A * (m290041A041A() + iM289041A041A041A)) % m288041A041A041A();
            return m291040004000400((Continuation) obj);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f211042704270427;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                int iM289041A041A041A = ((m289041A041A041A() + m290041A041A()) * m289041A041A041A()) % m288041A041A041A();
                m287041A041A041A041A();
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
            rrdmyaixwdidvtq.p0.h(this.f214042704270427);
            αίαίίίί r3 = MMEController.access$getDelegate(this.f2080427042704270427);
            String str = this.f21704270427;
            byte[] bArr = this.f212042704270427;
            String str2 = this.f215042704270427;
            String str3 = this.f2090427042704270427;
            Map<String, String> map = this.f216042704270427;
            String str4 = this.f2100427042704270427;
            String str5 = this.f2130427042704270427;
            this.f211042704270427 = 1;
            Object objK = r3.k(str, bArr, str2, str3, map, str4, str5, this);
            int iM289041A041A041A2 = m289041A041A041A();
            int iM290041A041A = (iM289041A041A041A2 * (m290041A041A() + iM289041A041A041A2)) % m288041A041A041A();
            return objK == coroutine_suspended ? coroutine_suspended : objK;
        }

        /* JADX INFO: renamed from: ЀЀ0400ЀЀ04000400, reason: contains not printable characters */
        public final Object m291040004000400(Continuation<? super Map<String, ?>> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MMEController$θπθπθθπ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", MMEConstants.EMPTY}, k = 3, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MMEController$authenticate$1", f = "MMEController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0041 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: Ч0427Ч04270427ЧЧ, reason: contains not printable characters */
        public final /* synthetic */ f.d f219042704270427;

        /* JADX INFO: renamed from: ЧЧ042704270427ЧЧ, reason: contains not printable characters */
        public final /* synthetic */ f.a f220042704270427;

        /* JADX INFO: renamed from: ЧЧ0427Ч0427ЧЧ, reason: contains not printable characters */
        public int f22104270427;

        /* JADX INFO: renamed from: ЧЧЧ04270427ЧЧ, reason: contains not printable characters */
        public final /* synthetic */ r f22204270427;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0041(r rVar, f.d dVar, f.a aVar, Continuation<? super C0041> continuation) {
            super(1, continuation);
            this.f22204270427 = rVar;
            this.f219042704270427 = dVar;
            this.f220042704270427 = aVar;
        }

        /* JADX INFO: renamed from: К041A041A041AК041AК, reason: contains not printable characters */
        public static int m292041A041A041A041A() {
            return 0;
        }

        /* JADX INFO: renamed from: К041AКК041A041AК, reason: contains not printable characters */
        public static int m293041A041A041A() {
            return 2;
        }

        /* JADX INFO: renamed from: КК041A041AК041AК, reason: contains not printable characters */
        public static int m294041A041A041A() {
            return 36;
        }

        /* JADX INFO: renamed from: КККК041A041AК, reason: contains not printable characters */
        public static int m295041A041A() {
            return 1;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            C0041 c0041 = MMEController.this.new C0041(this.f22204270427, this.f219042704270427, this.f220042704270427, continuation);
            int iM294041A041A041A = ((m294041A041A041A() + m295041A041A()) * m294041A041A041A()) % m293041A041A041A();
            m292041A041A041A041A();
            return c0041;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM294041A041A041A = m294041A041A041A();
            if ((iM294041A041A041A * (m295041A041A() + iM294041A041A041A)) % m293041A041A041A() != 0) {
                int iM294041A041A041A2 = m294041A041A041A();
                int iM295041A041A = (iM294041A041A041A2 * (m295041A041A() + iM294041A041A041A2)) % m293041A041A041A();
            }
            return m2960400040004000400((Continuation) obj);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f22104270427 != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ψψψψψψξ r6 = MMEController.access$getApiCore(MMEController.this);
            r rVar = this.f22204270427;
            int iM294041A041A041A = (m294041A041A041A() + m295041A041A()) * m294041A041A041A();
            int iM293041A041A041A = m293041A041A041A();
            int iM294041A041A041A2 = ((m294041A041A041A() + m295041A041A()) * m294041A041A041A()) % m293041A041A041A();
            m292041A041A041A041A();
            int i = iM294041A041A041A % iM293041A041A041A;
            m292041A041A041A041A();
            r6.s(rVar, this.f219042704270427, this.f220042704270427);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: ЀЀ040004000400Ѐ0400, reason: contains not printable characters */
        public final Object m2960400040004000400(Continuation<? super Unit> continuation) {
            C0041 c0041Create = create(continuation);
            Unit unit = Unit.INSTANCE;
            int iM294041A041A041A = ((m294041A041A041A() + m295041A041A()) * m294041A041A041A()) % m293041A041A041A();
            m292041A041A041A041A();
            return c0041Create.invokeSuspend(unit);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MMEController$θπθπθππ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", MMEConstants.EMPTY}, k = 3, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MMEController$whiteBoxCreateItem$1", f = "MMEController.kt", i = {}, l = {862}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0042 extends SuspendLambda implements Function1<Continuation<? super String>, Object> {

        /* JADX INFO: renamed from: Ѵ0474047404740474ѴѴ, reason: contains not printable characters */
        public int f2230474047404740474;

        /* JADX INFO: renamed from: Ѵ04740474ѴѴ0474Ѵ, reason: contains not printable characters */
        public final /* synthetic */ WhiteboxPolicy[] f224047404740474;

        /* JADX INFO: renamed from: Ѵ0474ѴѴѴ0474Ѵ, reason: contains not printable characters */
        public final /* synthetic */ String f22504740474;

        /* JADX INFO: renamed from: ѴѴ0474ѴѴ0474Ѵ, reason: contains not printable characters */
        public final /* synthetic */ byte[] f22604740474;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0042(String str, byte[] bArr, WhiteboxPolicy[] whiteboxPolicyArr, Continuation<? super C0042> continuation) {
            super(1, continuation);
            this.f22504740474 = str;
            this.f22604740474 = bArr;
            this.f224047404740474 = whiteboxPolicyArr;
        }

        /* JADX INFO: renamed from: Н041D041DН041D041DН, reason: contains not printable characters */
        public static int m297041D041D041D041D() {
            return 2;
        }

        /* JADX INFO: renamed from: Н041DНН041D041DН, reason: contains not printable characters */
        public static int m298041D041D041D() {
            return 0;
        }

        /* JADX INFO: renamed from: НН041DН041D041DН, reason: contains not printable characters */
        public static int m299041D041D041D() {
            return 1;
        }

        /* JADX INFO: renamed from: НННН041D041DН, reason: contains not printable characters */
        public static int m300041D041D() {
            return 37;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            C0042 c0042 = MMEController.this.new C0042(this.f22504740474, this.f22604740474, this.f224047404740474, continuation);
            int iM300041D041D = m300041D041D();
            int iM299041D041D041D = (iM300041D041D * (m299041D041D041D() + iM300041D041D)) % m297041D041D041D041D();
            int iM300041D041D2 = ((m300041D041D() + m299041D041D041D()) * m300041D041D()) % m297041D041D041D041D();
            m298041D041D041D();
            return c0042;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM300041D041D = ((m300041D041D() + m299041D041D041D()) * m300041D041D()) % m297041D041D041D041D();
            m298041D041D041D();
            int iM300041D041D2 = ((m300041D041D() + m299041D041D041D()) * m300041D041D()) % m297041D041D041D041D();
            m298041D041D041D();
            return m30104000400040004000400((Continuation) obj);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f2230474047404740474;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return MMEConstants.STORAGE_TYPE_SSE;
            }
            ResultKt.throwOnFailure(obj);
            int iM300041D041D = ((m300041D041D() + m299041D041D041D()) * m300041D041D()) % m297041D041D041D041D();
            m298041D041D041D();
            ψψψψψψξ r7 = MMEController.access$getApiCore(MMEController.this);
            String str = this.f22504740474;
            byte[] bArr = this.f22604740474;
            WhiteboxPolicy[] whiteboxPolicyArr = this.f224047404740474;
            WhiteboxPolicy[] whiteboxPolicyArr2 = (WhiteboxPolicy[]) Arrays.copyOf(whiteboxPolicyArr, whiteboxPolicyArr.length);
            this.f2230474047404740474 = 1;
            return r7.M(str, bArr, whiteboxPolicyArr2, this) == coroutine_suspended ? coroutine_suspended : MMEConstants.STORAGE_TYPE_SSE;
        }

        /* JADX INFO: renamed from: ЀЀ04000400040004000400, reason: contains not printable characters */
        public final Object m30104000400040004000400(Continuation<? super String> continuation) {
            C0042 c0042Create = create(continuation);
            Unit unit = Unit.INSTANCE;
            if (((m300041D041D() + m299041D041D041D()) * m300041D041D()) % m297041D041D041D041D() != m298041D041D041D()) {
                int iM300041D041D = ((m300041D041D() + m299041D041D041D()) * m300041D041D()) % m297041D041D041D041D();
                m298041D041D041D();
            }
            return c0042Create.invokeSuspend(unit);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MMEController$θπθππθπ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", "Lcom/inmobile/MalwareLog;"}, k = 3, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MMEController$getMalwareDetectionState$1", f = "MMEController.kt", i = {}, l = {838}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0043 extends SuspendLambda implements Function1<Continuation<? super MalwareLog>, Object> {

        /* JADX INFO: renamed from: Ч0427ЧЧЧ04270427, reason: contains not printable characters */
        public int f228042704270427;

        public C0043(Continuation<? super C0043> continuation) {
            super(1, continuation);
        }

        /* JADX INFO: renamed from: К041A041A041AК041A041A, reason: contains not printable characters */
        public static int m302041A041A041A041A041A() {
            return 0;
        }

        /* JADX INFO: renamed from: К041AКК041A041A041A, reason: contains not printable characters */
        public static int m303041A041A041A041A() {
            return 2;
        }

        /* JADX INFO: renamed from: КК041A041AК041A041A, reason: contains not printable characters */
        public static int m304041A041A041A041A() {
            return 52;
        }

        /* JADX INFO: renamed from: КККК041A041A041A, reason: contains not printable characters */
        public static int m305041A041A041A() {
            return 1;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            C0043 c0043 = MMEController.this.new C0043(continuation);
            int iM304041A041A041A041A = ((m304041A041A041A041A() + m305041A041A041A()) * m304041A041A041A041A()) % m303041A041A041A041A();
            m302041A041A041A041A041A();
            return c0043;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM304041A041A041A041A = ((m304041A041A041A041A() + m305041A041A041A()) * m304041A041A041A041A()) % m303041A041A041A041A();
            m302041A041A041A041A041A();
            return m3060400040004000400((Continuation) obj);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f228042704270427;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                int iM304041A041A041A041A = ((m304041A041A041A041A() + m305041A041A041A()) * m304041A041A041A041A()) % m303041A041A041A041A();
                m302041A041A041A041A041A();
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            MMEController mMEController = MMEController.this;
            int iM304041A041A041A041A2 = ((m304041A041A041A041A() + m305041A041A041A()) * m304041A041A041A041A()) % m303041A041A041A041A();
            m302041A041A041A041A041A();
            ψψψψψψξ r5 = MMEController.access$getApiCore(mMEController);
            this.f228042704270427 = 1;
            Object objB = r5.b(this);
            return objB == coroutine_suspended ? coroutine_suspended : objB;
        }

        /* JADX INFO: renamed from: ЀЀ04000400Ѐ04000400, reason: contains not printable characters */
        public final Object m3060400040004000400(Continuation<? super MalwareLog> continuation) {
            int iM304041A041A041A041A = m304041A041A041A041A();
            int iM305041A041A041A = (iM304041A041A041A041A * (m305041A041A041A() + iM304041A041A041A041A)) % m303041A041A041A041A();
            int iM304041A041A041A041A2 = m304041A041A041A041A();
            int iM305041A041A041A2 = (iM304041A041A041A041A2 * (m305041A041A041A() + iM304041A041A041A041A2)) % m303041A041A041A041A();
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MMEController$θππθθππ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010$\u0010\u0000\u001aD\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00040\u0004\u0018\u0001 \u0003* \u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00050\u0001H\u008a@"}, d2 = {"<anonymous>", MMEConstants.EMPTY, MMEConstants.EMPTY, "kotlin.jvm.PlatformType", MMEConstants.EMPTY, MMEConstants.EMPTY}, k = 3, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MMEController$unregister$1", f = "MMEController.kt", i = {}, l = {243}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0044 extends SuspendLambda implements Function1<Continuation<? super Map<String, Object>>, Object> {

        /* JADX INFO: renamed from: ѴѴ0474Ѵ0474ѴѴ, reason: contains not printable characters */
        public final /* synthetic */ String f23104740474;

        /* JADX INFO: renamed from: ѴѴѴѴ0474ѴѴ, reason: contains not printable characters */
        public int f2320474;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0044(String str, Continuation<? super C0044> continuation) {
            super(1, continuation);
            this.f23104740474 = str;
        }

        /* JADX INFO: renamed from: Н041D041DНН041DН, reason: contains not printable characters */
        public static int m307041D041D041D() {
            return 0;
        }

        /* JADX INFO: renamed from: Н041DННН041DН, reason: contains not printable characters */
        public static int m308041D041D() {
            return 1;
        }

        /* JADX INFO: renamed from: НН041DНН041DН, reason: contains not printable characters */
        public static int m309041D041D() {
            return 2;
        }

        /* JADX INFO: renamed from: ННННН041DН, reason: contains not printable characters */
        public static int m310041D() {
            return 74;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            if (((m310041D() + m308041D041D()) * m310041D()) % m309041D041D() != m307041D041D041D()) {
                int iM310041D = m310041D();
                int iM308041D041D = (iM310041D * (m308041D041D() + iM310041D)) % m309041D041D();
            }
            return MMEController.this.new C0044(this.f23104740474, continuation);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            if (((m310041D() + m308041D041D()) * m310041D()) % m309041D041D() != m307041D041D041D()) {
                int iM310041D = m310041D();
                int iM308041D041D = (iM310041D * (m308041D041D() + iM310041D)) % m309041D041D();
            }
            return m3110400040004000400((Continuation) obj);
        }

        public final Object invokeSuspend(Object obj) {
            int iM310041D = m310041D();
            int iM308041D041D = (iM310041D * (m308041D041D() + iM310041D)) % m309041D041D();
            int iM310041D2 = ((m310041D() + m308041D041D()) * m310041D()) % m309041D041D();
            m307041D041D041D();
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f2320474;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                αίαίίίί r4 = MMEController.access$getDelegate(MMEController.this);
                String str = this.f23104740474;
                this.f2320474 = 1;
                if (r4.g(str, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return MapsKt.emptyMap();
        }

        /* JADX INFO: renamed from: ЀЀЀ0400040004000400, reason: contains not printable characters */
        public final Object m3110400040004000400(Continuation<? super Map<String, Object>> continuation) {
            C0044 c0044Create = create(continuation);
            Unit unit = Unit.INSTANCE;
            if (((m310041D() + m308041D041D()) * m310041D()) % m309041D041D() != m307041D041D041D()) {
                int iM310041D = ((m310041D() + m308041D041D()) * m310041D()) % m309041D041D();
                m307041D041D041D();
            }
            return c0044Create.invokeSuspend(unit);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MMEController$θππθπθπ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010$\u0010\u0000\u001aD\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00040\u0004\u0018\u0001 \u0003* \u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00050\u0001H\u008a@"}, d2 = {"<anonymous>", MMEConstants.EMPTY, MMEConstants.EMPTY, "kotlin.jvm.PlatformType", MMEConstants.EMPTY, MMEConstants.EMPTY}, k = 3, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MMEController$doSendLogs$1", f = "MMEController.kt", i = {}, l = {508}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0045 extends SuspendLambda implements Function1<Continuation<? super Map<String, Object>>, Object> {

        /* JADX INFO: renamed from: Ч042704270427ЧЧ0427, reason: contains not printable characters */
        public final /* synthetic */ String f2330427042704270427;

        /* JADX INFO: renamed from: Ч04270427Ч0427Ч0427, reason: contains not printable characters */
        public final /* synthetic */ String f2340427042704270427;

        /* JADX INFO: renamed from: Ч0427Ч04270427Ч0427, reason: contains not printable characters */
        public final /* synthetic */ MMEConstants.MLEventType f2350427042704270427;

        /* JADX INFO: renamed from: Ч0427ЧЧ0427Ч0427, reason: contains not printable characters */
        public final /* synthetic */ List<String> f236042704270427;

        /* JADX INFO: renamed from: ЧЧ04270427ЧЧ0427, reason: contains not printable characters */
        public int f237042704270427;

        /* JADX INFO: renamed from: ЧЧ0427Ч0427Ч0427, reason: contains not printable characters */
        public final /* synthetic */ Map<String, String> f238042704270427;

        /* JADX INFO: renamed from: ЧЧЧ04270427Ч0427, reason: contains not printable characters */
        public final /* synthetic */ Map<MMEConstants.DISCLOSURES, Boolean> f239042704270427;

        /* JADX INFO: renamed from: ЧЧЧЧ0427Ч0427, reason: contains not printable characters */
        public final /* synthetic */ MMEController f24004270427;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0045(String str, MMEController mMEController, List<String> list, Map<String, String> map, String str2, Map<MMEConstants.DISCLOSURES, Boolean> map2, MMEConstants.MLEventType mLEventType, Continuation<? super C0045> continuation) {
            super(1, continuation);
            this.f2330427042704270427 = str;
            this.f24004270427 = mMEController;
            this.f236042704270427 = list;
            this.f238042704270427 = map;
            this.f2340427042704270427 = str2;
            this.f239042704270427 = map2;
            this.f2350427042704270427 = mLEventType;
        }

        /* JADX INFO: renamed from: К041A041A041A041AК041A, reason: contains not printable characters */
        public static int m312041A041A041A041A041A() {
            return 1;
        }

        /* JADX INFO: renamed from: К041AККК041A041A, reason: contains not printable characters */
        public static int m313041A041A041A() {
            return 0;
        }

        /* JADX INFO: renamed from: КК041A041A041AК041A, reason: contains not printable characters */
        public static int m314041A041A041A041A() {
            return 76;
        }

        /* JADX INFO: renamed from: ККККК041A041A, reason: contains not printable characters */
        public static int m315041A041A() {
            return 2;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            C0045 c0045 = new C0045(this.f2330427042704270427, this.f24004270427, this.f236042704270427, this.f238042704270427, this.f2340427042704270427, this.f239042704270427, this.f2350427042704270427, continuation);
            int iM314041A041A041A041A = m314041A041A041A041A();
            if ((iM314041A041A041A041A * (m312041A041A041A041A041A() + iM314041A041A041A041A)) % m315041A041A() != 0) {
                int iM314041A041A041A041A2 = m314041A041A041A041A();
                int iM312041A041A041A041A041A = (iM314041A041A041A041A2 * (m312041A041A041A041A041A() + iM314041A041A041A041A2)) % m315041A041A();
            }
            return c0045;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            if (((m314041A041A041A041A() + m312041A041A041A041A041A()) * m314041A041A041A041A()) % m315041A041A() != m313041A041A041A()) {
                int iM314041A041A041A041A = ((m314041A041A041A041A() + m312041A041A041A041A041A()) * m314041A041A041A041A()) % m315041A041A();
                m313041A041A041A();
            }
            return m316040004000400((Continuation) obj);
        }

        public final Object invokeSuspend(Object obj) throws InvalidParameterException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f237042704270427;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            String str = this.f2330427042704270427;
            if (str == null || str.length() == 0) {
                throw new InvalidParameterException(MMEConstants.MISSING_PARAMETER_SERVER_URL, "ServerURL parameter is null or empty");
            }
            if (i0.e() != null) {
                synchronized (MMEController.INSTANCE.getLockUba$sse_stNormalRelease()) {
                    try {
                        Uba ubaE = i0.e();
                        if (ubaE != null) {
                            ubaE.upload();
                            Unit unit = Unit.INSTANCE;
                        }
                    } catch (Exception unused) {
                        Unit unit2 = Unit.INSTANCE;
                    }
                }
            }
            αίαίίίί r3 = MMEController.access$getDelegate(this.f24004270427);
            List<String> listEmptyList = this.f236042704270427;
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            Map<String, String> map = this.f238042704270427;
            String str2 = this.f2340427042704270427;
            String str3 = this.f2330427042704270427;
            Map<MMEConstants.DISCLOSURES, Boolean> map2 = this.f239042704270427;
            MMEConstants.MLEventType mLEventType = this.f2350427042704270427;
            this.f237042704270427 = 1;
            Object objM = r3.m(listEmptyList, map, str2, str3, map2, mLEventType, this);
            return objM == coroutine_suspended ? coroutine_suspended : objM;
        }

        /* JADX INFO: renamed from: ЀЀЀ0400Ѐ04000400, reason: contains not printable characters */
        public final Object m316040004000400(Continuation<? super Map<String, Object>> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MMEController$θπππθθπ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/inmobile/sse/MMECommon;", "invoke"}, k = 3, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
    public static final class C0046 extends Lambda implements Function0<αίαίίίί> {

        /* JADX INFO: renamed from: ЧЧЧЧЧ0427Ч, reason: contains not printable characters */
        public static final C0046 f2410427;

        static {
            if (((m319041A041A041A041A() + m320041A()) * m319041A041A041A041A()) % m318041A041A() != m317041A041A041A041A041A()) {
                int iM319041A041A041A041A = ((m319041A041A041A041A() + m320041A()) * m319041A041A041A041A()) % m318041A041A();
                m317041A041A041A041A041A();
            }
            f2410427 = new C0046();
        }

        public C0046() {
            super(0);
        }

        /* JADX INFO: renamed from: К041A041A041A041A041AК, reason: contains not printable characters */
        public static int m317041A041A041A041A041A() {
            return 0;
        }

        /* JADX INFO: renamed from: К041AКККК041A, reason: contains not printable characters */
        public static int m318041A041A() {
            return 2;
        }

        /* JADX INFO: renamed from: КК041A041A041A041AК, reason: contains not printable characters */
        public static int m319041A041A041A041A() {
            return 62;
        }

        /* JADX INFO: renamed from: КККККК041A, reason: contains not printable characters */
        public static int m320041A() {
            return 1;
        }

        /* JADX INFO: renamed from: ЀЀЀЀЀ04000400, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public final αίαίίίί invoke() {
            n0.d dVar = n0.u;
            if (((m319041A041A041A041A() + m320041A()) * m319041A041A041A041A()) % m318041A041A() != m317041A041A041A041A041A()) {
                int iM319041A041A041A041A = ((m319041A041A041A041A() + m320041A()) * m319041A041A041A041A()) % m318041A041A();
                m317041A041A041A041A041A();
            }
            return dVar.a().m();
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MMEController$θπππθππ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", MMEConstants.EMPTY}, k = 3, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MMEController$whiteBoxReadItem$1", f = "MMEController.kt", i = {}, l = {886}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0047 extends SuspendLambda implements Function1<Continuation<? super byte[]>, Object> {

        /* JADX INFO: renamed from: Ѵ04740474Ѵ04740474Ѵ, reason: contains not printable characters */
        public final /* synthetic */ WhiteboxPolicy[] f2420474047404740474;

        /* JADX INFO: renamed from: ѴѴ0474Ѵ04740474Ѵ, reason: contains not printable characters */
        public final /* synthetic */ String f244047404740474;

        /* JADX INFO: renamed from: ѴѴѴѴ04740474Ѵ, reason: contains not printable characters */
        public int f24504740474;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0047(String str, WhiteboxPolicy[] whiteboxPolicyArr, Continuation<? super C0047> continuation) {
            super(1, continuation);
            this.f244047404740474 = str;
            this.f2420474047404740474 = whiteboxPolicyArr;
        }

        /* JADX INFO: renamed from: Н041D041DННН041D, reason: contains not printable characters */
        public static int m322041D041D041D() {
            return 0;
        }

        /* JADX INFO: renamed from: Н041DНННН041D, reason: contains not printable characters */
        public static int m323041D041D() {
            return 1;
        }

        /* JADX INFO: renamed from: НН041DННН041D, reason: contains not printable characters */
        public static int m324041D041D() {
            return 2;
        }

        /* JADX INFO: renamed from: НННННН041D, reason: contains not printable characters */
        public static int m325041D() {
            return 73;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            C0047 c0047 = MMEController.this.new C0047(this.f244047404740474, this.f2420474047404740474, continuation);
            int iM325041D = m325041D();
            int iM323041D041D = (iM325041D * (m323041D041D() + iM325041D)) % m324041D041D();
            return c0047;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM325041D = m325041D();
            int iM323041D041D = (iM325041D * (m323041D041D() + iM325041D)) % m324041D041D();
            Object objM3260408 = m3260408((Continuation) obj);
            int iM325041D2 = m325041D();
            int iM323041D041D2 = (iM325041D2 * (m323041D041D() + iM325041D2)) % m324041D041D();
            return objM3260408;
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f24504740474;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                int iM325041D = m325041D();
                int iM323041D041D = (iM325041D * (m323041D041D() + iM325041D)) % m324041D041D();
                int iM325041D2 = m325041D();
                int iM323041D041D2 = (iM325041D2 * (m323041D041D() + iM325041D2)) % m324041D041D();
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            ψψψψψψξ r6 = MMEController.access$getApiCore(MMEController.this);
            String str = this.f244047404740474;
            WhiteboxPolicy[] whiteboxPolicyArr = this.f2420474047404740474;
            WhiteboxPolicy[] whiteboxPolicyArr2 = (WhiteboxPolicy[]) Arrays.copyOf(whiteboxPolicyArr, whiteboxPolicyArr.length);
            this.f24504740474 = 1;
            Object objN = r6.N(str, whiteboxPolicyArr2, this);
            return objN == coroutine_suspended ? coroutine_suspended : objN;
        }

        /* JADX INFO: renamed from: ЈЈ0408ЈЈЈЈ, reason: contains not printable characters */
        public final Object m3260408(Continuation<? super byte[]> continuation) {
            C0047 c0047Create = create(continuation);
            int iM325041D = ((m325041D() + m323041D041D()) * m325041D()) % m324041D041D();
            int iM325041D2 = ((m325041D() + m323041D041D()) * m325041D()) % m324041D041D();
            m322041D041D041D();
            m322041D041D041D();
            return c0047Create.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MMEController$θππππθπ, reason: from Kotlin metadata */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", MMEConstants.EMPTY, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {1, 8, InMobileRootLogCallback.f2004420442})
    @DebugMetadata(c = "com.inmobile.MMEController$getUbaInstanceInternal$1$1", f = "MMEController.kt", i = {}, l = {InMobileRootLogCallback.f1904420442}, m = "invokeSuspend", n = {}, s = {})
    public static final class p0 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: ЧЧ04270427Ч04270427, reason: contains not printable characters */
        public int f2460427042704270427;

        public p0(Continuation<? super p0> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: КК041A041A041A041A041A, reason: contains not printable characters */
        public static int m327041A041A041A041A041A() {
            return 56;
        }

        /* JADX INFO: renamed from: Н041D041DНННН, reason: contains not printable characters */
        public static int m328041D041D() {
            return 2;
        }

        /* JADX INFO: renamed from: Н041DННННН, reason: contains not printable characters */
        public static int m329041D() {
            return 0;
        }

        /* JADX INFO: renamed from: НН041DНННН, reason: contains not printable characters */
        public static int m330041D() {
            return 1;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            int iM327041A041A041A041A041A = ((m327041A041A041A041A041A() + m330041D()) * m327041A041A041A041A041A()) % m328041D041D();
            m329041D();
            p0 p0Var = new p0(continuation);
            int iM327041A041A041A041A041A2 = m327041A041A041A041A041A();
            int iM330041D = (iM327041A041A041A041A041A2 * (m330041D() + iM327041A041A041A041A041A2)) % m328041D041D();
            return p0Var;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            Object objM331040004000400 = m331040004000400((kotlinx.coroutines.p0) obj, (Continuation) obj2);
            int iM327041A041A041A041A041A = m327041A041A041A041A041A();
            if ((iM327041A041A041A041A041A * (m330041D() + iM327041A041A041A041A041A)) % m328041D041D() != 0) {
                int iM327041A041A041A041A041A2 = m327041A041A041A041A041A();
                int iM330041D = (iM327041A041A041A041A041A2 * (m330041D() + iM327041A041A041A041A041A2)) % m328041D041D();
            }
            return objM331040004000400;
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f2460427042704270427;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                q0 q0Var = q0.a;
                this.f2460427042704270427 = 1;
                if (q0Var.b("a_apiStatsMMEControllerGetUbaInstance", this) == coroutine_suspended) {
                    int iM327041A041A041A041A041A = m327041A041A041A041A041A();
                    int iM330041D = (iM327041A041A041A041A041A * (m330041D() + iM327041A041A041A041A041A)) % m328041D041D();
                    int iM327041A041A041A041A041A2 = ((m327041A041A041A041A041A() + m330041D()) * m327041A041A041A041A041A()) % m328041D041D();
                    m329041D();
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

        /* JADX INFO: renamed from: ЀЀЀЀ040004000400, reason: contains not printable characters */
        public final Object m331040004000400(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            int iM327041A041A041A041A041A = ((m327041A041A041A041A041A() + m330041D()) * m327041A041A041A041A041A()) % m328041D041D();
            m329041D();
            int iM327041A041A041A041A041A2 = ((m327041A041A041A041A041A() + m330041D()) * m327041A041A041A041A041A()) % m328041D041D();
            m329041D();
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    static {
        int i = f1560476047604760476;
        if (((f15504760476047604760476 + i) * i) % f154041A != f153041A041A) {
            f1560476047604760476 = m215041A();
            f153041A041A = 16;
        }
        Object obj = new Object();
        int i2 = f1560476047604760476;
        if ((i2 * (f15504760476047604760476 + i2)) % f154041A != 0) {
            f1560476047604760476 = m215041A();
            f153041A041A = m215041A();
        }
        lockUba = obj;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MMEController() {
        kotlinx.coroutines.p0 p0Var = null;
        this(p0Var, 1, p0Var);
    }

    public static final /* synthetic */ ψψψψψψξ access$getApiCore(MMEController mMEController) {
        ψψψψψψξ apiCore = mMEController.getApiCore();
        int i = f1560476047604760476;
        int iM216041A = i * (m216041A() + i);
        int iM214041A041A = m214041A041A();
        int i2 = f1560476047604760476;
        if ((i2 * (f15504760476047604760476 + i2)) % f154041A != 0) {
            f1560476047604760476 = m215041A();
            f153041A041A = 97;
        }
        if (iM216041A % iM214041A041A != 0) {
            f1560476047604760476 = m215041A();
            f153041A041A = 40;
        }
        return apiCore;
    }

    public static final /* synthetic */ αίαίίίί access$getDelegate(MMEController mMEController) {
        if (((m215041A() + f15504760476047604760476) * m215041A()) % f154041A != m21704760476047604760476()) {
            int i = f1560476047604760476;
            if ((i * (f15504760476047604760476 + i)) % f154041A != 0) {
                f1560476047604760476 = m215041A();
                f153041A041A = m215041A();
            }
            f1560476047604760476 = m215041A();
            f153041A041A = 38;
        }
        return mMEController.getDelegate();
    }

    public static final /* synthetic */ Object access$getLockUba$cp() {
        int i = f1560476047604760476;
        if ((i * (f15504760476047604760476 + i)) % f154041A != 0) {
            f1560476047604760476 = m215041A();
            f153041A041A = m215041A();
        }
        Object obj = lockUba;
        int i2 = f1560476047604760476;
        if (((f15504760476047604760476 + i2) * i2) % m214041A041A() != f153041A041A) {
            f1560476047604760476 = m215041A();
            f153041A041A = m215041A();
        }
        return obj;
    }

    private final void doGetPendingMessagesFromServer(String uID, String serverURL, InMobileCallback<List<InAuthenticateMessage>> callback) {
        kotlinx.coroutines.p0 p0Var = this.scope;
        int i = f1560476047604760476;
        if ((i * (f15504760476047604760476 + i)) % f154041A != 0) {
            f1560476047604760476 = 70;
            f153041A041A = m215041A();
        }
        C0029 c0029 = new C0029(uID, serverURL, null);
        int i2 = f1560476047604760476;
        if ((i2 * (f15504760476047604760476 + i2)) % m214041A041A() != 0) {
            f1560476047604760476 = m215041A();
            f153041A041A = m215041A();
        }
        rrdmyaixwdidvtq.p0.i(p0Var, "3008", "MMEController:getPendingMessagesFromServer:", callback, c0029);
    }

    public static /* synthetic */ void doGetPendingMessagesFromServer$default(MMEController mMEController, String str, String str2, InMobileCallback inMobileCallback, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        int i2 = f1560476047604760476;
        if ((i2 * (f15504760476047604760476 + i2)) % f154041A != 0) {
            f1560476047604760476 = m215041A();
            f153041A041A = m215041A();
        }
        int i3 = f1560476047604760476;
        if (((f15504760476047604760476 + i3) * i3) % f154041A != f153041A041A) {
            f1560476047604760476 = m215041A();
            f153041A041A = m215041A();
        }
        mMEController.doGetPendingMessagesFromServer(str, str2, inMobileCallback);
    }

    private final void doInitiate(Application application, String accountGUID, String advertisingID, String applicationID, Map<String, String> customMap, String deviceToken, byte[] serverKeysMessage, String serverUrl, InMobileCallback<Map<String, Object>> callback) {
        String str;
        kotlinx.coroutines.p0 p0Var = this.scope;
        if (advertisingID == null || customMap == null || deviceToken == null) {
            if (((m215041A() + f15504760476047604760476) * m215041A()) % f154041A != f153041A041A) {
                f1560476047604760476 = 8;
                f153041A041A = 1;
            }
            str = "a_apiStatsInitiateOverloads";
        } else {
            str = "a_apiStatsInitiate";
        }
        C0040 c0040 = new C0040(application, this, accountGUID, serverKeysMessage, applicationID, advertisingID, customMap, serverUrl, deviceToken, null);
        int i = f1560476047604760476;
        if ((i * (m216041A() + i)) % f154041A != 0) {
            f1560476047604760476 = m215041A();
            f153041A041A = m215041A();
        }
        rrdmyaixwdidvtq.p0.i(p0Var, "7000", str, callback, c0040);
    }

    private final void doSendCustomLog(Map<String, String> customLogMap, String transactionId, String serverURL, Map<MMEConstants.DISCLOSURES, Boolean> disclosureMap, MMEConstants.MLEventType eventType, InMobileStringObjectMapCallback callback) {
        kotlinx.coroutines.p0 p0Var = this.scope;
        String str = transactionId == null ? "a_apiStatsSendLogsCustomOverloads" : "a_apiStatsMmeControllerSendCustomLogs";
        C0035 c0035 = new C0035(serverURL, customLogMap, this, transactionId, disclosureMap, eventType, null);
        int i = f1560476047604760476;
        if ((i * (f15504760476047604760476 + i)) % f154041A != 0) {
            f1560476047604760476 = m215041A();
            f153041A041A = 54;
        }
        rrdmyaixwdidvtq.p0.i(p0Var, "7003", str, callback, c0035);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void doSendCustomLog$default(MMEController mMEController, Map map, String str, String str2, Map map2, MMEConstants.MLEventType mLEventType, InMobileStringObjectMapCallback inMobileStringObjectMapCallback, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        int i2 = i & 8;
        int i3 = f1560476047604760476;
        if ((i3 * (m216041A() + i3)) % f154041A != 0) {
            f1560476047604760476 = m215041A();
            f153041A041A = m215041A();
        }
        if (i2 != 0) {
            map2 = null;
        }
        int i4 = i & 16;
        int i5 = f1560476047604760476;
        if (((f15504760476047604760476 + i5) * i5) % f154041A != m21704760476047604760476()) {
            f1560476047604760476 = m215041A();
            f153041A041A = 79;
        }
        if (i4 != 0) {
            mLEventType = null;
        }
        mMEController.doSendCustomLog(map, str, str2, map2, mLEventType, inMobileStringObjectMapCallback);
    }

    private final void doSendLogs(List<String> logSelectionList, Map<String, String> customMap, String transactionId, String serverURL, Map<MMEConstants.DISCLOSURES, Boolean> disclosureMap, MMEConstants.MLEventType eventType, InMobileStringObjectMapCallback callback) {
        kotlinx.coroutines.p0 p0Var = this.scope;
        String str = (logSelectionList == null || customMap == null || transactionId == null) ? "a_apiStatsSendLogsOverloads" : "a_apiStatsMmeControllerSendLogs";
        int i = f1560476047604760476;
        if (((f15504760476047604760476 + i) * i) % f154041A != f153041A041A) {
            f1560476047604760476 = 65;
            f153041A041A = 71;
        }
        C0045 c0045 = new C0045(serverURL, this, logSelectionList, customMap, transactionId, disclosureMap, eventType, null);
        int i2 = f1560476047604760476;
        if (((f15504760476047604760476 + i2) * i2) % m214041A041A() != f153041A041A) {
            f1560476047604760476 = 31;
            f153041A041A = 44;
        }
        rrdmyaixwdidvtq.p0.i(p0Var, "7002", str, callback, c0045);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void doSendLogs$default(MMEController mMEController, List list, Map map, String str, String str2, Map map2, MMEConstants.MLEventType mLEventType, InMobileStringObjectMapCallback inMobileStringObjectMapCallback, int i, Object obj) {
        if ((i & 1) != 0) {
            list = null;
        }
        if ((i & 2) != 0) {
            map = null;
        }
        if ((i & 4) != 0) {
            str = null;
        }
        if ((i & 8) != 0) {
            str2 = null;
        }
        if ((i & 16) != 0) {
            map2 = null;
        }
        if ((i & 32) != 0) {
            mLEventType = null;
        }
        int i2 = f1560476047604760476;
        if (((f15504760476047604760476 + i2) * i2) % f154041A != m21704760476047604760476()) {
            f1560476047604760476 = 78;
            f153041A041A = m215041A();
            int i3 = f1560476047604760476;
            if ((i3 * (m216041A() + i3)) % f154041A != 0) {
                f1560476047604760476 = 0;
                f153041A041A = m215041A();
            }
        }
        mMEController.doSendLogs(list, map, str, str2, map2, mLEventType, inMobileStringObjectMapCallback);
    }

    private final ψψψψψψξ getApiCore() {
        int i = f1560476047604760476;
        if (((f15504760476047604760476 + i) * i) % f154041A != f153041A041A) {
            f1560476047604760476 = 4;
            f153041A041A = 20;
        }
        return (ψψψψψψξ) this.apiCore.getValue();
    }

    private final Context getContext() {
        int i = f1560476047604760476;
        if ((i * (f15504760476047604760476 + i)) % f154041A != 0) {
            f1560476047604760476 = m215041A();
            f15504760476047604760476 = 59;
        }
        int i2 = f1560476047604760476;
        if (((f15504760476047604760476 + i2) * i2) % f154041A != m21704760476047604760476()) {
            f1560476047604760476 = 56;
            f15504760476047604760476 = 30;
        }
        return (Context) this.context.getValue();
    }

    private final αίαίίίί getDelegate() {
        αίαίίίί r2 = (αίαίίίί) this.delegate.getValue();
        if (((m215041A() + f15504760476047604760476) * m215041A()) % f154041A != m21704760476047604760476()) {
            f1560476047604760476 = m215041A();
            f153041A041A = m215041A();
        }
        return r2;
    }

    public static final MMEController getInstance() {
        MMEController companion = INSTANCE.getInstance();
        int i = f1560476047604760476;
        int i2 = f15504760476047604760476;
        int i3 = f154041A;
        int i4 = ((i + i2) * i) % i3;
        int i5 = f153041A041A;
        if (i4 != i5) {
            if (((i2 + i) * i) % i3 != i5) {
                f1560476047604760476 = 52;
                f153041A041A = 37;
            }
            f1560476047604760476 = m215041A();
            f153041A041A = 63;
        }
        return companion;
    }

    @JvmStatic
    public static final Uba getUbaInstance() throws SDKLicenseException, SdkNotRegisteredException, PackageManager.NameNotFoundException, UbaUrlNotSetException {
        Uba ubaInstance = INSTANCE.getUbaInstance();
        int i = f1560476047604760476;
        if (((f15504760476047604760476 + i) * i) % f154041A != f153041A041A) {
            f1560476047604760476 = m215041A();
            f153041A041A = 89;
        }
        return ubaInstance;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void sendCustomLog$default(MMEController mMEController, Map map, String str, String str2, Map map2, InMobileStringObjectMapCallback inMobileStringObjectMapCallback, int i, Object obj) {
        int i2 = i & 1;
        int i3 = f1560476047604760476;
        if ((i3 * (f15504760476047604760476 + i3)) % f154041A != 0) {
            f1560476047604760476 = m215041A();
            f153041A041A = m215041A();
        }
        if (i2 != 0) {
            map = null;
        }
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        if ((i & 8) != 0) {
            map2 = null;
        }
        int i4 = f1560476047604760476;
        if (((f15504760476047604760476 + i4) * i4) % f154041A != m21704760476047604760476()) {
            f1560476047604760476 = 52;
            f153041A041A = m215041A();
        }
        mMEController.sendCustomLog(map, str, str2, map2, inMobileStringObjectMapCallback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void sendLogs$default(MMEController mMEController, List list, Map map, String str, String str2, Map map2, MMEConstants.MLEventType mLEventType, InMobileStringObjectMapCallback inMobileStringObjectMapCallback, int i, Object obj) {
        if ((i & 1) != 0) {
            list = null;
        }
        if ((i & 2) != 0) {
            map = null;
        }
        if ((i & 4) != 0) {
            str = null;
        }
        if ((i & 16) != 0) {
            map2 = null;
        }
        if ((i & 32) != 0) {
            mLEventType = null;
        }
        int i2 = f1560476047604760476;
        int i3 = f15504760476047604760476;
        int i4 = f154041A;
        int i5 = ((i2 + i3) * i2) % i4;
        int i6 = f153041A041A;
        if (i5 != i6) {
            if (((i3 + i2) * i2) % i4 != i6) {
                f1560476047604760476 = m215041A();
                f153041A041A = m215041A();
            }
            f1560476047604760476 = 48;
            f153041A041A = 58;
        }
        mMEController.sendLogs(list, map, str, str2, map2, mLEventType, inMobileStringObjectMapCallback);
    }

    /* JADX INFO: renamed from: К041AК041AККК, reason: contains not printable characters */
    public static int m214041A041A() {
        return 2;
    }

    /* JADX INFO: renamed from: КК041AКККК, reason: contains not printable characters */
    public static int m215041A() {
        return 28;
    }

    /* JADX INFO: renamed from: ККК041AККК, reason: contains not printable characters */
    public static int m216041A() {
        return 1;
    }

    /* JADX INFO: renamed from: Ѷ0476Ѷ0476047604760476, reason: contains not printable characters */
    public static int m21704760476047604760476() {
        return 0;
    }

    public final void authenticate(Application application, r activity, f.d promptInfo, f.a callback) throws InMobileException {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(promptInfo, "promptInfo");
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i = f1560476047604760476;
        if ((i * (f15504760476047604760476 + i)) % f154041A != 0) {
            f1560476047604760476 = 29;
            f153041A041A = 87;
        }
        rrdmyaixwdidvtq.p0.g("7018", "a_apiStatsMMEControllerauthenticate", new C0041(activity, promptInfo, callback, null));
    }

    public final void getLocalModelState(InMobileLocalModelLogCallback callback) {
        int i = f1560476047604760476;
        if (((f15504760476047604760476 + i) * i) % f154041A != f153041A041A) {
            f1560476047604760476 = 80;
            f153041A041A = 55;
        }
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (((m215041A() + f15504760476047604760476) * m215041A()) % f154041A != f153041A041A) {
            f1560476047604760476 = m215041A();
            f153041A041A = 63;
        }
        getLocalModelState(callback);
    }

    public final void getMalwareDetectionState(InMobileMalwareLogCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i = f1560476047604760476;
        if ((i * (f15504760476047604760476 + i)) % f154041A != 0) {
            f1560476047604760476 = 91;
            f153041A041A = 1;
        }
        rrdmyaixwdidvtq.p0.i(this.scope, "7008", "a_apiStatsMmeControllerGetMalwareDetection", callback, new C0043(null));
    }

    public final void getPendingMessagesFromServer(String serverURL, InMobileCallback<List<InAuthenticateMessage>> callback) {
        Intrinsics.checkNotNullParameter(serverURL, "serverURL");
        int i = f1560476047604760476;
        int i2 = f15504760476047604760476;
        int i3 = (i + i2) * i;
        if ((i * (i2 + i)) % f154041A != 0) {
            f1560476047604760476 = m215041A();
            f153041A041A = m215041A();
        }
        if (i3 % f154041A != f153041A041A) {
            f1560476047604760476 = m215041A();
            f153041A041A = m215041A();
        }
        Intrinsics.checkNotNullParameter(callback, "callback");
        doGetPendingMessagesFromServer(null, serverURL, callback);
    }

    public final void getRootDetectionState(InMobileRootLogCallback callback) {
        int i = f1560476047604760476;
        if ((i * (f15504760476047604760476 + i)) % f154041A != 0) {
            f1560476047604760476 = m215041A();
            int iM215041A = m215041A();
            f153041A041A = iM215041A;
            int i2 = f1560476047604760476;
            if (((f15504760476047604760476 + i2) * i2) % f154041A != iM215041A) {
                f1560476047604760476 = 36;
                f153041A041A = 3;
            }
        }
        Intrinsics.checkNotNullParameter(callback, "callback");
        getRootDetectionState(false, callback);
    }

    public final Uba getUbaInstanceInternal$sse_stNormalRelease() {
        if (i0.e() == null) {
            synchronized (lockUba) {
                try {
                    i.d(this.scope, (CoroutineContext) null, (r0) null, new p0(null), 3, (Object) null);
                    if (i0.e() == null) {
                        i0.a.d(getContext());
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return i0.e();
    }

    public final void initiate(Application application, String accountGUID, byte[] serverKeysMessage, String applicationID, String serverURL, InMobileStringObjectMapCallback callback) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(accountGUID, "accountGUID");
        Intrinsics.checkNotNullParameter(serverKeysMessage, "serverKeysMessage");
        Intrinsics.checkNotNullParameter(serverURL, "serverURL");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (((f1560476047604760476 + m216041A()) * f1560476047604760476) % m214041A041A() != f153041A041A) {
            f1560476047604760476 = 86;
            f153041A041A = m215041A();
        }
        doInitiate(application, accountGUID, null, applicationID, null, null, serverKeysMessage, serverURL, callback);
    }

    public final void requestListUpdate(List<String> requestSelectionList, String serverURL, InMobileStringObjectMapCallback callback) {
        int i = f1560476047604760476;
        if ((i * (f15504760476047604760476 + i)) % f154041A != 0) {
            f1560476047604760476 = m215041A();
            f153041A041A = 68;
        }
        Intrinsics.checkNotNullParameter(requestSelectionList, "requestSelectionList");
        Intrinsics.checkNotNullParameter(serverURL, "serverURL");
        if (((m215041A() + f15504760476047604760476) * m215041A()) % f154041A != f153041A041A) {
            f1560476047604760476 = m215041A();
            f153041A041A = m215041A();
        }
        Intrinsics.checkNotNullParameter(callback, "callback");
        requestListUpdate(requestSelectionList, null, serverURL, callback);
    }

    public final String requestListVersion(String signatureFile) throws InMobileException {
        Intrinsics.checkNotNullParameter(signatureFile, "signatureFile");
        C0039 c0039 = new C0039(signatureFile, null);
        int i = f1560476047604760476;
        if (((f15504760476047604760476 + i) * i) % f154041A != f153041A041A) {
            f1560476047604760476 = m215041A();
            f153041A041A = 21;
        }
        return (String) rrdmyaixwdidvtq.p0.g("7004", "a_apiStatsMmeControllerRequestListVersion", c0039);
    }

    public final void sendCustomLog(Map<String, String> customLogMap, String serverURL, InMobileStringObjectMapCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i = f1560476047604760476;
        if (((f15504760476047604760476 + i) * i) % f154041A != f153041A041A) {
            f1560476047604760476 = m215041A();
            f153041A041A = 34;
        }
        doSendCustomLog$default(this, customLogMap, null, serverURL, null, null, callback, 26, null);
    }

    public final void sendCustomerResponse(String response, InAuthenticateMessage inAuthenticateMessage, String serverURL, InMobileCallback<Map<String, Object>> callback) {
        if (((f1560476047604760476 + m216041A()) * f1560476047604760476) % f154041A != f153041A041A) {
            f1560476047604760476 = m215041A();
            f153041A041A = m215041A();
        }
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(inAuthenticateMessage, "inAuthenticateMessage");
        Intrinsics.checkNotNullParameter(serverURL, "serverURL");
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i = f1560476047604760476;
        if ((i * (f15504760476047604760476 + i)) % f154041A != 0) {
            f1560476047604760476 = m215041A();
            f153041A041A = m215041A();
        }
        sendCustomerResponse(response, inAuthenticateMessage, serverURL, null, null, callback);
    }

    public final void sendLogs(String serverURL, InMobileStringObjectMapCallback callback) {
        int i = f1560476047604760476;
        if ((i * (f15504760476047604760476 + i)) % m214041A041A() != 0) {
            f1560476047604760476 = 52;
            f153041A041A = m215041A();
        }
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i2 = f1560476047604760476;
        if (((f15504760476047604760476 + i2) * i2) % f154041A != f153041A041A) {
            f1560476047604760476 = m215041A();
            f153041A041A = m215041A();
        }
        doSendLogs$default(this, null, null, null, serverURL, null, null, callback, 55, null);
    }

    public final void unregister(Context context, String serverURL, InMobileStringObjectMapCallback callback) {
        Intrinsics.checkNotNullParameter(serverURL, "serverURL");
        if (((f1560476047604760476 + m216041A()) * f1560476047604760476) % f154041A != f153041A041A) {
            f1560476047604760476 = m215041A();
            f153041A041A = 66;
        }
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i = f1560476047604760476;
        if (((f15504760476047604760476 + i) * i) % f154041A != f153041A041A) {
            f1560476047604760476 = 71;
            f153041A041A = m215041A();
        }
        rrdmyaixwdidvtq.p0.h(context);
        unregister(serverURL, callback);
    }

    public final void updateDeviceToken(String deviceToken, String serverURL, InMobileCallback<Map<String, Object>> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        kotlinx.coroutines.p0 p0Var = this.scope;
        int i = f1560476047604760476;
        if (((f15504760476047604760476 + i) * i) % f154041A != f153041A041A) {
            f1560476047604760476 = 13;
            f153041A041A = m215041A();
        }
        rrdmyaixwdidvtq.p0.i(p0Var, "3008", "MMEController:updateDeviceToken:", callback, new C0032(deviceToken, serverURL, null));
    }

    public final String whiteBoxCreateItem(String filename, byte[] data, WhiteboxPolicy... policies) throws InMobileException {
        Intrinsics.checkNotNullParameter(filename, "filename");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(policies, "policies");
        C0042 c0042 = new C0042(filename, data, policies, null);
        int i = f1560476047604760476;
        if (((f15504760476047604760476 + i) * i) % f154041A != f153041A041A) {
            int iM215041A = m215041A();
            f1560476047604760476 = iM215041A;
            f153041A041A = 80;
            if ((iM215041A * (f15504760476047604760476 + iM215041A)) % f154041A != 0) {
                f1560476047604760476 = m215041A();
                f153041A041A = m215041A();
            }
        }
        return (String) rrdmyaixwdidvtq.p0.g("7011", "a_apiStatsMMEControllerwhiteBoxCreateItem", c0042);
    }

    public final String whiteBoxDestroyItem(String filename, WhiteboxPolicy... policies) throws InMobileException {
        Intrinsics.checkNotNullParameter(filename, "filename");
        Intrinsics.checkNotNullParameter(policies, "policies");
        return (String) rrdmyaixwdidvtq.p0.g("7014", "a_apiStatsMMEControllerwhiteBoxDestroyItem", new C0037(filename, policies, null));
    }

    public final byte[] whiteBoxReadItem(String filename, WhiteboxPolicy... policies) throws InMobileException {
        int i = f1560476047604760476;
        if ((i * (f15504760476047604760476 + i)) % f154041A != 0) {
            f1560476047604760476 = m215041A();
            f153041A041A = 18;
        }
        Intrinsics.checkNotNullParameter(filename, "filename");
        Intrinsics.checkNotNullParameter(policies, "policies");
        byte[] bArr = (byte[]) rrdmyaixwdidvtq.p0.g("7012", "a_apiStatsMMEControllerwhiteBoxReadItem", new C0047(filename, policies, null));
        int i2 = f1560476047604760476;
        if ((i2 * (f15504760476047604760476 + i2)) % f154041A != 0) {
            f1560476047604760476 = 6;
            f153041A041A = m215041A();
        }
        return bArr;
    }

    public final String whiteBoxUpdateItem(String filename, byte[] data, WhiteboxPolicy... policies) throws InMobileException {
        Intrinsics.checkNotNullParameter(filename, "filename");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(policies, "policies");
        int i = f1560476047604760476;
        if (((f15504760476047604760476 + i) * i) % m214041A041A() != f153041A041A) {
            f1560476047604760476 = 83;
            f153041A041A = 12;
        }
        return (String) rrdmyaixwdidvtq.p0.g("7013", "a_apiStatsMMEControllerwhiteBoxUpdateItem", new C0030(filename, data, policies, null));
    }

    public MMEController(kotlinx.coroutines.p0 p0Var) {
        Intrinsics.checkNotNullParameter(p0Var, "scope");
        this.scope = p0Var;
        this.context = LazyKt.lazy(C0036.f1970427042704270427);
        this.apiCore = LazyKt.lazy(C0031.f17504270427);
        this.delegate = LazyKt.lazy(C0046.f2410427);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void sendCustomLog$default(MMEController mMEController, Map map, String str, String str2, Map map2, MMEConstants.MLEventType mLEventType, InMobileStringObjectMapCallback inMobileStringObjectMapCallback, int i, Object obj) {
        if ((i & 1) != 0) {
            map = null;
        }
        if ((i & 2) != 0) {
            str = null;
        }
        int i2 = f1560476047604760476;
        if ((i2 * (f15504760476047604760476 + i2)) % f154041A != 0) {
            f1560476047604760476 = m215041A();
            f153041A041A = m215041A();
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        if ((i & 8) != 0) {
            map2 = null;
        }
        if ((i & 16) != 0) {
            mLEventType = null;
        }
        int i3 = f1560476047604760476;
        if (((f15504760476047604760476 + i3) * i3) % f154041A != f153041A041A) {
            f1560476047604760476 = 71;
            f153041A041A = m215041A();
        }
        mMEController.sendCustomLog(map, str, str2, map2, mLEventType, inMobileStringObjectMapCallback);
    }

    public final void getLocalModelState(MMEConstants.MLEventType eventType, InMobileLocalModelLogCallback callback) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        int i = f1560476047604760476;
        if ((i * (f15504760476047604760476 + i)) % m214041A041A() != 0) {
            f1560476047604760476 = m215041A();
            f153041A041A = 89;
        }
        Intrinsics.checkNotNullParameter(callback, "callback");
        kotlinx.coroutines.p0 p0Var = this.scope;
        int i2 = f1560476047604760476;
        if ((i2 * (f15504760476047604760476 + i2)) % f154041A != 0) {
            f1560476047604760476 = m215041A();
            f153041A041A = m215041A();
        }
        rrdmyaixwdidvtq.p0.i(p0Var, "6027", "a_apiStatsGetLocalModelState", callback, new C0033(eventType, null));
    }

    public final void getPendingMessagesFromServer(String uID, String serverURL, InMobileCallback<List<InAuthenticateMessage>> callback) {
        int i = f1560476047604760476;
        if (((f15504760476047604760476 + i) * i) % f154041A != f153041A041A) {
            f1560476047604760476 = m215041A();
            f153041A041A = 76;
        }
        Intrinsics.checkNotNullParameter(uID, "uID");
        Intrinsics.checkNotNullParameter(serverURL, "serverURL");
        Intrinsics.checkNotNullParameter(callback, "callback");
        doGetPendingMessagesFromServer(uID, serverURL, callback);
        int i2 = f1560476047604760476;
        if ((i2 * (f15504760476047604760476 + i2)) % f154041A != 0) {
            f1560476047604760476 = m215041A();
            f153041A041A = m215041A();
        }
    }

    public final void getRootDetectionState(boolean findHiddenBinaries, InMobileRootLogCallback callback) {
        int i = f1560476047604760476;
        if (((f15504760476047604760476 + i) * i) % f154041A != m21704760476047604760476()) {
            f1560476047604760476 = 25;
            f153041A041A = m215041A();
        }
        Intrinsics.checkNotNullParameter(callback, "callback");
        rrdmyaixwdidvtq.p0.i(this.scope, "7007", "a_apiStatsgetRootDetectionState", callback, new C0038(findHiddenBinaries, null));
        int i2 = f1560476047604760476;
        if (((f15504760476047604760476 + i2) * i2) % f154041A != f153041A041A) {
            f1560476047604760476 = m215041A();
            f153041A041A = m215041A();
        }
    }

    public final void initiate(Application application, String accountGUID, byte[] serverKeysMessage, String applicationID, String advertisingID, String serverURL, String deviceToken, InMobileCallback<Map<String, Object>> callback) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(accountGUID, "accountGUID");
        Intrinsics.checkNotNullParameter(serverKeysMessage, "serverKeysMessage");
        Intrinsics.checkNotNullParameter(serverURL, "serverURL");
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i = f1560476047604760476;
        if (((f15504760476047604760476 + i) * i) % f154041A != f153041A041A) {
            int iM215041A = m215041A();
            f1560476047604760476 = iM215041A;
            if ((iM215041A * (f15504760476047604760476 + iM215041A)) % f154041A != 0) {
                f1560476047604760476 = 19;
                f153041A041A = 11;
            }
            f153041A041A = m215041A();
        }
        doInitiate(application, accountGUID, advertisingID, applicationID, null, deviceToken, serverKeysMessage, serverURL, callback);
    }

    public final void requestListUpdate(List<String> requestSelectionList, String deltaVersion, String serverURL, InMobileStringObjectMapCallback callback) {
        Intrinsics.checkNotNullParameter(requestSelectionList, "requestSelectionList");
        Intrinsics.checkNotNullParameter(serverURL, "serverURL");
        int i = f1560476047604760476;
        if ((i * (f15504760476047604760476 + i)) % m214041A041A() != 0) {
            f1560476047604760476 = 46;
            f153041A041A = 78;
        }
        Intrinsics.checkNotNullParameter(callback, "callback");
        kotlinx.coroutines.p0 p0Var = this.scope;
        String str = deltaVersion == null ? "a_apiStatsrequestListUpdateOverloads" : "a_apiStatsMmeControllerRequestListUpdate";
        C0028 c0028 = new C0028(requestSelectionList, deltaVersion, serverURL, null);
        int i2 = f1560476047604760476;
        if ((i2 * (f15504760476047604760476 + i2)) % m214041A041A() != 0) {
            f1560476047604760476 = 36;
            f153041A041A = m215041A();
        }
        rrdmyaixwdidvtq.p0.i(p0Var, "7005", str, callback, c0028);
    }

    public final void sendCustomLog(Map<String, String> customLogMap, String transactionId, String serverURL, InMobileStringObjectMapCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i = f1560476047604760476;
        int i2 = f15504760476047604760476;
        int i3 = (i + i2) * i;
        int i4 = f154041A;
        if (i3 % i4 != f153041A041A) {
            f1560476047604760476 = 25;
            f153041A041A = 81;
            if (((i2 + 25) * 25) % i4 != 81) {
                f1560476047604760476 = 41;
                f153041A041A = m215041A();
            }
        }
        doSendCustomLog$default(this, customLogMap, transactionId, serverURL, null, null, callback, 24, null);
    }

    public final void sendCustomerResponse(String response, InAuthenticateMessage inAuthenticateMessage, String serverURL, String eventId, String priority, InMobileCallback<Map<String, Object>> callback) {
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(inAuthenticateMessage, "inAuthenticateMessage");
        Intrinsics.checkNotNullParameter(serverURL, "serverURL");
        Intrinsics.checkNotNullParameter(callback, "callback");
        kotlinx.coroutines.p0 p0Var = this.scope;
        C0034 c0034 = new C0034(response, inAuthenticateMessage, serverURL, eventId, priority, null);
        int iM216041A = f1560476047604760476 + m216041A();
        int i = f1560476047604760476;
        int i2 = f154041A;
        int i3 = (iM216041A * i) % i2;
        int i4 = f153041A041A;
        if (i3 != i4) {
            if (((f15504760476047604760476 + i) * i) % i2 != i4) {
                f1560476047604760476 = 35;
                f153041A041A = 9;
            }
            f1560476047604760476 = m215041A();
            f153041A041A = m215041A();
        }
        rrdmyaixwdidvtq.p0.i(p0Var, "3001", "MMEController:sendCustomerResponse:", callback, c0034);
    }

    public final void sendLogs(String transactionId, String serverURL, InMobileStringObjectMapCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i = f1560476047604760476;
        if ((i * (f15504760476047604760476 + i)) % f154041A != 0) {
            f1560476047604760476 = 53;
            f153041A041A = m215041A();
        }
        doSendLogs$default(this, null, null, transactionId, serverURL, null, null, callback, 51, null);
        if (((m215041A() + f15504760476047604760476) * m215041A()) % f154041A != f153041A041A) {
            f1560476047604760476 = m215041A();
            f153041A041A = m215041A();
        }
    }

    @Deprecated(message = "Prefer the overload providing Context", replaceWith = @ReplaceWith(expression = "unregister(context, callback)", imports = {}))
    public final void unregister(String serverURL, InMobileStringObjectMapCallback callback) {
        Intrinsics.checkNotNullParameter(serverURL, "serverURL");
        Intrinsics.checkNotNullParameter(callback, "callback");
        kotlinx.coroutines.p0 p0Var = this.scope;
        if (((m215041A() + f15504760476047604760476) * m215041A()) % f154041A != m21704760476047604760476()) {
            f1560476047604760476 = m215041A();
            f153041A041A = m215041A();
        }
        C0044 c0044 = new C0044(serverURL, null);
        if (((m215041A() + m216041A()) * m215041A()) % f154041A != f153041A041A) {
            f1560476047604760476 = 90;
            f153041A041A = m215041A();
        }
        rrdmyaixwdidvtq.p0.i(p0Var, "7001", "a_apiStatsMMEControllerUnregister", callback, c0044);
    }

    public /* synthetic */ MMEController(kotlinx.coroutines.p0 p0Var, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? kotlinx.coroutines.q0.a(g1.a().plus(b3.b((f2) null, 1, (Object) null))) : p0Var);
    }

    public final void initiate(Application application, String accountGUID, byte[] serverKeysMessage, String applicationID, String advertisingID, Map<String, String> customMap, String serverURL, InMobileStringObjectMapCallback callback) {
        int i = f1560476047604760476;
        if (((f15504760476047604760476 + i) * i) % f154041A != f153041A041A) {
            f1560476047604760476 = m215041A();
            f153041A041A = 94;
        }
        if (((f1560476047604760476 + m216041A()) * f1560476047604760476) % f154041A != f153041A041A) {
            f1560476047604760476 = m215041A();
            f153041A041A = 91;
        }
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(accountGUID, "accountGUID");
        Intrinsics.checkNotNullParameter(serverKeysMessage, "serverKeysMessage");
        Intrinsics.checkNotNullParameter(serverURL, "serverURL");
        Intrinsics.checkNotNullParameter(callback, "callback");
        doInitiate(application, accountGUID, advertisingID, applicationID, customMap, null, serverKeysMessage, serverURL, callback);
    }

    public final void sendCustomLog(Map<String, String> customLogMap, String transactionId, String serverURL, Map<MMEConstants.DISCLOSURES, Boolean> disclosureMap, InMobileStringObjectMapCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i = f1560476047604760476;
        if (((f15504760476047604760476 + i) * i) % f154041A != f153041A041A) {
            f1560476047604760476 = 11;
            f153041A041A = 40;
        }
        doSendCustomLog$default(this, customLogMap, transactionId, serverURL, disclosureMap, null, callback, 16, null);
    }

    public final void sendCustomerResponse(String response, InAuthenticateMessage inAuthenticateMessage, String serverURL, Map<String, String> customMap, String eventId, String priority, InMobileCallback<Map<String, Object>> callback) {
        int i = f1560476047604760476;
        if (((f15504760476047604760476 + i) * i) % f154041A != f153041A041A) {
            f1560476047604760476 = m215041A();
            f153041A041A = m215041A();
        }
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(inAuthenticateMessage, "inAuthenticateMessage");
        Intrinsics.checkNotNullParameter(serverURL, "serverURL");
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i2 = f1560476047604760476;
        if (((f15504760476047604760476 + i2) * i2) % f154041A != f153041A041A) {
            f1560476047604760476 = m215041A();
            f153041A041A = 27;
        }
        sendCustomerResponse(response, inAuthenticateMessage, serverURL, eventId, priority, callback);
    }

    public final void sendLogs(List<String> logSelectionList, String serverURL, InMobileStringObjectMapCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i = f1560476047604760476;
        if (((f15504760476047604760476 + i) * i) % m214041A041A() != f153041A041A) {
            f1560476047604760476 = m215041A();
            f153041A041A = 82;
        }
        int i2 = f1560476047604760476;
        if (((f15504760476047604760476 + i2) * i2) % f154041A != f153041A041A) {
            f1560476047604760476 = m215041A();
            f153041A041A = 92;
        }
        doSendLogs$default(this, logSelectionList, null, null, serverURL, null, null, callback, 54, null);
    }

    public final void initiate(Application application, String accountGUID, byte[] serverKeysMessage, String applicationID, String advertisingID, Map<String, String> customMap, String serverURL, String deviceToken, InMobileCallback<Map<String, Object>> callback) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(accountGUID, "accountGUID");
        Intrinsics.checkNotNullParameter(serverKeysMessage, "serverKeysMessage");
        Intrinsics.checkNotNullParameter(serverURL, "serverURL");
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i = f1560476047604760476;
        if ((i * (f15504760476047604760476 + i)) % f154041A != 0) {
            f1560476047604760476 = 96;
            f153041A041A = m215041A();
        }
        doInitiate(application, accountGUID, advertisingID, applicationID, customMap, deviceToken, serverKeysMessage, serverURL, callback);
    }

    public final void sendCustomLog(Map<String, String> customLogMap, String transactionId, String serverURL, Map<MMEConstants.DISCLOSURES, Boolean> disclosureMap, MMEConstants.MLEventType eventType, InMobileStringObjectMapCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i = f1560476047604760476;
        if (((f15504760476047604760476 + i) * i) % f154041A != f153041A041A) {
            f1560476047604760476 = m215041A();
            f153041A041A = 68;
        }
        if (((f1560476047604760476 + m216041A()) * f1560476047604760476) % f154041A != f153041A041A) {
            f1560476047604760476 = 22;
            f153041A041A = m215041A();
        }
        doSendCustomLog(customLogMap, transactionId, serverURL, disclosureMap, eventType, callback);
    }

    public final void sendLogs(List<String> logSelectionList, String transactionId, String serverURL, InMobileStringObjectMapCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i = f1560476047604760476;
        if (((f15504760476047604760476 + i) * i) % f154041A != f153041A041A) {
            f1560476047604760476 = 62;
            f153041A041A = 92;
            if (((m215041A() + f15504760476047604760476) * m215041A()) % f154041A != f153041A041A) {
                f1560476047604760476 = m215041A();
                f153041A041A = m215041A();
            }
        }
        doSendLogs$default(this, logSelectionList, null, transactionId, serverURL, null, null, callback, 50, null);
    }

    public final void initiate(Application application, String accountGUID, byte[] serverKeysMessage, String applicationID, Map<String, String> customMap, String serverURL, InMobileStringObjectMapCallback callback) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(accountGUID, "accountGUID");
        Intrinsics.checkNotNullParameter(serverKeysMessage, "serverKeysMessage");
        Intrinsics.checkNotNullParameter(serverURL, "serverURL");
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i = f1560476047604760476;
        int i2 = f15504760476047604760476;
        int i3 = ((i + i2) * i) % f154041A;
        if (((i2 + i) * i) % m214041A041A() != m21704760476047604760476()) {
            f1560476047604760476 = m215041A();
            f153041A041A = m215041A();
        }
        if (i3 != f153041A041A) {
            f1560476047604760476 = 6;
            f153041A041A = m215041A();
        }
        doInitiate(application, accountGUID, null, applicationID, customMap, null, serverKeysMessage, serverURL, callback);
    }

    public final void sendLogs(List<String> logSelectionList, Map<String, String> customMap, String transactionId, String serverURL, InMobileStringObjectMapCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        int iM215041A = m215041A();
        if ((iM215041A * (f15504760476047604760476 + iM215041A)) % f154041A != 0) {
            f1560476047604760476 = 31;
            f153041A041A = m215041A();
        }
        doSendLogs$default(this, logSelectionList, customMap, transactionId, serverURL, null, null, callback, 48, null);
    }

    public final void sendLogs(List<String> logSelectionList, Map<String, String> customMap, String transactionId, String serverURL, Map<MMEConstants.DISCLOSURES, Boolean> disclosureMap, InMobileStringObjectMapCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i = f1560476047604760476;
        if (((f15504760476047604760476 + i) * i) % f154041A != f153041A041A) {
            f1560476047604760476 = 99;
            f153041A041A = m215041A();
        }
        doSendLogs$default(this, logSelectionList, customMap, transactionId, serverURL, disclosureMap, null, callback, 32, null);
    }

    public final void sendLogs(List<String> logSelectionList, Map<String, String> customMap, String transactionId, String serverURL, Map<MMEConstants.DISCLOSURES, Boolean> disclosureMap, MMEConstants.MLEventType eventType, InMobileStringObjectMapCallback callback) {
        int i = f1560476047604760476;
        if ((i * (f15504760476047604760476 + i)) % f154041A != 0) {
            f1560476047604760476 = m215041A();
            f153041A041A = m215041A();
        }
        Intrinsics.checkNotNullParameter(callback, "callback");
        doSendLogs(logSelectionList, customMap, transactionId, serverURL, disclosureMap, eventType, callback);
    }
}
