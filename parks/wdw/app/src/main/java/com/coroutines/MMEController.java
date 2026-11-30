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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rrdmyaixwdidvtq.i0;
import rrdmyaixwdidvtq.k0;
import rrdmyaixwdidvtq.n0;
import rrdmyaixwdidvtq.q0;
import rrdmyaixwdidvtq.αίαίίίί;
import rrdmyaixwdidvtq.ψψψψψψξ;
import s.f;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u0082\u00012\u00020\u0001:\u0002\u0082\u0001B\u0013\b\u0000\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J}\u0010\u0015\u001a\u00020\u00142\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00072\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\t2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016Jg\u0010\u0018\u001a\u00020\u00142\u0014\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u00072\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\t2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J9\u0010\u001d\u001a\u00020\u00142\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u00072\u0012\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u00060\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u007f\u0010(\u001a\u00020\u00142\b\u0010 \u001a\u0004\u0018\u00010\u001f2\u0006\u0010!\u001a\u00020\u00072\b\u0010\"\u001a\u0004\u0018\u00010\u00072\b\u0010#\u001a\u0004\u0018\u00010\u00072\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t2\b\u0010$\u001a\u0004\u0018\u00010\u00072\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020\u00072\u0018\u0010\u0013\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\t0\u001bH\u0002¢\u0006\u0004\b(\u0010)J\u0011\u0010-\u001a\u0004\u0018\u00010*H\u0000¢\u0006\u0004\b+\u0010,J?\u0010.\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u00072\u0006\u0010&\u001a\u00020%2\b\u0010#\u001a\u0004\u0018\u00010\u00072\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b.\u0010/J_\u0010.\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u00072\u0006\u0010&\u001a\u00020%2\b\u0010#\u001a\u0004\u0018\u00010\u00072\b\u0010\"\u001a\u0004\u0018\u00010\u00072\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b.\u00100JU\u0010.\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u00072\u0006\u0010&\u001a\u00020%2\b\u0010#\u001a\u0004\u0018\u00010\u00072\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b.\u00101J\u001f\u00102\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b2\u00103J'\u00102\u001a\u00020\u00142\b\u00105\u001a\u0004\u0018\u0001042\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b2\u00106J\u001f\u00107\u001a\u00020\u00142\b\u0010\f\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b7\u00103J)\u00107\u001a\u00020\u00142\b\u0010\u000b\u001a\u0004\u0018\u00010\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b7\u00108J/\u00107\u001a\u00020\u00142\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b7\u00109J9\u00107\u001a\u00020\u00142\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b7\u0010:JO\u00107\u001a\u00020\u00142\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b7\u0010;Je\u00107\u001a\u00020\u00142\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u00072\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\t2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b7\u0010<Jy\u00107\u001a\u00020\u00142\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u00072\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\t2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b7\u0010\u0016J5\u0010=\u001a\u00020\u00142\u0014\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b=\u0010>J?\u0010=\u001a\u00020\u00142\u0014\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b=\u0010?J]\u0010=\u001a\u00020\u00142\u0016\b\u0002\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00072\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\t2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b=\u0010@Ji\u0010=\u001a\u00020\u00142\u0016\b\u0002\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00072\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\t2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b=\u0010\u0019J\u0015\u0010B\u001a\u00020\u00072\u0006\u0010A\u001a\u00020\u0007¢\u0006\u0004\bB\u0010CJ+\u0010E\u001a\u00020\u00142\f\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\bE\u00109J5\u0010E\u001a\u00020\u00142\f\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\u0010F\u001a\u0004\u0018\u00010\u00072\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\bE\u0010:J\u0015\u0010H\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020G¢\u0006\u0004\bH\u0010IJ\u001d\u0010H\u001a\u00020\u00142\u0006\u0010J\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020G¢\u0006\u0004\bH\u0010KJ\u0015\u0010M\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020L¢\u0006\u0004\bM\u0010NJ\u001d\u0010M\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020L¢\u0006\u0004\bM\u0010OJ\u0015\u0010Q\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020P¢\u0006\u0004\bQ\u0010RJ5\u0010X\u001a\u00020\u00072\u0006\u0010S\u001a\u00020\u00072\u0006\u0010T\u001a\u00020%2\u0016\u0010W\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010V0U\"\u0004\u0018\u00010V¢\u0006\u0004\bX\u0010YJ-\u0010Z\u001a\u00020%2\u0006\u0010S\u001a\u00020\u00072\u0016\u0010W\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010V0U\"\u0004\u0018\u00010V¢\u0006\u0004\bZ\u0010[J5\u0010\\\u001a\u00020\u00072\u0006\u0010S\u001a\u00020\u00072\u0006\u0010T\u001a\u00020%2\u0016\u0010W\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010V0U\"\u0004\u0018\u00010V¢\u0006\u0004\b\\\u0010YJ-\u0010]\u001a\u00020\u00072\u0006\u0010S\u001a\u00020\u00072\u0016\u0010W\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010V0U\"\u0004\u0018\u00010V¢\u0006\u0004\b]\u0010^J-\u0010d\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010`\u001a\u00020_2\u0006\u0010b\u001a\u00020a2\u0006\u0010\u0013\u001a\u00020c¢\u0006\u0004\bd\u0010eJe\u0010.\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u00072\u0006\u0010&\u001a\u00020%2\b\u0010#\u001a\u0004\u0018\u00010\u00072\b\u0010\"\u001a\u0004\u0018\u00010\u00072\u0006\u0010\f\u001a\u00020\u00072\b\u0010$\u001a\u0004\u0018\u00010\u00072\u0018\u0010\u0013\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\t0\u001b¢\u0006\u0004\b.\u0010fJ{\u0010.\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u00072\u0006\u0010&\u001a\u00020%2\b\u0010#\u001a\u0004\u0018\u00010\u00072\b\u0010\"\u001a\u0004\u0018\u00010\u00072\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u00072\b\u0010$\u001a\u0004\u0018\u00010\u00072\u0018\u0010\u0013\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\t0\u001b¢\u0006\u0004\b.\u0010gJ;\u0010h\u001a\u00020\u00142\b\u0010$\u001a\u0004\u0018\u00010\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u00072\u0018\u0010\u0013\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\t0\u001b¢\u0006\u0004\bh\u0010\u001eJ)\u0010i\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\u00072\u0012\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u00060\u001b¢\u0006\u0004\bi\u0010jJ1\u0010i\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\u0012\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u00060\u001b¢\u0006\u0004\bi\u0010\u001eJ?\u0010m\u001a\u00020\u00142\u0006\u0010k\u001a\u00020\u00072\u0006\u0010l\u001a\u00020\u001c2\u0006\u0010\f\u001a\u00020\u00072\u0018\u0010\u0013\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\t0\u001b¢\u0006\u0004\bm\u0010nJS\u0010m\u001a\u00020\u00142\u0006\u0010k\u001a\u00020\u00072\u0006\u0010l\u001a\u00020\u001c2\u0006\u0010\f\u001a\u00020\u00072\b\u0010o\u001a\u0004\u0018\u00010\u00072\b\u0010p\u001a\u0004\u0018\u00010\u00072\u0018\u0010\u0013\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\t0\u001b¢\u0006\u0004\bm\u0010qJi\u0010m\u001a\u00020\u00142\u0006\u0010k\u001a\u00020\u00072\u0006\u0010l\u001a\u00020\u001c2\u0006\u0010\f\u001a\u00020\u00072\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t2\b\u0010o\u001a\u0004\u0018\u00010\u00072\b\u0010p\u001a\u0004\u0018\u00010\u00072\u0018\u0010\u0013\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\t0\u001b¢\u0006\u0004\bm\u0010rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010sR\u001b\u00105\u001a\u0002048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bt\u0010u\u001a\u0004\bv\u0010wR\u001b\u0010|\u001a\u00020x8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\by\u0010u\u001a\u0004\bz\u0010{R\u001d\u0010\u0081\u0001\u001a\u00020}8BX\u0082\u0084\u0002¢\u0006\r\n\u0004\b~\u0010u\u001a\u0005\b\u007f\u0010\u0080\u0001¨\u0006\u0083\u0001"}, d2 = {"Lcom/inmobile/MMEController;", "", "Lkotlinx/coroutines/p0;", "scope", "<init>", "(Lkotlinx/coroutines/p0;)V", "", "", "logSelectionList", "", "customMap", "transactionId", "serverURL", "Lcom/inmobile/MMEConstants$DISCLOSURES;", "", "disclosureMap", "Lcom/inmobile/MMEConstants$MLEventType;", "eventType", "Lcom/inmobile/InMobileStringObjectMapCallback;", "callback", "", "doSendLogs", "(Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lcom/inmobile/MMEConstants$MLEventType;Lcom/inmobile/InMobileStringObjectMapCallback;)V", "customLogMap", "doSendCustomLog", "(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lcom/inmobile/MMEConstants$MLEventType;Lcom/inmobile/InMobileStringObjectMapCallback;)V", "uID", "Lcom/inmobile/InMobileCallback;", "Lcom/inmobile/InAuthenticateMessage;", "doGetPendingMessagesFromServer", "(Ljava/lang/String;Ljava/lang/String;Lcom/inmobile/InMobileCallback;)V", "Landroid/app/Application;", "application", "accountGUID", "advertisingID", "applicationID", "deviceToken", "", "serverKeysMessage", "serverUrl", "doInitiate", "(Landroid/app/Application;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;[BLjava/lang/String;Lcom/inmobile/InMobileCallback;)V", "Lcom/inmobile/uba/Uba;", "getUbaInstanceInternal$sse_stNormalRelease", "()Lcom/inmobile/uba/Uba;", "getUbaInstanceInternal", "initiate", "(Landroid/app/Application;Ljava/lang/String;[BLjava/lang/String;Ljava/lang/String;Lcom/inmobile/InMobileStringObjectMapCallback;)V", "(Landroid/app/Application;Ljava/lang/String;[BLjava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Lcom/inmobile/InMobileStringObjectMapCallback;)V", "(Landroid/app/Application;Ljava/lang/String;[BLjava/lang/String;Ljava/util/Map;Ljava/lang/String;Lcom/inmobile/InMobileStringObjectMapCallback;)V", "unregister", "(Ljava/lang/String;Lcom/inmobile/InMobileStringObjectMapCallback;)V", "Landroid/content/Context;", "context", "(Landroid/content/Context;Ljava/lang/String;Lcom/inmobile/InMobileStringObjectMapCallback;)V", "sendLogs", "(Ljava/lang/String;Ljava/lang/String;Lcom/inmobile/InMobileStringObjectMapCallback;)V", "(Ljava/util/List;Ljava/lang/String;Lcom/inmobile/InMobileStringObjectMapCallback;)V", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lcom/inmobile/InMobileStringObjectMapCallback;)V", "(Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lcom/inmobile/InMobileStringObjectMapCallback;)V", "(Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lcom/inmobile/InMobileStringObjectMapCallback;)V", "sendCustomLog", "(Ljava/util/Map;Ljava/lang/String;Lcom/inmobile/InMobileStringObjectMapCallback;)V", "(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lcom/inmobile/InMobileStringObjectMapCallback;)V", "(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lcom/inmobile/InMobileStringObjectMapCallback;)V", "signatureFile", "requestListVersion", "(Ljava/lang/String;)Ljava/lang/String;", "requestSelectionList", "requestListUpdate", "deltaVersion", "Lcom/inmobile/InMobileRootLogCallback;", "getRootDetectionState", "(Lcom/inmobile/InMobileRootLogCallback;)V", "findHiddenBinaries", "(ZLcom/inmobile/InMobileRootLogCallback;)V", "Lcom/inmobile/InMobileLocalModelLogCallback;", "getLocalModelState", "(Lcom/inmobile/InMobileLocalModelLogCallback;)V", "(Lcom/inmobile/MMEConstants$MLEventType;Lcom/inmobile/InMobileLocalModelLogCallback;)V", "Lcom/inmobile/InMobileMalwareLogCallback;", "getMalwareDetectionState", "(Lcom/inmobile/InMobileMalwareLogCallback;)V", "filename", "data", "", "Lcom/inmobile/WhiteboxPolicy;", "policies", "whiteBoxCreateItem", "(Ljava/lang/String;[B[Lcom/inmobile/WhiteboxPolicy;)Ljava/lang/String;", "whiteBoxReadItem", "(Ljava/lang/String;[Lcom/inmobile/WhiteboxPolicy;)[B", "whiteBoxUpdateItem", "whiteBoxDestroyItem", "(Ljava/lang/String;[Lcom/inmobile/WhiteboxPolicy;)Ljava/lang/String;", "Landroidx/fragment/app/r;", "activity", "Ls/f$d;", "promptInfo", "Ls/f$a;", "authenticate", "(Landroid/app/Application;Landroidx/fragment/app/r;Ls/f$d;Ls/f$a;)V", "(Landroid/app/Application;Ljava/lang/String;[BLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/inmobile/InMobileCallback;)V", "(Landroid/app/Application;Ljava/lang/String;[BLjava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lcom/inmobile/InMobileCallback;)V", "updateDeviceToken", "getPendingMessagesFromServer", "(Ljava/lang/String;Lcom/inmobile/InMobileCallback;)V", "response", "inAuthenticateMessage", "sendCustomerResponse", "(Ljava/lang/String;Lcom/inmobile/InAuthenticateMessage;Ljava/lang/String;Lcom/inmobile/InMobileCallback;)V", "eventId", "priority", "(Ljava/lang/String;Lcom/inmobile/InAuthenticateMessage;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/inmobile/InMobileCallback;)V", "(Ljava/lang/String;Lcom/inmobile/InAuthenticateMessage;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lcom/inmobile/InMobileCallback;)V", "Lkotlinx/coroutines/p0;", "context$delegate", "Lkotlin/Lazy;", "getContext", "()Landroid/content/Context;", "Lcom/inmobile/sse/core/api/ApiCore;", "apiCore$delegate", "getApiCore", "()Lcom/inmobile/sse/core/api/ApiCore;", "apiCore", "Lcom/inmobile/sse/MMECommon;", "delegate$delegate", "getDelegate", "()Lcom/inmobile/sse/MMECommon;", "delegate", "Companion", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MMEController {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final Lazy<MMEController> instance$delegate = LazyKt.lazy(new Function0<MMEController>() { // from class: com.inmobile.MMEController$Companion$instance$2
        static {
            int iM662041A041A041A = m662041A041A041A();
            int iM663041A = (iM662041A041A041A * (m663041A() + iM662041A041A041A)) % m661041A041A();
        }

        /* JADX INFO: renamed from: К041A041A041A041AКК, reason: contains not printable characters */
        public static int m660041A041A041A041A() {
            return 0;
        }

        /* JADX INFO: renamed from: К041AККК041AК, reason: contains not printable characters */
        public static int m661041A041A() {
            return 2;
        }

        /* JADX INFO: renamed from: КК041A041A041AКК, reason: contains not printable characters */
        public static int m662041A041A041A() {
            return 2;
        }

        /* JADX INFO: renamed from: ККККК041AК, reason: contains not printable characters */
        public static int m663041A() {
            return 1;
        }

        @NotNull
        public final MMEController invoke() {
            p0 p0Var = null;
            MMEController mMEController = new MMEController(p0Var, 1, p0Var);
            if (((m662041A041A041A() + m663041A()) * m662041A041A041A()) % m661041A041A() != m660041A041A041A041A()) {
                int iM662041A041A041A = m662041A041A041A();
                int iM663041A = (iM662041A041A041A * (m663041A() + iM662041A041A041A)) % m661041A041A();
            }
            return mMEController;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public /* bridge */ /* synthetic */ Object m664invoke() {
            MMEController mMEControllerInvoke = invoke();
            int iM662041A041A041A = (m662041A041A041A() + m663041A()) * m662041A041A041A();
            int iM662041A041A041A2 = m662041A041A041A();
            int iM663041A = (iM662041A041A041A2 * (m663041A() + iM662041A041A041A2)) % m661041A041A();
            int iM661041A041A = iM662041A041A041A % m661041A041A();
            m660041A041A041A041A();
            return mMEControllerInvoke;
        }
    });

    @NotNull
    private static final Object lockUba;

    /* JADX INFO: renamed from: К041A041AКККК, reason: contains not printable characters */
    public static int f194041A041A = 0;

    /* JADX INFO: renamed from: К041AККККК, reason: contains not printable characters */
    public static int f195041A = 2;

    /* JADX INFO: renamed from: ѶѶ04760476047604760476, reason: contains not printable characters */
    public static int f19604760476047604760476 = 1;

    /* JADX INFO: renamed from: ѶѶѶ0476047604760476, reason: contains not printable characters */
    public static int f1970476047604760476 = 1;

    /* JADX INFO: renamed from: apiCore$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy apiCore;

    /* JADX INFO: renamed from: context$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy context;

    /* JADX INFO: renamed from: delegate$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy delegate;

    @NotNull
    private final kotlinx.coroutines.p0 scope;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\n\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0007R!\u0010\u0003\u001a\u00020\u00048FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\b\u0010\t\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0013"}, d2 = {"Lcom/inmobile/MMEController$Companion;", "", "()V", "instance", "Lcom/inmobile/MMEController;", "getInstance$annotations", "getInstance", "()Lcom/inmobile/MMEController;", "instance$delegate", "Lkotlin/Lazy;", "lockUba", "getLockUba$sse_stNormalRelease", "()Ljava/lang/Object;", "getInstanceSuspendable", "Lcom/inmobile/MMEControllerSuspendable;", "context", "Landroid/content/Context;", "getUbaInstance", "Lcom/inmobile/uba/Uba;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: К041AК041A041AКК, reason: contains not printable characters */
        public static int f198041A041A041A = 0;

        /* JADX INFO: renamed from: КК041A041AККК, reason: contains not printable characters */
        public static int f199041A041A = 34;

        /* JADX INFO: renamed from: КК041AК041AКК, reason: contains not printable characters */
        public static int f200041A041A = 1;

        /* JADX INFO: renamed from: КККК041AКК, reason: contains not printable characters */
        public static int f201041A = 2;

        private Companion() {
        }

        @JvmStatic
        public static /* synthetic */ void getInstance$annotations() {
        }

        /* JADX INFO: renamed from: К041A041A041AККК, reason: contains not printable characters */
        public static int m656041A041A041A() {
            return 1;
        }

        /* JADX INFO: renamed from: К041A041AК041AКК, reason: contains not printable characters */
        public static int m657041A041A041A() {
            return 2;
        }

        /* JADX INFO: renamed from: К041AКК041AКК, reason: contains not printable characters */
        public static int m658041A041A() {
            return 53;
        }

        /* JADX INFO: renamed from: ККК041A041AКК, reason: contains not printable characters */
        public static int m659041A041A() {
            return 0;
        }

        @NotNull
        public final MMEController getInstance() {
            int i = f199041A041A;
            if ((i * (m656041A041A041A() + i)) % f201041A != 0) {
                f199041A041A = m658041A041A();
                f201041A = 17;
            }
            Lazy lazy = MMEController.instance$delegate;
            int i2 = f199041A041A;
            if ((i2 * (f200041A041A + i2)) % m657041A041A041A() != 0) {
                f199041A041A = 44;
                f200041A041A = 5;
            }
            return (MMEController) lazy.getValue();
        }

        @NotNull
        public final MMEControllerSuspendable getInstanceSuspendable(@NotNull Context context) {
            int i = f199041A041A;
            if ((i * (f200041A041A + i)) % f201041A != 0) {
                f199041A041A = m658041A041A();
                f200041A041A = m658041A041A();
            }
            Intrinsics.checkNotNullParameter(context, "context");
            MMEControllerSuspendable mMEControllerSuspendableP = k0.a.a(context).p();
            if (((f199041A041A + m656041A041A041A()) * f199041A041A) % f201041A != m659041A041A()) {
                f199041A041A = 32;
                f200041A041A = m658041A041A();
            }
            return mMEControllerSuspendableP;
        }

        @NotNull
        public final Object getLockUba$sse_stNormalRelease() {
            Object objAccess$getLockUba$cp = MMEController.access$getLockUba$cp();
            int i = f199041A041A;
            int i2 = f200041A041A;
            int i3 = f201041A;
            if (((i + i2) * i) % i3 != 0) {
                if ((i * (i2 + i)) % i3 != 0) {
                    f199041A041A = 61;
                    f200041A041A = m658041A041A();
                }
                f199041A041A = m658041A041A();
                f200041A041A = 32;
            }
            return objAccess$getLockUba$cp;
        }

        @JvmStatic
        @Nullable
        public final Uba getUbaInstance() throws SDKLicenseException, SdkNotRegisteredException, PackageManager.NameNotFoundException, UbaUrlNotSetException {
            int i = f199041A041A;
            if (((f200041A041A + i) * i) % f201041A != f198041A041A041A) {
                f199041A041A = 66;
                f198041A041A041A = m658041A041A();
            }
            Uba ubaInstanceInternal$sse_stNormalRelease = getInstance().getUbaInstanceInternal$sse_stNormalRelease();
            int i2 = f199041A041A;
            if (((f200041A041A + i2) * i2) % f201041A != m659041A041A()) {
                f199041A041A = 4;
                f198041A041A041A = 68;
            }
            return ubaInstanceInternal$sse_stNormalRelease;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MMEController$θθθθθππ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010$\u0010\u0000\u001aD\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00040\u0004\u0018\u0001 \u0003* \u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00050\u0001H\u008a@"}, d2 = {"<anonymous>", "", "", "kotlin.jvm.PlatformType", "", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MMEController$requestListUpdate$1", f = "MMEController.kt", i = {}, l = {759}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0134 extends SuspendLambda implements Function1<Continuation<? super Map<String, Object>>, Object> {

        /* JADX INFO: renamed from: Ч042704270427Ч04270427, reason: contains not printable characters */
        public int f20204270427042704270427;

        /* JADX INFO: renamed from: Ч04270427Ч042704270427, reason: contains not printable characters */
        public final /* synthetic */ String f20304270427042704270427;

        /* JADX INFO: renamed from: Ч0427ЧЧ042704270427, reason: contains not printable characters */
        public final /* synthetic */ List<String> f2040427042704270427;

        /* JADX INFO: renamed from: ЧЧ0427Ч042704270427, reason: contains not printable characters */
        public final /* synthetic */ String f2050427042704270427;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0134(List<String> list, String str, String str2, Continuation<? super C0134> continuation) {
            super(1, continuation);
            this.f2040427042704270427 = list;
            this.f2050427042704270427 = str;
            this.f20304270427042704270427 = str2;
        }

        /* JADX INFO: renamed from: Н041D041D041DННН, reason: contains not printable characters */
        public static int m665041D041D041D() {
            return 2;
        }

        /* JADX INFO: renamed from: Н041DН041DННН, reason: contains not printable characters */
        public static int m666041D041D() {
            return 0;
        }

        /* JADX INFO: renamed from: НН041D041DННН, reason: contains not printable characters */
        public static int m667041D041D() {
            return 1;
        }

        /* JADX INFO: renamed from: ННН041DННН, reason: contains not printable characters */
        public static int m668041D() {
            return 40;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            int iM668041D = m668041D();
            if ((iM668041D * (m667041D041D() + iM668041D)) % m665041D041D041D() != 0) {
                int iM668041D2 = ((m668041D() + m667041D041D()) * m668041D()) % m665041D041D041D();
                m666041D041D();
            }
            return MMEController.this.new C0134(this.f2040427042704270427, this.f2050427042704270427, this.f20304270427042704270427, continuation);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM668041D = m668041D();
            int iM667041D041D = (iM668041D * (m667041D041D() + iM668041D)) % m665041D041D041D();
            Object objM6690400040004000400 = m6690400040004000400((Continuation) obj);
            int iM668041D2 = ((m668041D() + m667041D041D()) * m668041D()) % m665041D041D041D();
            m666041D041D();
            return objM6690400040004000400;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f20204270427042704270427;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            αίαίίίί r7 = MMEController.access$getDelegate(MMEController.this);
            List<String> list = this.f2040427042704270427;
            int iM668041D = m668041D();
            int iM667041D041D = (iM668041D * (m667041D041D() + iM668041D)) % m665041D041D041D();
            String str = this.f2050427042704270427;
            String str2 = this.f20304270427042704270427;
            this.f20204270427042704270427 = 1;
            int iM668041D2 = ((m668041D() + m667041D041D()) * m668041D()) % m665041D041D041D();
            m666041D041D();
            Object objF = r7.f(list, str, str2, this);
            return objF == coroutine_suspended ? coroutine_suspended : objF;
        }

        @Nullable
        /* JADX INFO: renamed from: Ѐ0400ЀЀ040004000400, reason: contains not printable characters */
        public final Object m6690400040004000400(@Nullable Continuation<? super Map<String, Object>> continuation) {
            C0134 c0134Create = create(continuation);
            int iM668041D = ((m668041D() + m667041D041D()) * m668041D()) % m665041D041D041D();
            m666041D041D();
            int iM668041D2 = m668041D();
            int iM667041D041D = (iM668041D2 * (m667041D041D() + iM668041D2)) % m665041D041D041D();
            return c0134Create.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MMEController$θθθθπθπ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", "", "Lcom/inmobile/InAuthenticateMessage;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MMEController$doGetPendingMessagesFromServer$1", f = "MMEController.kt", i = {}, l = {1135}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0135 extends SuspendLambda implements Function1<Continuation<? super List<? extends InAuthenticateMessage>>, Object> {

        /* JADX INFO: renamed from: Ч04270427ЧЧ0427Ч, reason: contains not printable characters */
        public final /* synthetic */ String f207042704270427;

        /* JADX INFO: renamed from: Ч0427ЧЧЧ0427Ч, reason: contains not printable characters */
        public int f20804270427;

        /* JADX INFO: renamed from: ЧЧЧ0427Ч0427Ч, reason: contains not printable characters */
        public final /* synthetic */ String f21004270427;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0135(String str, String str2, Continuation<? super C0135> continuation) {
            super(1, continuation);
            this.f207042704270427 = str;
            this.f21004270427 = str2;
        }

        /* JADX INFO: renamed from: К041A041AККК041A, reason: contains not printable characters */
        public static int m670041A041A041A() {
            return 1;
        }

        /* JADX INFO: renamed from: К041AК041AКК041A, reason: contains not printable characters */
        public static int m671041A041A041A() {
            return 0;
        }

        /* JADX INFO: renamed from: КК041AККК041A, reason: contains not printable characters */
        public static int m672041A041A() {
            return 47;
        }

        /* JADX INFO: renamed from: ККК041AКК041A, reason: contains not printable characters */
        public static int m673041A041A() {
            return 2;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            C0135 c0135 = MMEController.this.new C0135(this.f207042704270427, this.f21004270427, continuation);
            if (((m672041A041A() + m670041A041A041A()) * m672041A041A()) % m673041A041A() != m671041A041A041A()) {
                int iM672041A041A = ((m672041A041A() + m670041A041A041A()) * m672041A041A()) % m673041A041A();
                m671041A041A041A();
            }
            return c0135;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM672041A041A = m672041A041A();
            int iM670041A041A041A = (iM672041A041A * (m670041A041A041A() + iM672041A041A)) % m673041A041A();
            int iM672041A041A2 = m672041A041A();
            int iM670041A041A041A2 = (iM672041A041A2 * (m670041A041A041A() + iM672041A041A2)) % m673041A041A();
            return m674040004000400((Continuation) obj);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f20804270427;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                int iM672041A041A = ((m672041A041A() + m670041A041A041A()) * m672041A041A()) % m673041A041A();
                m671041A041A041A();
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
            int iM672041A041A2 = m672041A041A();
            int iM670041A041A041A = (iM672041A041A2 * (m670041A041A041A() + iM672041A041A2)) % m673041A041A();
            αίαίίίί r5 = MMEController.access$getDelegate(MMEController.this);
            String str = this.f207042704270427;
            String str2 = this.f21004270427;
            this.f20804270427 = 1;
            Object objH = r5.h(str, str2, this);
            return objH == coroutine_suspended ? coroutine_suspended : objH;
        }

        @Nullable
        /* JADX INFO: renamed from: Ѐ0400ЀЀЀ04000400, reason: contains not printable characters */
        public final Object m674040004000400(@Nullable Continuation<? super List<InAuthenticateMessage>> continuation) {
            int iM672041A041A = ((m672041A041A() + m670041A041A041A()) * m672041A041A()) % m673041A041A();
            m671041A041A041A();
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MMEController$θθθθπππ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MMEController$whiteBoxUpdateItem$1", f = "MMEController.kt", i = {}, l = {910}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0136 extends SuspendLambda implements Function1<Continuation<? super String>, Object> {

        /* JADX INFO: renamed from: Ѵ04740474047404740474Ѵ, reason: contains not printable characters */
        public final /* synthetic */ byte[] f21104740474047404740474;

        /* JADX INFO: renamed from: ѴѴ0474047404740474Ѵ, reason: contains not printable characters */
        public final /* synthetic */ String f2130474047404740474;

        /* JADX INFO: renamed from: ѴѴѴ047404740474Ѵ, reason: contains not printable characters */
        public int f214047404740474;

        /* JADX INFO: renamed from: ѴѴѴѴѴѴ0474, reason: contains not printable characters */
        public final /* synthetic */ WhiteboxPolicy[] f2150474;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0136(String str, byte[] bArr, WhiteboxPolicy[] whiteboxPolicyArr, Continuation<? super C0136> continuation) {
            super(1, continuation);
            this.f2130474047404740474 = str;
            this.f21104740474047404740474 = bArr;
            this.f2150474 = whiteboxPolicyArr;
        }

        /* JADX INFO: renamed from: Н041D041D041DНН041D, reason: contains not printable characters */
        public static int m675041D041D041D041D() {
            return 0;
        }

        /* JADX INFO: renamed from: Н041DН041DНН041D, reason: contains not printable characters */
        public static int m676041D041D041D() {
            return 1;
        }

        /* JADX INFO: renamed from: НН041D041DНН041D, reason: contains not printable characters */
        public static int m677041D041D041D() {
            return 2;
        }

        /* JADX INFO: renamed from: ННН041DНН041D, reason: contains not printable characters */
        public static int m678041D041D() {
            return 43;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            C0136 c0136 = MMEController.this.new C0136(this.f2130474047404740474, this.f21104740474047404740474, this.f2150474, continuation);
            if (((m678041D041D() + m676041D041D041D()) * m678041D041D()) % m677041D041D041D() != m675041D041D041D041D()) {
                int iM678041D041D = ((m678041D041D() + m676041D041D041D()) * m678041D041D()) % m677041D041D041D();
                m675041D041D041D041D();
            }
            return c0136;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            if (((m678041D041D() + m676041D041D041D()) * m678041D041D()) % m677041D041D041D() != m675041D041D041D041D()) {
                int iM678041D041D = m678041D041D();
                int iM676041D041D041D = (iM678041D041D * (m676041D041D041D() + iM678041D041D)) % m677041D041D041D();
            }
            return m67904080408((Continuation) obj);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int iM678041D041D = m678041D041D();
            int iM676041D041D041D = (iM678041D041D * (m676041D041D041D() + iM678041D041D)) % m677041D041D041D();
            int i = this.f214047404740474;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return MMEConstants.STORAGE_TYPE_SSE;
            }
            ResultKt.throwOnFailure(obj);
            ψψψψψψξ r8 = MMEController.access$getApiCore(MMEController.this);
            String str = this.f2130474047404740474;
            byte[] bArr = this.f21104740474047404740474;
            WhiteboxPolicy[] whiteboxPolicyArr = this.f2150474;
            int iM678041D041D2 = m678041D041D();
            int iM676041D041D041D2 = (iM678041D041D2 * (m676041D041D041D() + iM678041D041D2)) % m677041D041D041D();
            WhiteboxPolicy[] whiteboxPolicyArr2 = (WhiteboxPolicy[]) Arrays.copyOf(whiteboxPolicyArr, this.f2150474.length);
            this.f214047404740474 = 1;
            return r8.O(str, bArr, whiteboxPolicyArr2, this) == coroutine_suspended ? coroutine_suspended : MMEConstants.STORAGE_TYPE_SSE;
        }

        @Nullable
        /* JADX INFO: renamed from: Ј04080408ЈЈЈЈ, reason: contains not printable characters */
        public final Object m67904080408(@Nullable Continuation<? super String> continuation) {
            C0136 c0136Create = create(continuation);
            if (((m678041D041D() + m676041D041D041D()) * m678041D041D()) % m677041D041D041D() != m675041D041D041D041D()) {
                int iM678041D041D = ((m678041D041D() + m676041D041D041D()) * m678041D041D()) % m677041D041D041D();
                m675041D041D041D041D();
            }
            return c0136Create.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MMEController$θθθπθθπ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/inmobile/sse/core/api/ApiCore;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class C0137 extends Lambda implements Function0<ψψψψψψξ> {

        /* JADX INFO: renamed from: Ч0427ЧЧ0427ЧЧ, reason: contains not printable characters */
        public static final C0137 f21604270427 = new C0137();

        static {
            int iM682041A041A = ((m682041A041A() + m680041A041A041A()) * m682041A041A()) % m683041A041A();
            m681041A041A041A();
        }

        public C0137() {
            super(0);
        }

        /* JADX INFO: renamed from: К041A041AКК041AК, reason: contains not printable characters */
        public static int m680041A041A041A() {
            return 1;
        }

        /* JADX INFO: renamed from: К041AК041AК041AК, reason: contains not printable characters */
        public static int m681041A041A041A() {
            return 0;
        }

        /* JADX INFO: renamed from: КК041AКК041AК, reason: contains not printable characters */
        public static int m682041A041A() {
            return 83;
        }

        /* JADX INFO: renamed from: ККК041AК041AК, reason: contains not printable characters */
        public static int m683041A041A() {
            return 2;
        }

        @NotNull
        /* JADX INFO: renamed from: Ѐ0400Ѐ04000400Ѐ0400, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public final ψψψψψψξ invoke() {
            n0 n0VarA = n0.u.a();
            int iM682041A041A = m682041A041A();
            int iM680041A041A041A = (iM682041A041A * (m680041A041A041A() + iM682041A041A)) % m683041A041A();
            int iM682041A041A2 = m682041A041A();
            int iM680041A041A041A2 = (iM682041A041A2 * (m680041A041A041A() + iM682041A041A2)) % m683041A041A();
            return n0VarA.b();
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MMEController$θθθπθππ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\u0010\u0000\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", "", "", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MMEController$updateDeviceToken$1", f = "MMEController.kt", i = {}, l = {1076}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0138 extends SuspendLambda implements Function1<Continuation<? super Map<String, ?>>, Object> {

        /* JADX INFO: renamed from: Ѵ04740474Ѵ0474ѴѴ, reason: contains not printable characters */
        public int f217047404740474;

        /* JADX INFO: renamed from: Ѵ0474Ѵ04740474ѴѴ, reason: contains not printable characters */
        public final /* synthetic */ String f218047404740474;

        /* JADX INFO: renamed from: ѴѴ047404740474ѴѴ, reason: contains not printable characters */
        public final /* synthetic */ String f219047404740474;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0138(String str, String str2, Continuation<? super C0138> continuation) {
            super(1, continuation);
            this.f218047404740474 = str;
            this.f219047404740474 = str2;
        }

        /* JADX INFO: renamed from: Н041D041D041DН041DН, reason: contains not printable characters */
        public static int m685041D041D041D041D() {
            return 0;
        }

        /* JADX INFO: renamed from: Н041DН041DН041DН, reason: contains not printable characters */
        public static int m686041D041D041D() {
            return 1;
        }

        /* JADX INFO: renamed from: НН041D041DН041DН, reason: contains not printable characters */
        public static int m687041D041D041D() {
            return 2;
        }

        /* JADX INFO: renamed from: ННН041DН041DН, reason: contains not printable characters */
        public static int m688041D041D() {
            return 48;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            C0138 c0138 = MMEController.this.new C0138(this.f218047404740474, this.f219047404740474, continuation);
            int iM688041D041D = m688041D041D();
            if ((iM688041D041D * (m686041D041D041D() + iM688041D041D)) % m687041D041D041D() != 0) {
                int iM688041D041D2 = ((m688041D041D() + m686041D041D041D()) * m688041D041D()) % m687041D041D041D();
                m685041D041D041D041D();
            }
            return c0138;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM688041D041D = m688041D041D();
            int iM686041D041D041D = m686041D041D041D() + iM688041D041D;
            int iM688041D041D2 = ((m688041D041D() + m686041D041D041D()) * m688041D041D()) % m687041D041D041D();
            m685041D041D041D041D();
            int iM687041D041D041D = (iM688041D041D * iM686041D041D041D) % m687041D041D041D();
            return m68904000400040004000400((Continuation) obj);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            int iM688041D041D = m688041D041D();
            int iM686041D041D041D = (iM688041D041D * (m686041D041D041D() + iM688041D041D)) % m687041D041D041D();
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f217047404740474;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                αίαίίίί r5 = MMEController.access$getDelegate(MMEController.this);
                String str = this.f218047404740474;
                String str2 = this.f219047404740474;
                this.f217047404740474 = 1;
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

        @Nullable
        /* JADX INFO: renamed from: Ѐ0400Ѐ0400040004000400, reason: contains not printable characters */
        public final Object m68904000400040004000400(@Nullable Continuation<? super Map<String, ?>> continuation) {
            C0138 c0138Create = create(continuation);
            Unit unit = Unit.INSTANCE;
            int iM688041D041D = ((m688041D041D() + m686041D041D041D()) * m688041D041D()) % m687041D041D041D();
            m685041D041D041D041D();
            return c0138Create.invokeSuspend(unit);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MMEController$θθθππθπ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", "Lcom/inmobile/MLScoringLog;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MMEController$getLocalModelState$1", f = "MMEController.kt", i = {}, l = {816}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0139 extends SuspendLambda implements Function1<Continuation<? super MLScoringLog>, Object> {

        /* JADX INFO: renamed from: ЧЧ042704270427Ч0427, reason: contains not printable characters */
        public int f2220427042704270427;

        /* JADX INFO: renamed from: ЧЧЧЧЧ04270427, reason: contains not printable characters */
        public final /* synthetic */ MMEConstants.MLEventType f22304270427;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0139(MMEConstants.MLEventType mLEventType, Continuation<? super C0139> continuation) {
            super(1, continuation);
            this.f22304270427 = mLEventType;
        }

        /* JADX INFO: renamed from: К041A041AКК041A041A, reason: contains not printable characters */
        public static int m690041A041A041A041A() {
            return 0;
        }

        /* JADX INFO: renamed from: К041AК041AК041A041A, reason: contains not printable characters */
        public static int m691041A041A041A041A() {
            return 2;
        }

        /* JADX INFO: renamed from: КК041AКК041A041A, reason: contains not printable characters */
        public static int m692041A041A041A() {
            return 25;
        }

        /* JADX INFO: renamed from: ККК041AК041A041A, reason: contains not printable characters */
        public static int m693041A041A041A() {
            return 1;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            int iM692041A041A041A = m692041A041A041A();
            int iM693041A041A041A = (iM692041A041A041A * (m693041A041A041A() + iM692041A041A041A)) % m691041A041A041A041A();
            C0139 c0139 = MMEController.this.new C0139(this.f22304270427, continuation);
            int iM692041A041A041A2 = ((m692041A041A041A() + m693041A041A041A()) * m692041A041A041A()) % m691041A041A041A041A();
            m690041A041A041A041A();
            return c0139;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            Continuation<? super MLScoringLog> continuation = (Continuation) obj;
            if (((m692041A041A041A() + m693041A041A041A()) * m692041A041A041A()) % m691041A041A041A041A() != m690041A041A041A041A()) {
                int iM692041A041A041A = m692041A041A041A();
                int iM693041A041A041A = (iM692041A041A041A * (m693041A041A041A() + iM692041A041A041A)) % m691041A041A041A041A();
            }
            return m6940400040004000400(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f2220427042704270427;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            int iM692041A041A041A = ((m692041A041A041A() + m693041A041A041A()) * m692041A041A041A()) % m691041A041A041A041A();
            m690041A041A041A041A();
            ResultKt.throwOnFailure(obj);
            ψψψψψψξ r5 = MMEController.access$getApiCore(MMEController.this);
            int iM692041A041A041A2 = ((m692041A041A041A() + m693041A041A041A()) * m692041A041A041A()) % m691041A041A041A041A();
            m690041A041A041A041A();
            MMEConstants.MLEventType mLEventType = this.f22304270427;
            this.f2220427042704270427 = 1;
            Object objT = r5.t(mLEventType, this);
            return objT == coroutine_suspended ? coroutine_suspended : objT;
        }

        @Nullable
        /* JADX INFO: renamed from: Ѐ0400Ѐ0400Ѐ04000400, reason: contains not printable characters */
        public final Object m6940400040004000400(@Nullable Continuation<? super MLScoringLog> continuation) {
            C0139 c0139Create = create(continuation);
            int iM692041A041A041A = m692041A041A041A();
            int iM693041A041A041A = (iM692041A041A041A * (m693041A041A041A() + iM692041A041A041A)) % m691041A041A041A041A();
            int iM692041A041A041A2 = m692041A041A041A();
            int iM693041A041A041A2 = (iM692041A041A041A2 * (m693041A041A041A() + iM692041A041A041A2)) % m691041A041A041A041A();
            return c0139Create.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MMEController$θθπθθππ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\u0010\u0000\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", "", "", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MMEController$sendCustomerResponse$1", f = "MMEController.kt", i = {}, l = {1204}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0140 extends SuspendLambda implements Function1<Continuation<? super Map<String, ?>>, Object> {

        /* JADX INFO: renamed from: Ѵ047404740474ѴѴѴ, reason: contains not printable characters */
        public final /* synthetic */ String f224047404740474;

        /* JADX INFO: renamed from: Ѵ04740474ѴѴѴѴ, reason: contains not printable characters */
        public final /* synthetic */ String f22504740474;

        /* JADX INFO: renamed from: Ѵ0474Ѵ0474ѴѴѴ, reason: contains not printable characters */
        public final /* synthetic */ String f22604740474;

        /* JADX INFO: renamed from: Ѵ0474ѴѴѴѴѴ, reason: contains not printable characters */
        public int f2270474;

        /* JADX INFO: renamed from: ѴѴ04740474ѴѴѴ, reason: contains not printable characters */
        public final /* synthetic */ String f22804740474;

        /* JADX INFO: renamed from: ѴѴѴ0474ѴѴѴ, reason: contains not printable characters */
        public final /* synthetic */ InAuthenticateMessage f2300474;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0140(String str, InAuthenticateMessage inAuthenticateMessage, String str2, String str3, String str4, Continuation<? super C0140> continuation) {
            super(1, continuation);
            this.f22504740474 = str;
            this.f2300474 = inAuthenticateMessage;
            this.f22604740474 = str2;
            this.f22804740474 = str3;
            this.f224047404740474 = str4;
        }

        /* JADX INFO: renamed from: Н041D041D041D041DНН, reason: contains not printable characters */
        public static int m695041D041D041D041D() {
            return 0;
        }

        /* JADX INFO: renamed from: Н041DН041D041DНН, reason: contains not printable characters */
        public static int m696041D041D041D() {
            return 1;
        }

        /* JADX INFO: renamed from: НН041D041D041DНН, reason: contains not printable characters */
        public static int m697041D041D041D() {
            return 2;
        }

        /* JADX INFO: renamed from: ННН041D041DНН, reason: contains not printable characters */
        public static int m698041D041D() {
            return 64;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            C0140 c0140 = MMEController.this.new C0140(this.f22504740474, this.f2300474, this.f22604740474, this.f22804740474, this.f224047404740474, continuation);
            int iM698041D041D = m698041D041D();
            int iM696041D041D041D = (iM698041D041D * (m696041D041D041D() + iM698041D041D)) % m697041D041D041D();
            int iM698041D041D2 = ((m698041D041D() + m696041D041D041D()) * m698041D041D()) % m697041D041D041D();
            m695041D041D041D041D();
            return c0140;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM698041D041D = ((m698041D041D() + m696041D041D041D()) * m698041D041D()) % m697041D041D041D();
            m695041D041D041D041D();
            int iM698041D041D2 = ((m698041D041D() + m696041D041D041D()) * m698041D041D()) % m697041D041D041D();
            m695041D041D041D041D();
            return m69904000400040004000400((Continuation) obj);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f2270474;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            αίαίίίί r3 = MMEController.access$getDelegate(MMEController.this);
            String str = this.f22504740474;
            InAuthenticateMessage inAuthenticateMessage = this.f2300474;
            String str2 = this.f22604740474;
            String str3 = this.f22804740474;
            String priority = this.f224047404740474;
            if (priority == null) {
                priority = inAuthenticateMessage.getPriority();
            }
            this.f2270474 = 1;
            Object objI = r3.i(str, inAuthenticateMessage, str2, str3, priority, this);
            return objI == coroutine_suspended ? coroutine_suspended : objI;
        }

        @Nullable
        /* JADX INFO: renamed from: Ѐ04000400Ѐ040004000400, reason: contains not printable characters */
        public final Object m69904000400040004000400(@Nullable Continuation<? super Map<String, ?>> continuation) {
            Object objInvokeSuspend = create(continuation).invokeSuspend(Unit.INSTANCE);
            int iM698041D041D = (m698041D041D() + m696041D041D041D()) * m698041D041D();
            int iM697041D041D041D = m697041D041D041D();
            int iM698041D041D2 = m698041D041D();
            int iM696041D041D041D = (iM698041D041D2 * (m696041D041D041D() + iM698041D041D2)) % m697041D041D041D();
            int i = iM698041D041D % iM697041D041D041D;
            m695041D041D041D041D();
            return objInvokeSuspend;
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MMEController$θθπθπθπ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010$\u0010\u0000\u001aD\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00040\u0004\u0018\u0001 \u0003* \u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00050\u0001H\u008a@"}, d2 = {"<anonymous>", "", "", "kotlin.jvm.PlatformType", "", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MMEController$doSendCustomLog$1", f = "MMEController.kt", i = {}, l = {670}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0141 extends SuspendLambda implements Function1<Continuation<? super Map<String, Object>>, Object> {

        /* JADX INFO: renamed from: Ч04270427042704270427Ч, reason: contains not printable characters */
        public int f23104270427042704270427;

        /* JADX INFO: renamed from: Ч04270427ЧЧЧ0427, reason: contains not printable characters */
        public final /* synthetic */ String f232042704270427;

        /* JADX INFO: renamed from: Ч0427Ч0427ЧЧ0427, reason: contains not printable characters */
        public final /* synthetic */ MMEConstants.MLEventType f233042704270427;

        /* JADX INFO: renamed from: Ч0427ЧЧЧЧ0427, reason: contains not printable characters */
        public final /* synthetic */ Map<String, String> f23404270427;

        /* JADX INFO: renamed from: ЧЧ0427ЧЧЧ0427, reason: contains not printable characters */
        public final /* synthetic */ MMEController f23504270427;

        /* JADX INFO: renamed from: ЧЧЧ0427ЧЧ0427, reason: contains not printable characters */
        public final /* synthetic */ Map<MMEConstants.DISCLOSURES, Boolean> f23604270427;

        /* JADX INFO: renamed from: ЧЧЧЧЧЧ0427, reason: contains not printable characters */
        public final /* synthetic */ String f2370427;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0141(String str, Map<String, String> map, MMEController mMEController, String str2, Map<MMEConstants.DISCLOSURES, Boolean> map2, MMEConstants.MLEventType mLEventType, Continuation<? super C0141> continuation) {
            super(1, continuation);
            this.f2370427 = str;
            this.f23404270427 = map;
            this.f23504270427 = mMEController;
            this.f232042704270427 = str2;
            this.f23604270427 = map2;
            this.f233042704270427 = mLEventType;
        }

        /* JADX INFO: renamed from: К041A041AК041AК041A, reason: contains not printable characters */
        public static int m700041A041A041A041A() {
            return 0;
        }

        /* JADX INFO: renamed from: К041AК041A041AК041A, reason: contains not printable characters */
        public static int m701041A041A041A041A() {
            return 2;
        }

        /* JADX INFO: renamed from: КК041AК041AК041A, reason: contains not printable characters */
        public static int m702041A041A041A() {
            return 60;
        }

        /* JADX INFO: renamed from: ККК041A041AК041A, reason: contains not printable characters */
        public static int m703041A041A041A() {
            return 1;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            C0141 c0141 = new C0141(this.f2370427, this.f23404270427, this.f23504270427, this.f232042704270427, this.f23604270427, this.f233042704270427, continuation);
            int iM702041A041A041A = m702041A041A041A() + m703041A041A041A();
            int iM702041A041A041A2 = m702041A041A041A();
            int iM702041A041A041A3 = ((m702041A041A041A() + m703041A041A041A()) * m702041A041A041A()) % m701041A041A041A041A();
            m700041A041A041A041A();
            int iM701041A041A041A041A = (iM702041A041A041A * iM702041A041A041A2) % m701041A041A041A041A();
            m700041A041A041A041A();
            return c0141;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM702041A041A041A = m702041A041A041A();
            if ((iM702041A041A041A * (m703041A041A041A() + iM702041A041A041A)) % m701041A041A041A041A() != 0) {
                int iM702041A041A041A2 = ((m702041A041A041A() + m703041A041A041A()) * m702041A041A041A()) % m701041A041A041A041A();
                m700041A041A041A041A();
            }
            return m7040400040004000400((Continuation) obj);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws InvalidParameterException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f23104270427042704270427;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            String str = this.f2370427;
            if (str == null || str.length() == 0) {
                throw new InvalidParameterException(MMEConstants.MISSING_PARAMETER_SERVER_URL, "ServerURL parameter is null or empty");
            }
            Map<String, String> map = this.f23404270427;
            if (map == null || map.isEmpty()) {
                throw new InvalidParameterException(MMEConstants.MISSING_PARAMETER_CUSTOMLOG, "CustomLog parameter is null or empty");
            }
            αίαίίίί r3 = MMEController.access$getDelegate(this.f23504270427);
            List listEmptyList = CollectionsKt.emptyList();
            Map<String, String> map2 = this.f23404270427;
            String str2 = this.f232042704270427;
            String str3 = this.f2370427;
            Map<MMEConstants.DISCLOSURES, Boolean> map3 = this.f23604270427;
            MMEConstants.MLEventType mLEventType = this.f233042704270427;
            this.f23104270427042704270427 = 1;
            Object objM = r3.m(listEmptyList, map2, str2, str3, map3, mLEventType, this);
            int iM702041A041A041A = m702041A041A041A();
            int iM703041A041A041A = (iM702041A041A041A * (m703041A041A041A() + iM702041A041A041A)) % m701041A041A041A041A();
            return objM == coroutine_suspended ? coroutine_suspended : objM;
        }

        @Nullable
        /* JADX INFO: renamed from: Ѐ04000400ЀЀ04000400, reason: contains not printable characters */
        public final Object m7040400040004000400(@Nullable Continuation<? super Map<String, Object>> continuation) {
            C0141 c0141Create = create(continuation);
            int iM702041A041A041A = m702041A041A041A();
            if ((iM702041A041A041A * (m703041A041A041A() + iM702041A041A041A)) % m701041A041A041A041A() != 0) {
                int iM702041A041A041A2 = ((m702041A041A041A() + m703041A041A041A()) * m702041A041A041A()) % m701041A041A041A041A();
                m700041A041A041A041A();
            }
            return c0141Create.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MMEController$θθππθθπ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroid/content/Context;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class C0142 extends Lambda implements Function0<Context> {

        /* JADX INFO: renamed from: Ч0427042704270427ЧЧ, reason: contains not printable characters */
        public static final C0142 f2380427042704270427 = new C0142();

        public C0142() {
            super(0);
        }

        /* JADX INFO: renamed from: К041A041AК041A041AК, reason: contains not printable characters */
        public static int m705041A041A041A041A() {
            return 0;
        }

        /* JADX INFO: renamed from: К041AК041A041A041AК, reason: contains not printable characters */
        public static int m706041A041A041A041A() {
            return 2;
        }

        /* JADX INFO: renamed from: КК041AК041A041AК, reason: contains not printable characters */
        public static int m707041A041A041A() {
            return 82;
        }

        /* JADX INFO: renamed from: ККК041A041A041AК, reason: contains not printable characters */
        public static int m708041A041A041A() {
            return 1;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            Context contextM70904000400040004000400 = m70904000400040004000400();
            int iM707041A041A041A = m707041A041A041A();
            if ((iM707041A041A041A * (m708041A041A041A() + iM707041A041A041A)) % m706041A041A041A041A() != 0) {
                int iM707041A041A041A2 = m707041A041A041A();
                int iM708041A041A041A = (iM707041A041A041A2 * (m708041A041A041A() + iM707041A041A041A2)) % m706041A041A041A041A();
            }
            return contextM70904000400040004000400;
        }

        @NotNull
        /* JADX INFO: renamed from: Ѐ0400040004000400Ѐ0400, reason: contains not printable characters */
        public final Context m70904000400040004000400() {
            Context contextG = n0.u.a().g();
            int iM707041A041A041A = ((m707041A041A041A() + m708041A041A041A()) * m707041A041A041A()) % m706041A041A041A041A();
            int iM707041A041A041A2 = ((m707041A041A041A() + m708041A041A041A()) * m707041A041A041A()) % m706041A041A041A041A();
            m705041A041A041A041A();
            m705041A041A041A041A();
            return contextG;
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MMEController$θθππθππ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MMEController$whiteBoxDestroyItem$1", f = "MMEController.kt", i = {}, l = {934}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0143 extends SuspendLambda implements Function1<Continuation<? super String>, Object> {

        /* JADX INFO: renamed from: Ѵ047404740474Ѵ0474Ѵ, reason: contains not printable characters */
        public final /* synthetic */ WhiteboxPolicy[] f2390474047404740474;

        /* JADX INFO: renamed from: ѴѴ04740474Ѵ0474Ѵ, reason: contains not printable characters */
        public final /* synthetic */ String f241047404740474;

        /* JADX INFO: renamed from: ѴѴѴ0474Ѵ0474Ѵ, reason: contains not printable characters */
        public int f24204740474;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0143(String str, WhiteboxPolicy[] whiteboxPolicyArr, Continuation<? super C0143> continuation) {
            super(1, continuation);
            this.f241047404740474 = str;
            this.f2390474047404740474 = whiteboxPolicyArr;
        }

        /* JADX INFO: renamed from: Н041D041D041D041D041DН, reason: contains not printable characters */
        public static int m710041D041D041D041D041D() {
            return 2;
        }

        /* JADX INFO: renamed from: Н041DН041D041D041DН, reason: contains not printable characters */
        public static int m711041D041D041D041D() {
            return 0;
        }

        /* JADX INFO: renamed from: НН041D041D041D041DН, reason: contains not printable characters */
        public static int m712041D041D041D041D() {
            return 1;
        }

        /* JADX INFO: renamed from: ННН041D041D041DН, reason: contains not printable characters */
        public static int m713041D041D041D() {
            return 87;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            C0143 c0143 = MMEController.this.new C0143(this.f241047404740474, this.f2390474047404740474, continuation);
            int iM713041D041D041D = ((m713041D041D041D() + m712041D041D041D041D()) * m713041D041D041D()) % m710041D041D041D041D041D();
            m711041D041D041D041D();
            return c0143;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM713041D041D041D = m713041D041D041D();
            int iM712041D041D041D041D = (iM713041D041D041D * (m712041D041D041D041D() + iM713041D041D041D)) % m710041D041D041D041D041D();
            int iM713041D041D041D2 = m713041D041D041D();
            int iM712041D041D041D041D2 = (iM713041D041D041D2 * (m712041D041D041D041D() + iM713041D041D041D2)) % m710041D041D041D041D041D();
            return m7140408((Continuation) obj);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f24204740474;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ψψψψψψξ r6 = MMEController.access$getApiCore(MMEController.this);
                String str = this.f241047404740474;
                WhiteboxPolicy[] whiteboxPolicyArr = this.f2390474047404740474;
                WhiteboxPolicy[] whiteboxPolicyArr2 = (WhiteboxPolicy[]) Arrays.copyOf(whiteboxPolicyArr, whiteboxPolicyArr.length);
                this.f24204740474 = 1;
                return r6.Q(str, whiteboxPolicyArr2, this) == coroutine_suspended ? coroutine_suspended : MMEConstants.SUCCESS;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                int iM713041D041D041D = ((m713041D041D041D() + m712041D041D041D041D()) * m713041D041D041D()) % m710041D041D041D041D041D();
                m711041D041D041D041D();
                return MMEConstants.SUCCESS;
            }
            IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            int iM713041D041D041D2 = ((m713041D041D041D() + m712041D041D041D041D()) * m713041D041D041D()) % m710041D041D041D041D041D();
            m711041D041D041D041D();
            throw illegalStateException;
        }

        @Nullable
        /* JADX INFO: renamed from: Ј0408ЈЈЈЈЈ, reason: contains not printable characters */
        public final Object m7140408(@Nullable Continuation<? super String> continuation) {
            int iM713041D041D041D = m713041D041D041D();
            int iM712041D041D041D041D = (iM713041D041D041D * (m712041D041D041D041D() + iM713041D041D041D)) % m710041D041D041D041D041D();
            Object objInvokeSuspend = create(continuation).invokeSuspend(Unit.INSTANCE);
            int iM713041D041D041D2 = ((m713041D041D041D() + m712041D041D041D041D()) * m713041D041D041D()) % m710041D041D041D041D041D();
            m711041D041D041D041D();
            return objInvokeSuspend;
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MMEController$θθπππθπ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", "Lcom/inmobile/RootLog;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MMEController$getRootDetectionState$1", f = "MMEController.kt", i = {}, l = {802}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0144 extends SuspendLambda implements Function1<Continuation<? super RootLog>, Object> {

        /* JADX INFO: renamed from: Ч04270427ЧЧ04270427, reason: contains not printable characters */
        public int f2430427042704270427;

        /* JADX INFO: renamed from: Ч0427Ч0427Ч04270427, reason: contains not printable characters */
        public final /* synthetic */ boolean f2440427042704270427;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0144(boolean z, Continuation<? super C0144> continuation) {
            super(1, continuation);
            this.f2440427042704270427 = z;
        }

        /* JADX INFO: renamed from: К041A041AК041A041A041A, reason: contains not printable characters */
        public static int m715041A041A041A041A041A() {
            return 1;
        }

        /* JADX INFO: renamed from: К041AК041A041A041A041A, reason: contains not printable characters */
        public static int m716041A041A041A041A041A() {
            return 0;
        }

        /* JADX INFO: renamed from: КК041AК041A041A041A, reason: contains not printable characters */
        public static int m717041A041A041A041A() {
            return 61;
        }

        /* JADX INFO: renamed from: ККК041A041A041A041A, reason: contains not printable characters */
        public static int m718041A041A041A041A() {
            return 2;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            C0144 c0144 = MMEController.this.new C0144(this.f2440427042704270427, continuation);
            if (((m717041A041A041A041A() + m715041A041A041A041A041A()) * m717041A041A041A041A()) % m718041A041A041A041A() != m716041A041A041A041A041A()) {
                int iM717041A041A041A041A = m717041A041A041A041A();
                int iM715041A041A041A041A041A = (iM717041A041A041A041A * (m715041A041A041A041A041A() + iM717041A041A041A041A)) % m718041A041A041A041A();
            }
            return c0144;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM717041A041A041A041A = m717041A041A041A041A();
            int iM715041A041A041A041A041A = m715041A041A041A041A041A();
            int iM717041A041A041A041A2 = ((m717041A041A041A041A() + m715041A041A041A041A041A()) * m717041A041A041A041A()) % m718041A041A041A041A();
            m716041A041A041A041A041A();
            int iM717041A041A041A041A3 = ((iM717041A041A041A041A + iM715041A041A041A041A041A) * m717041A041A041A041A()) % m718041A041A041A041A();
            m716041A041A041A041A041A();
            return m71904000400040004000400((Continuation) obj);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f2430427042704270427;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ψψψψψψξ r4 = MMEController.access$getApiCore(MMEController.this);
                boolean z = this.f2440427042704270427;
                this.f2430427042704270427 = 1;
                Object objG = r4.G(z, this);
                return objG == coroutine_suspended ? coroutine_suspended : objG;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            int iM717041A041A041A041A = m717041A041A041A041A();
            int iM715041A041A041A041A041A = (iM717041A041A041A041A * (m715041A041A041A041A041A() + iM717041A041A041A041A)) % m718041A041A041A041A();
            int iM717041A041A041A041A2 = m717041A041A041A041A();
            int iM715041A041A041A041A041A2 = (iM717041A041A041A041A2 * (m715041A041A041A041A041A() + iM717041A041A041A041A2)) % m718041A041A041A041A();
            throw illegalStateException;
        }

        @Nullable
        /* JADX INFO: renamed from: Ѐ040004000400Ѐ04000400, reason: contains not printable characters */
        public final Object m71904000400040004000400(@Nullable Continuation<? super RootLog> continuation) {
            Object objInvokeSuspend = create(continuation).invokeSuspend(Unit.INSTANCE);
            int iM717041A041A041A041A = ((m717041A041A041A041A() + m715041A041A041A041A041A()) * m717041A041A041A041A()) % m718041A041A041A041A();
            m716041A041A041A041A041A();
            return objInvokeSuspend;
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MMEController$θπθθθππ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MMEController$requestListVersion$1", f = "MMEController.kt", i = {}, l = {697}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0145 extends SuspendLambda implements Function1<Continuation<? super String>, Object> {

        /* JADX INFO: renamed from: ЧЧ04270427042704270427, reason: contains not printable characters */
        public final /* synthetic */ String f24704270427042704270427;

        /* JADX INFO: renamed from: ЧЧЧ0427042704270427, reason: contains not printable characters */
        public int f2480427042704270427;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0145(String str, Continuation<? super C0145> continuation) {
            super(1, continuation);
            this.f24704270427042704270427 = str;
        }

        /* JADX INFO: renamed from: Н041D041DН041DНН, reason: contains not printable characters */
        public static int m720041D041D041D() {
            return 2;
        }

        /* JADX INFO: renamed from: Н041DНН041DНН, reason: contains not printable characters */
        public static int m721041D041D() {
            return 0;
        }

        /* JADX INFO: renamed from: НН041DН041DНН, reason: contains not printable characters */
        public static int m722041D041D() {
            return 1;
        }

        /* JADX INFO: renamed from: НННН041DНН, reason: contains not printable characters */
        public static int m723041D() {
            return 65;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            C0145 c0145 = MMEController.this.new C0145(this.f24704270427042704270427, continuation);
            int iM723041D = m723041D();
            int iM722041D041D = (iM723041D * (m722041D041D() + iM723041D)) % m720041D041D041D();
            return c0145;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM723041D = ((m723041D() + m722041D041D()) * m723041D()) % m720041D041D041D();
            m721041D041D();
            int iM723041D2 = ((m723041D() + m722041D041D()) * m723041D()) % m720041D041D041D();
            m721041D041D();
            return m7240400040004000400((Continuation) obj);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws InMobileFailedException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f2480427042704270427;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                int iM723041D = ((m723041D() + m722041D041D()) * m723041D()) % m720041D041D041D();
                m721041D041D();
                ψψψψψψξ r4 = MMEController.access$getApiCore(MMEController.this);
                String str = this.f24704270427042704270427;
                this.f2480427042704270427 = 1;
                obj = r4.j(str, this);
                int iM723041D2 = ((m723041D() + m722041D041D()) * m723041D()) % m720041D041D041D();
                m721041D041D();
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

        @Nullable
        /* JADX INFO: renamed from: ЀЀ0400Ѐ040004000400, reason: contains not printable characters */
        public final Object m7240400040004000400(@Nullable Continuation<? super String> continuation) {
            C0145 c0145Create = create(continuation);
            Unit unit = Unit.INSTANCE;
            int iM723041D = m723041D();
            int iM723041D2 = m723041D();
            int iM722041D041D = (iM723041D2 * (m722041D041D() + iM723041D2)) % m720041D041D041D();
            int iM722041D041D2 = ((iM723041D + m722041D041D()) * m723041D()) % m720041D041D041D();
            m721041D041D();
            return c0145Create.invokeSuspend(unit);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MMEController$θπθθπθπ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\u0010\u0000\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", "", "", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MMEController$doInitiate$1", f = "MMEController.kt", i = {}, l = {1275}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0146 extends SuspendLambda implements Function1<Continuation<? super Map<String, ?>>, Object> {

        /* JADX INFO: renamed from: Ч042704270427Ч0427Ч, reason: contains not printable characters */
        public final /* synthetic */ MMEController f2490427042704270427;

        /* JADX INFO: renamed from: Ч04270427Ч04270427Ч, reason: contains not printable characters */
        public final /* synthetic */ String f2500427042704270427;

        /* JADX INFO: renamed from: Ч0427Ч042704270427Ч, reason: contains not printable characters */
        public final /* synthetic */ String f2510427042704270427;

        /* JADX INFO: renamed from: Ч0427Ч0427Ч0427Ч, reason: contains not printable characters */
        public int f252042704270427;

        /* JADX INFO: renamed from: Ч0427ЧЧ04270427Ч, reason: contains not printable characters */
        public final /* synthetic */ byte[] f253042704270427;

        /* JADX INFO: renamed from: ЧЧ0427042704270427Ч, reason: contains not printable characters */
        public final /* synthetic */ String f2540427042704270427;

        /* JADX INFO: renamed from: ЧЧ04270427Ч0427Ч, reason: contains not printable characters */
        public final /* synthetic */ Application f255042704270427;

        /* JADX INFO: renamed from: ЧЧ0427Ч04270427Ч, reason: contains not printable characters */
        public final /* synthetic */ String f256042704270427;

        /* JADX INFO: renamed from: ЧЧЧ042704270427Ч, reason: contains not printable characters */
        public final /* synthetic */ Map<String, String> f257042704270427;

        /* JADX INFO: renamed from: ЧЧЧЧ04270427Ч, reason: contains not printable characters */
        public final /* synthetic */ String f25804270427;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0146(Application application, MMEController mMEController, String str, byte[] bArr, String str2, String str3, Map<String, String> map, String str4, String str5, Continuation<? super C0146> continuation) {
            super(1, continuation);
            this.f255042704270427 = application;
            this.f2490427042704270427 = mMEController;
            this.f25804270427 = str;
            this.f253042704270427 = bArr;
            this.f256042704270427 = str2;
            this.f2500427042704270427 = str3;
            this.f257042704270427 = map;
            this.f2510427042704270427 = str4;
            this.f2540427042704270427 = str5;
        }

        /* JADX INFO: renamed from: К041A041A041AКК041A, reason: contains not printable characters */
        public static int m725041A041A041A041A() {
            return 0;
        }

        /* JADX INFO: renamed from: К041AКК041AК041A, reason: contains not printable characters */
        public static int m726041A041A041A() {
            return 2;
        }

        /* JADX INFO: renamed from: КК041A041AКК041A, reason: contains not printable characters */
        public static int m727041A041A041A() {
            return 19;
        }

        /* JADX INFO: renamed from: КККК041AК041A, reason: contains not printable characters */
        public static int m728041A041A() {
            return 1;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            C0146 c0146 = new C0146(this.f255042704270427, this.f2490427042704270427, this.f25804270427, this.f253042704270427, this.f256042704270427, this.f2500427042704270427, this.f257042704270427, this.f2510427042704270427, this.f2540427042704270427, continuation);
            int iM727041A041A041A = ((m727041A041A041A() + m728041A041A()) * m727041A041A041A()) % m726041A041A041A();
            int iM727041A041A041A2 = ((m727041A041A041A() + m728041A041A()) * m727041A041A041A()) % m726041A041A041A();
            m725041A041A041A041A();
            m725041A041A041A041A();
            return c0146;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM727041A041A041A = m727041A041A041A();
            int iM727041A041A041A2 = ((m727041A041A041A() + m728041A041A()) * m727041A041A041A()) % m726041A041A041A();
            m725041A041A041A041A();
            int iM728041A041A = (iM727041A041A041A * (m728041A041A() + iM727041A041A041A)) % m726041A041A041A();
            return m729040004000400((Continuation) obj);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f252042704270427;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                int iM727041A041A041A = ((m727041A041A041A() + m728041A041A()) * m727041A041A041A()) % m726041A041A041A();
                m725041A041A041A041A();
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
            rrdmyaixwdidvtq.p0.h(this.f255042704270427);
            αίαίίίί r3 = MMEController.access$getDelegate(this.f2490427042704270427);
            String str = this.f25804270427;
            byte[] bArr = this.f253042704270427;
            String str2 = this.f256042704270427;
            String str3 = this.f2500427042704270427;
            Map<String, String> map = this.f257042704270427;
            String str4 = this.f2510427042704270427;
            String str5 = this.f2540427042704270427;
            this.f252042704270427 = 1;
            Object objK = r3.k(str, bArr, str2, str3, map, str4, str5, this);
            int iM727041A041A041A2 = m727041A041A041A();
            int iM728041A041A = (iM727041A041A041A2 * (m728041A041A() + iM727041A041A041A2)) % m726041A041A041A();
            return objK == coroutine_suspended ? coroutine_suspended : objK;
        }

        @Nullable
        /* JADX INFO: renamed from: ЀЀ0400ЀЀ04000400, reason: contains not printable characters */
        public final Object m729040004000400(@Nullable Continuation<? super Map<String, ?>> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MMEController$θπθπθθπ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MMEController$authenticate$1", f = "MMEController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0147 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: Ч0427Ч04270427ЧЧ, reason: contains not printable characters */
        public final /* synthetic */ f.d f260042704270427;

        /* JADX INFO: renamed from: ЧЧ042704270427ЧЧ, reason: contains not printable characters */
        public final /* synthetic */ f.a f261042704270427;

        /* JADX INFO: renamed from: ЧЧ0427Ч0427ЧЧ, reason: contains not printable characters */
        public int f26204270427;

        /* JADX INFO: renamed from: ЧЧЧ04270427ЧЧ, reason: contains not printable characters */
        public final /* synthetic */ r f26304270427;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0147(r rVar, f.d dVar, f.a aVar, Continuation<? super C0147> continuation) {
            super(1, continuation);
            this.f26304270427 = rVar;
            this.f260042704270427 = dVar;
            this.f261042704270427 = aVar;
        }

        /* JADX INFO: renamed from: К041A041A041AК041AК, reason: contains not printable characters */
        public static int m730041A041A041A041A() {
            return 0;
        }

        /* JADX INFO: renamed from: К041AКК041A041AК, reason: contains not printable characters */
        public static int m731041A041A041A() {
            return 2;
        }

        /* JADX INFO: renamed from: КК041A041AК041AК, reason: contains not printable characters */
        public static int m732041A041A041A() {
            return 36;
        }

        /* JADX INFO: renamed from: КККК041A041AК, reason: contains not printable characters */
        public static int m733041A041A() {
            return 1;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            C0147 c0147 = MMEController.this.new C0147(this.f26304270427, this.f260042704270427, this.f261042704270427, continuation);
            int iM732041A041A041A = ((m732041A041A041A() + m733041A041A()) * m732041A041A041A()) % m731041A041A041A();
            m730041A041A041A041A();
            return c0147;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM732041A041A041A = m732041A041A041A();
            if ((iM732041A041A041A * (m733041A041A() + iM732041A041A041A)) % m731041A041A041A() != 0) {
                int iM732041A041A041A2 = m732041A041A041A();
                int iM733041A041A = (iM732041A041A041A2 * (m733041A041A() + iM732041A041A041A2)) % m731041A041A041A();
            }
            return m7340400040004000400((Continuation) obj);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f26204270427 != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ψψψψψψξ r6 = MMEController.access$getApiCore(MMEController.this);
            r rVar = this.f26304270427;
            int iM732041A041A041A = (m732041A041A041A() + m733041A041A()) * m732041A041A041A();
            int iM731041A041A041A = m731041A041A041A();
            int iM732041A041A041A2 = ((m732041A041A041A() + m733041A041A()) * m732041A041A041A()) % m731041A041A041A();
            m730041A041A041A041A();
            int i = iM732041A041A041A % iM731041A041A041A;
            m730041A041A041A041A();
            r6.s(rVar, this.f260042704270427, this.f261042704270427);
            return Unit.INSTANCE;
        }

        @Nullable
        /* JADX INFO: renamed from: ЀЀ040004000400Ѐ0400, reason: contains not printable characters */
        public final Object m7340400040004000400(@Nullable Continuation<? super Unit> continuation) {
            C0147 c0147Create = create(continuation);
            Unit unit = Unit.INSTANCE;
            int iM732041A041A041A = ((m732041A041A041A() + m733041A041A()) * m732041A041A041A()) % m731041A041A041A();
            m730041A041A041A041A();
            return c0147Create.invokeSuspend(unit);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MMEController$θπθπθππ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MMEController$whiteBoxCreateItem$1", f = "MMEController.kt", i = {}, l = {862}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0148 extends SuspendLambda implements Function1<Continuation<? super String>, Object> {

        /* JADX INFO: renamed from: Ѵ0474047404740474ѴѴ, reason: contains not printable characters */
        public int f2640474047404740474;

        /* JADX INFO: renamed from: Ѵ04740474ѴѴ0474Ѵ, reason: contains not printable characters */
        public final /* synthetic */ WhiteboxPolicy[] f265047404740474;

        /* JADX INFO: renamed from: Ѵ0474ѴѴѴ0474Ѵ, reason: contains not printable characters */
        public final /* synthetic */ String f26604740474;

        /* JADX INFO: renamed from: ѴѴ0474ѴѴ0474Ѵ, reason: contains not printable characters */
        public final /* synthetic */ byte[] f26704740474;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0148(String str, byte[] bArr, WhiteboxPolicy[] whiteboxPolicyArr, Continuation<? super C0148> continuation) {
            super(1, continuation);
            this.f26604740474 = str;
            this.f26704740474 = bArr;
            this.f265047404740474 = whiteboxPolicyArr;
        }

        /* JADX INFO: renamed from: Н041D041DН041D041DН, reason: contains not printable characters */
        public static int m735041D041D041D041D() {
            return 2;
        }

        /* JADX INFO: renamed from: Н041DНН041D041DН, reason: contains not printable characters */
        public static int m736041D041D041D() {
            return 0;
        }

        /* JADX INFO: renamed from: НН041DН041D041DН, reason: contains not printable characters */
        public static int m737041D041D041D() {
            return 1;
        }

        /* JADX INFO: renamed from: НННН041D041DН, reason: contains not printable characters */
        public static int m738041D041D() {
            return 37;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            C0148 c0148 = MMEController.this.new C0148(this.f26604740474, this.f26704740474, this.f265047404740474, continuation);
            int iM738041D041D = m738041D041D();
            int iM737041D041D041D = (iM738041D041D * (m737041D041D041D() + iM738041D041D)) % m735041D041D041D041D();
            int iM738041D041D2 = ((m738041D041D() + m737041D041D041D()) * m738041D041D()) % m735041D041D041D041D();
            m736041D041D041D();
            return c0148;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM738041D041D = ((m738041D041D() + m737041D041D041D()) * m738041D041D()) % m735041D041D041D041D();
            m736041D041D041D();
            int iM738041D041D2 = ((m738041D041D() + m737041D041D041D()) * m738041D041D()) % m735041D041D041D041D();
            m736041D041D041D();
            return m73904000400040004000400((Continuation) obj);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f2640474047404740474;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return MMEConstants.STORAGE_TYPE_SSE;
            }
            ResultKt.throwOnFailure(obj);
            int iM738041D041D = ((m738041D041D() + m737041D041D041D()) * m738041D041D()) % m735041D041D041D041D();
            m736041D041D041D();
            ψψψψψψξ r7 = MMEController.access$getApiCore(MMEController.this);
            String str = this.f26604740474;
            byte[] bArr = this.f26704740474;
            WhiteboxPolicy[] whiteboxPolicyArr = this.f265047404740474;
            WhiteboxPolicy[] whiteboxPolicyArr2 = (WhiteboxPolicy[]) Arrays.copyOf(whiteboxPolicyArr, whiteboxPolicyArr.length);
            this.f2640474047404740474 = 1;
            return r7.M(str, bArr, whiteboxPolicyArr2, this) == coroutine_suspended ? coroutine_suspended : MMEConstants.STORAGE_TYPE_SSE;
        }

        @Nullable
        /* JADX INFO: renamed from: ЀЀ04000400040004000400, reason: contains not printable characters */
        public final Object m73904000400040004000400(@Nullable Continuation<? super String> continuation) {
            C0148 c0148Create = create(continuation);
            Unit unit = Unit.INSTANCE;
            if (((m738041D041D() + m737041D041D041D()) * m738041D041D()) % m735041D041D041D041D() != m736041D041D041D()) {
                int iM738041D041D = ((m738041D041D() + m737041D041D041D()) * m738041D041D()) % m735041D041D041D041D();
                m736041D041D041D();
            }
            return c0148Create.invokeSuspend(unit);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MMEController$θπθππθπ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", "Lcom/inmobile/MalwareLog;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MMEController$getMalwareDetectionState$1", f = "MMEController.kt", i = {}, l = {838}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0149 extends SuspendLambda implements Function1<Continuation<? super MalwareLog>, Object> {

        /* JADX INFO: renamed from: Ч0427ЧЧЧ04270427, reason: contains not printable characters */
        public int f269042704270427;

        public C0149(Continuation<? super C0149> continuation) {
            super(1, continuation);
        }

        /* JADX INFO: renamed from: К041A041A041AК041A041A, reason: contains not printable characters */
        public static int m740041A041A041A041A041A() {
            return 0;
        }

        /* JADX INFO: renamed from: К041AКК041A041A041A, reason: contains not printable characters */
        public static int m741041A041A041A041A() {
            return 2;
        }

        /* JADX INFO: renamed from: КК041A041AК041A041A, reason: contains not printable characters */
        public static int m742041A041A041A041A() {
            return 52;
        }

        /* JADX INFO: renamed from: КККК041A041A041A, reason: contains not printable characters */
        public static int m743041A041A041A() {
            return 1;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            C0149 c0149 = MMEController.this.new C0149(continuation);
            int iM742041A041A041A041A = ((m742041A041A041A041A() + m743041A041A041A()) * m742041A041A041A041A()) % m741041A041A041A041A();
            m740041A041A041A041A041A();
            return c0149;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM742041A041A041A041A = ((m742041A041A041A041A() + m743041A041A041A()) * m742041A041A041A041A()) % m741041A041A041A041A();
            m740041A041A041A041A041A();
            return m7440400040004000400((Continuation) obj);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f269042704270427;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                int iM742041A041A041A041A = ((m742041A041A041A041A() + m743041A041A041A()) * m742041A041A041A041A()) % m741041A041A041A041A();
                m740041A041A041A041A041A();
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            MMEController mMEController = MMEController.this;
            int iM742041A041A041A041A2 = ((m742041A041A041A041A() + m743041A041A041A()) * m742041A041A041A041A()) % m741041A041A041A041A();
            m740041A041A041A041A041A();
            ψψψψψψξ r5 = MMEController.access$getApiCore(mMEController);
            this.f269042704270427 = 1;
            Object objB = r5.b(this);
            return objB == coroutine_suspended ? coroutine_suspended : objB;
        }

        @Nullable
        /* JADX INFO: renamed from: ЀЀ04000400Ѐ04000400, reason: contains not printable characters */
        public final Object m7440400040004000400(@Nullable Continuation<? super MalwareLog> continuation) {
            int iM742041A041A041A041A = m742041A041A041A041A();
            int iM743041A041A041A = (iM742041A041A041A041A * (m743041A041A041A() + iM742041A041A041A041A)) % m741041A041A041A041A();
            int iM742041A041A041A041A2 = m742041A041A041A041A();
            int iM743041A041A041A2 = (iM742041A041A041A041A2 * (m743041A041A041A() + iM742041A041A041A041A2)) % m741041A041A041A041A();
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MMEController$θππθθππ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010$\u0010\u0000\u001aD\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00040\u0004\u0018\u0001 \u0003* \u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00050\u0001H\u008a@"}, d2 = {"<anonymous>", "", "", "kotlin.jvm.PlatformType", "", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MMEController$unregister$1", f = "MMEController.kt", i = {}, l = {243}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0150 extends SuspendLambda implements Function1<Continuation<? super Map<String, Object>>, Object> {

        /* JADX INFO: renamed from: ѴѴ0474Ѵ0474ѴѴ, reason: contains not printable characters */
        public final /* synthetic */ String f27204740474;

        /* JADX INFO: renamed from: ѴѴѴѴ0474ѴѴ, reason: contains not printable characters */
        public int f2730474;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0150(String str, Continuation<? super C0150> continuation) {
            super(1, continuation);
            this.f27204740474 = str;
        }

        /* JADX INFO: renamed from: Н041D041DНН041DН, reason: contains not printable characters */
        public static int m745041D041D041D() {
            return 0;
        }

        /* JADX INFO: renamed from: Н041DННН041DН, reason: contains not printable characters */
        public static int m746041D041D() {
            return 1;
        }

        /* JADX INFO: renamed from: НН041DНН041DН, reason: contains not printable characters */
        public static int m747041D041D() {
            return 2;
        }

        /* JADX INFO: renamed from: ННННН041DН, reason: contains not printable characters */
        public static int m748041D() {
            return 74;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            if (((m748041D() + m746041D041D()) * m748041D()) % m747041D041D() != m745041D041D041D()) {
                int iM748041D = m748041D();
                int iM746041D041D = (iM748041D * (m746041D041D() + iM748041D)) % m747041D041D();
            }
            return MMEController.this.new C0150(this.f27204740474, continuation);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            if (((m748041D() + m746041D041D()) * m748041D()) % m747041D041D() != m745041D041D041D()) {
                int iM748041D = m748041D();
                int iM746041D041D = (iM748041D * (m746041D041D() + iM748041D)) % m747041D041D();
            }
            return m7490400040004000400((Continuation) obj);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            int iM748041D = m748041D();
            int iM746041D041D = (iM748041D * (m746041D041D() + iM748041D)) % m747041D041D();
            int iM748041D2 = ((m748041D() + m746041D041D()) * m748041D()) % m747041D041D();
            m745041D041D041D();
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f2730474;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                αίαίίίί r4 = MMEController.access$getDelegate(MMEController.this);
                String str = this.f27204740474;
                this.f2730474 = 1;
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

        @Nullable
        /* JADX INFO: renamed from: ЀЀЀ0400040004000400, reason: contains not printable characters */
        public final Object m7490400040004000400(@Nullable Continuation<? super Map<String, Object>> continuation) {
            C0150 c0150Create = create(continuation);
            Unit unit = Unit.INSTANCE;
            if (((m748041D() + m746041D041D()) * m748041D()) % m747041D041D() != m745041D041D041D()) {
                int iM748041D = ((m748041D() + m746041D041D()) * m748041D()) % m747041D041D();
                m745041D041D041D();
            }
            return c0150Create.invokeSuspend(unit);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MMEController$θππθπθπ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010$\u0010\u0000\u001aD\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00040\u0004\u0018\u0001 \u0003* \u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00050\u0001H\u008a@"}, d2 = {"<anonymous>", "", "", "kotlin.jvm.PlatformType", "", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MMEController$doSendLogs$1", f = "MMEController.kt", i = {}, l = {508}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0151 extends SuspendLambda implements Function1<Continuation<? super Map<String, Object>>, Object> {

        /* JADX INFO: renamed from: Ч042704270427ЧЧ0427, reason: contains not printable characters */
        public final /* synthetic */ String f2740427042704270427;

        /* JADX INFO: renamed from: Ч04270427Ч0427Ч0427, reason: contains not printable characters */
        public final /* synthetic */ String f2750427042704270427;

        /* JADX INFO: renamed from: Ч0427Ч04270427Ч0427, reason: contains not printable characters */
        public final /* synthetic */ MMEConstants.MLEventType f2760427042704270427;

        /* JADX INFO: renamed from: Ч0427ЧЧ0427Ч0427, reason: contains not printable characters */
        public final /* synthetic */ List<String> f277042704270427;

        /* JADX INFO: renamed from: ЧЧ04270427ЧЧ0427, reason: contains not printable characters */
        public int f278042704270427;

        /* JADX INFO: renamed from: ЧЧ0427Ч0427Ч0427, reason: contains not printable characters */
        public final /* synthetic */ Map<String, String> f279042704270427;

        /* JADX INFO: renamed from: ЧЧЧ04270427Ч0427, reason: contains not printable characters */
        public final /* synthetic */ Map<MMEConstants.DISCLOSURES, Boolean> f280042704270427;

        /* JADX INFO: renamed from: ЧЧЧЧ0427Ч0427, reason: contains not printable characters */
        public final /* synthetic */ MMEController f28104270427;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0151(String str, MMEController mMEController, List<String> list, Map<String, String> map, String str2, Map<MMEConstants.DISCLOSURES, Boolean> map2, MMEConstants.MLEventType mLEventType, Continuation<? super C0151> continuation) {
            super(1, continuation);
            this.f2740427042704270427 = str;
            this.f28104270427 = mMEController;
            this.f277042704270427 = list;
            this.f279042704270427 = map;
            this.f2750427042704270427 = str2;
            this.f280042704270427 = map2;
            this.f2760427042704270427 = mLEventType;
        }

        /* JADX INFO: renamed from: К041A041A041A041AК041A, reason: contains not printable characters */
        public static int m750041A041A041A041A041A() {
            return 1;
        }

        /* JADX INFO: renamed from: К041AККК041A041A, reason: contains not printable characters */
        public static int m751041A041A041A() {
            return 0;
        }

        /* JADX INFO: renamed from: КК041A041A041AК041A, reason: contains not printable characters */
        public static int m752041A041A041A041A() {
            return 76;
        }

        /* JADX INFO: renamed from: ККККК041A041A, reason: contains not printable characters */
        public static int m753041A041A() {
            return 2;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            C0151 c0151 = new C0151(this.f2740427042704270427, this.f28104270427, this.f277042704270427, this.f279042704270427, this.f2750427042704270427, this.f280042704270427, this.f2760427042704270427, continuation);
            int iM752041A041A041A041A = m752041A041A041A041A();
            if ((iM752041A041A041A041A * (m750041A041A041A041A041A() + iM752041A041A041A041A)) % m753041A041A() != 0) {
                int iM752041A041A041A041A2 = m752041A041A041A041A();
                int iM750041A041A041A041A041A = (iM752041A041A041A041A2 * (m750041A041A041A041A041A() + iM752041A041A041A041A2)) % m753041A041A();
            }
            return c0151;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            if (((m752041A041A041A041A() + m750041A041A041A041A041A()) * m752041A041A041A041A()) % m753041A041A() != m751041A041A041A()) {
                int iM752041A041A041A041A = ((m752041A041A041A041A() + m750041A041A041A041A041A()) * m752041A041A041A041A()) % m753041A041A();
                m751041A041A041A();
            }
            return m754040004000400((Continuation) obj);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws InvalidParameterException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f278042704270427;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            String str = this.f2740427042704270427;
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
            αίαίίίί r3 = MMEController.access$getDelegate(this.f28104270427);
            List<String> listEmptyList = this.f277042704270427;
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            Map<String, String> map = this.f279042704270427;
            String str2 = this.f2750427042704270427;
            String str3 = this.f2740427042704270427;
            Map<MMEConstants.DISCLOSURES, Boolean> map2 = this.f280042704270427;
            MMEConstants.MLEventType mLEventType = this.f2760427042704270427;
            this.f278042704270427 = 1;
            Object objM = r3.m(listEmptyList, map, str2, str3, map2, mLEventType, this);
            return objM == coroutine_suspended ? coroutine_suspended : objM;
        }

        @Nullable
        /* JADX INFO: renamed from: ЀЀЀ0400Ѐ04000400, reason: contains not printable characters */
        public final Object m754040004000400(@Nullable Continuation<? super Map<String, Object>> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MMEController$θπππθθπ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/inmobile/sse/MMECommon;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class C0152 extends Lambda implements Function0<αίαίίίί> {

        /* JADX INFO: renamed from: ЧЧЧЧЧ0427Ч, reason: contains not printable characters */
        public static final C0152 f2820427;

        static {
            if (((m757041A041A041A041A() + m758041A()) * m757041A041A041A041A()) % m756041A041A() != m755041A041A041A041A041A()) {
                int iM757041A041A041A041A = ((m757041A041A041A041A() + m758041A()) * m757041A041A041A041A()) % m756041A041A();
                m755041A041A041A041A041A();
            }
            f2820427 = new C0152();
        }

        public C0152() {
            super(0);
        }

        /* JADX INFO: renamed from: К041A041A041A041A041AК, reason: contains not printable characters */
        public static int m755041A041A041A041A041A() {
            return 0;
        }

        /* JADX INFO: renamed from: К041AКККК041A, reason: contains not printable characters */
        public static int m756041A041A() {
            return 2;
        }

        /* JADX INFO: renamed from: КК041A041A041A041AК, reason: contains not printable characters */
        public static int m757041A041A041A041A() {
            return 62;
        }

        /* JADX INFO: renamed from: КККККК041A, reason: contains not printable characters */
        public static int m758041A() {
            return 1;
        }

        @NotNull
        /* JADX INFO: renamed from: ЀЀЀЀЀ04000400, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public final αίαίίίί invoke() {
            n0.d dVar = n0.u;
            if (((m757041A041A041A041A() + m758041A()) * m757041A041A041A041A()) % m756041A041A() != m755041A041A041A041A041A()) {
                int iM757041A041A041A041A = ((m757041A041A041A041A() + m758041A()) * m757041A041A041A041A()) % m756041A041A();
                m755041A041A041A041A041A();
            }
            return dVar.a().m();
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MMEController$θπππθππ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MMEController$whiteBoxReadItem$1", f = "MMEController.kt", i = {}, l = {886}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0153 extends SuspendLambda implements Function1<Continuation<? super byte[]>, Object> {

        /* JADX INFO: renamed from: Ѵ04740474Ѵ04740474Ѵ, reason: contains not printable characters */
        public final /* synthetic */ WhiteboxPolicy[] f2830474047404740474;

        /* JADX INFO: renamed from: ѴѴ0474Ѵ04740474Ѵ, reason: contains not printable characters */
        public final /* synthetic */ String f285047404740474;

        /* JADX INFO: renamed from: ѴѴѴѴ04740474Ѵ, reason: contains not printable characters */
        public int f28604740474;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0153(String str, WhiteboxPolicy[] whiteboxPolicyArr, Continuation<? super C0153> continuation) {
            super(1, continuation);
            this.f285047404740474 = str;
            this.f2830474047404740474 = whiteboxPolicyArr;
        }

        /* JADX INFO: renamed from: Н041D041DННН041D, reason: contains not printable characters */
        public static int m760041D041D041D() {
            return 0;
        }

        /* JADX INFO: renamed from: Н041DНННН041D, reason: contains not printable characters */
        public static int m761041D041D() {
            return 1;
        }

        /* JADX INFO: renamed from: НН041DННН041D, reason: contains not printable characters */
        public static int m762041D041D() {
            return 2;
        }

        /* JADX INFO: renamed from: НННННН041D, reason: contains not printable characters */
        public static int m763041D() {
            return 73;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            C0153 c0153 = MMEController.this.new C0153(this.f285047404740474, this.f2830474047404740474, continuation);
            int iM763041D = m763041D();
            int iM761041D041D = (iM763041D * (m761041D041D() + iM763041D)) % m762041D041D();
            return c0153;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM763041D = m763041D();
            int iM761041D041D = (iM763041D * (m761041D041D() + iM763041D)) % m762041D041D();
            Object objM7640408 = m7640408((Continuation) obj);
            int iM763041D2 = m763041D();
            int iM761041D041D2 = (iM763041D2 * (m761041D041D() + iM763041D2)) % m762041D041D();
            return objM7640408;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f28604740474;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                int iM763041D = m763041D();
                int iM761041D041D = (iM763041D * (m761041D041D() + iM763041D)) % m762041D041D();
                int iM763041D2 = m763041D();
                int iM761041D041D2 = (iM763041D2 * (m761041D041D() + iM763041D2)) % m762041D041D();
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            ψψψψψψξ r6 = MMEController.access$getApiCore(MMEController.this);
            String str = this.f285047404740474;
            WhiteboxPolicy[] whiteboxPolicyArr = this.f2830474047404740474;
            WhiteboxPolicy[] whiteboxPolicyArr2 = (WhiteboxPolicy[]) Arrays.copyOf(whiteboxPolicyArr, whiteboxPolicyArr.length);
            this.f28604740474 = 1;
            Object objN = r6.N(str, whiteboxPolicyArr2, this);
            return objN == coroutine_suspended ? coroutine_suspended : objN;
        }

        @Nullable
        /* JADX INFO: renamed from: ЈЈ0408ЈЈЈЈ, reason: contains not printable characters */
        public final Object m7640408(@Nullable Continuation<? super byte[]> continuation) {
            C0153 c0153Create = create(continuation);
            int iM763041D = ((m763041D() + m761041D041D()) * m763041D()) % m762041D041D();
            int iM763041D2 = ((m763041D() + m761041D041D()) * m763041D()) % m762041D041D();
            m760041D041D041D();
            m760041D041D041D();
            return c0153Create.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MMEController$θππππθπ, reason: from Kotlin metadata */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.inmobile.MMEController$getUbaInstanceInternal$1$1", f = "MMEController.kt", i = {}, l = {InMobileRootLogCallback.f6004420442}, m = "invokeSuspend", n = {}, s = {})
    public static final class p0 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: ЧЧ04270427Ч04270427, reason: contains not printable characters */
        public int f2870427042704270427;

        public p0(Continuation<? super p0> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: КК041A041A041A041A041A, reason: contains not printable characters */
        public static int m765041A041A041A041A041A() {
            return 56;
        }

        /* JADX INFO: renamed from: Н041D041DНННН, reason: contains not printable characters */
        public static int m766041D041D() {
            return 2;
        }

        /* JADX INFO: renamed from: Н041DННННН, reason: contains not printable characters */
        public static int m767041D() {
            return 0;
        }

        /* JADX INFO: renamed from: НН041DНННН, reason: contains not printable characters */
        public static int m768041D() {
            return 1;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            int iM765041A041A041A041A041A = ((m765041A041A041A041A041A() + m768041D()) * m765041A041A041A041A041A()) % m766041D041D();
            m767041D();
            p0 p0Var = new p0(continuation);
            int iM765041A041A041A041A041A2 = m765041A041A041A041A041A();
            int iM768041D = (iM765041A041A041A041A041A2 * (m768041D() + iM765041A041A041A041A041A2)) % m766041D041D();
            return p0Var;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            Object objM769040004000400 = m769040004000400((kotlinx.coroutines.p0) obj, (Continuation) obj2);
            int iM765041A041A041A041A041A = m765041A041A041A041A041A();
            if ((iM765041A041A041A041A041A * (m768041D() + iM765041A041A041A041A041A)) % m766041D041D() != 0) {
                int iM765041A041A041A041A041A2 = m765041A041A041A041A041A();
                int iM768041D = (iM765041A041A041A041A041A2 * (m768041D() + iM765041A041A041A041A041A2)) % m766041D041D();
            }
            return objM769040004000400;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f2870427042704270427;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                q0 q0Var = q0.a;
                this.f2870427042704270427 = 1;
                if (q0Var.b("a_apiStatsMMEControllerGetUbaInstance", this) == coroutine_suspended) {
                    int iM765041A041A041A041A041A = m765041A041A041A041A041A();
                    int iM768041D = (iM765041A041A041A041A041A * (m768041D() + iM765041A041A041A041A041A)) % m766041D041D();
                    int iM765041A041A041A041A041A2 = ((m765041A041A041A041A041A() + m768041D()) * m765041A041A041A041A041A()) % m766041D041D();
                    m767041D();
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

        @Nullable
        /* JADX INFO: renamed from: ЀЀЀЀ040004000400, reason: contains not printable characters */
        public final Object m769040004000400(@NotNull kotlinx.coroutines.p0 p0Var, @Nullable Continuation<? super Unit> continuation) {
            int iM765041A041A041A041A041A = ((m765041A041A041A041A041A() + m768041D()) * m765041A041A041A041A041A()) % m766041D041D();
            m767041D();
            int iM765041A041A041A041A041A2 = ((m765041A041A041A041A041A() + m768041D()) * m765041A041A041A041A041A()) % m766041D041D();
            m767041D();
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    static {
        int i = f1970476047604760476;
        if (((f19604760476047604760476 + i) * i) % f195041A != f194041A041A) {
            f1970476047604760476 = m653041A();
            f194041A041A = 16;
        }
        Object obj = new Object();
        int i2 = f1970476047604760476;
        if ((i2 * (f19604760476047604760476 + i2)) % f195041A != 0) {
            f1970476047604760476 = m653041A();
            f194041A041A = m653041A();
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
        int i = f1970476047604760476;
        int iM654041A = i * (m654041A() + i);
        int iM652041A041A = m652041A041A();
        int i2 = f1970476047604760476;
        if ((i2 * (f19604760476047604760476 + i2)) % f195041A != 0) {
            f1970476047604760476 = m653041A();
            f194041A041A = 97;
        }
        if (iM654041A % iM652041A041A != 0) {
            f1970476047604760476 = m653041A();
            f194041A041A = 40;
        }
        return apiCore;
    }

    public static final /* synthetic */ αίαίίίί access$getDelegate(MMEController mMEController) {
        if (((m653041A() + f19604760476047604760476) * m653041A()) % f195041A != m65504760476047604760476()) {
            int i = f1970476047604760476;
            if ((i * (f19604760476047604760476 + i)) % f195041A != 0) {
                f1970476047604760476 = m653041A();
                f194041A041A = m653041A();
            }
            f1970476047604760476 = m653041A();
            f194041A041A = 38;
        }
        return mMEController.getDelegate();
    }

    public static final /* synthetic */ Object access$getLockUba$cp() {
        int i = f1970476047604760476;
        if ((i * (f19604760476047604760476 + i)) % f195041A != 0) {
            f1970476047604760476 = m653041A();
            f194041A041A = m653041A();
        }
        Object obj = lockUba;
        int i2 = f1970476047604760476;
        if (((f19604760476047604760476 + i2) * i2) % m652041A041A() != f194041A041A) {
            f1970476047604760476 = m653041A();
            f194041A041A = m653041A();
        }
        return obj;
    }

    private final void doGetPendingMessagesFromServer(String uID, String serverURL, InMobileCallback<List<InAuthenticateMessage>> callback) {
        kotlinx.coroutines.p0 p0Var = this.scope;
        int i = f1970476047604760476;
        if ((i * (f19604760476047604760476 + i)) % f195041A != 0) {
            f1970476047604760476 = 70;
            f194041A041A = m653041A();
        }
        C0135 c0135 = new C0135(uID, serverURL, null);
        int i2 = f1970476047604760476;
        if ((i2 * (f19604760476047604760476 + i2)) % m652041A041A() != 0) {
            f1970476047604760476 = m653041A();
            f194041A041A = m653041A();
        }
        rrdmyaixwdidvtq.p0.i(p0Var, "3008", "MMEController:getPendingMessagesFromServer:", callback, c0135);
    }

    public static /* synthetic */ void doGetPendingMessagesFromServer$default(MMEController mMEController, String str, String str2, InMobileCallback inMobileCallback, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        int i2 = f1970476047604760476;
        if ((i2 * (f19604760476047604760476 + i2)) % f195041A != 0) {
            f1970476047604760476 = m653041A();
            f194041A041A = m653041A();
        }
        int i3 = f1970476047604760476;
        if (((f19604760476047604760476 + i3) * i3) % f195041A != f194041A041A) {
            f1970476047604760476 = m653041A();
            f194041A041A = m653041A();
        }
        mMEController.doGetPendingMessagesFromServer(str, str2, inMobileCallback);
    }

    private final void doInitiate(Application application, String accountGUID, String advertisingID, String applicationID, Map<String, String> customMap, String deviceToken, byte[] serverKeysMessage, String serverUrl, InMobileCallback<Map<String, Object>> callback) {
        String str;
        kotlinx.coroutines.p0 p0Var = this.scope;
        if (advertisingID == null || customMap == null || deviceToken == null) {
            if (((m653041A() + f19604760476047604760476) * m653041A()) % f195041A != f194041A041A) {
                f1970476047604760476 = 8;
                f194041A041A = 1;
            }
            str = "a_apiStatsInitiateOverloads";
        } else {
            str = "a_apiStatsInitiate";
        }
        C0146 c0146 = new C0146(application, this, accountGUID, serverKeysMessage, applicationID, advertisingID, customMap, serverUrl, deviceToken, null);
        int i = f1970476047604760476;
        if ((i * (m654041A() + i)) % f195041A != 0) {
            f1970476047604760476 = m653041A();
            f194041A041A = m653041A();
        }
        rrdmyaixwdidvtq.p0.i(p0Var, "7000", str, callback, c0146);
    }

    private final void doSendCustomLog(Map<String, String> customLogMap, String transactionId, String serverURL, Map<MMEConstants.DISCLOSURES, Boolean> disclosureMap, MMEConstants.MLEventType eventType, InMobileStringObjectMapCallback callback) {
        kotlinx.coroutines.p0 p0Var = this.scope;
        String str = transactionId == null ? "a_apiStatsSendLogsCustomOverloads" : "a_apiStatsMmeControllerSendCustomLogs";
        C0141 c0141 = new C0141(serverURL, customLogMap, this, transactionId, disclosureMap, eventType, null);
        int i = f1970476047604760476;
        if ((i * (f19604760476047604760476 + i)) % f195041A != 0) {
            f1970476047604760476 = m653041A();
            f194041A041A = 54;
        }
        rrdmyaixwdidvtq.p0.i(p0Var, "7003", str, callback, c0141);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void doSendCustomLog$default(MMEController mMEController, Map map, String str, String str2, Map map2, MMEConstants.MLEventType mLEventType, InMobileStringObjectMapCallback inMobileStringObjectMapCallback, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        int i2 = i & 8;
        int i3 = f1970476047604760476;
        if ((i3 * (m654041A() + i3)) % f195041A != 0) {
            f1970476047604760476 = m653041A();
            f194041A041A = m653041A();
        }
        if (i2 != 0) {
            map2 = null;
        }
        int i4 = i & 16;
        int i5 = f1970476047604760476;
        if (((f19604760476047604760476 + i5) * i5) % f195041A != m65504760476047604760476()) {
            f1970476047604760476 = m653041A();
            f194041A041A = 79;
        }
        if (i4 != 0) {
            mLEventType = null;
        }
        mMEController.doSendCustomLog(map, str, str2, map2, mLEventType, inMobileStringObjectMapCallback);
    }

    private final void doSendLogs(List<String> logSelectionList, Map<String, String> customMap, String transactionId, String serverURL, Map<MMEConstants.DISCLOSURES, Boolean> disclosureMap, MMEConstants.MLEventType eventType, InMobileStringObjectMapCallback callback) {
        kotlinx.coroutines.p0 p0Var = this.scope;
        String str = (logSelectionList == null || customMap == null || transactionId == null) ? "a_apiStatsSendLogsOverloads" : "a_apiStatsMmeControllerSendLogs";
        int i = f1970476047604760476;
        if (((f19604760476047604760476 + i) * i) % f195041A != f194041A041A) {
            f1970476047604760476 = 65;
            f194041A041A = 71;
        }
        C0151 c0151 = new C0151(serverURL, this, logSelectionList, customMap, transactionId, disclosureMap, eventType, null);
        int i2 = f1970476047604760476;
        if (((f19604760476047604760476 + i2) * i2) % m652041A041A() != f194041A041A) {
            f1970476047604760476 = 31;
            f194041A041A = 44;
        }
        rrdmyaixwdidvtq.p0.i(p0Var, "7002", str, callback, c0151);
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
        int i2 = f1970476047604760476;
        if (((f19604760476047604760476 + i2) * i2) % f195041A != m65504760476047604760476()) {
            f1970476047604760476 = 78;
            f194041A041A = m653041A();
            int i3 = f1970476047604760476;
            if ((i3 * (m654041A() + i3)) % f195041A != 0) {
                f1970476047604760476 = 0;
                f194041A041A = m653041A();
            }
        }
        mMEController.doSendLogs(list, map, str, str2, map2, mLEventType, inMobileStringObjectMapCallback);
    }

    private final ψψψψψψξ getApiCore() {
        int i = f1970476047604760476;
        if (((f19604760476047604760476 + i) * i) % f195041A != f194041A041A) {
            f1970476047604760476 = 4;
            f194041A041A = 20;
        }
        return (ψψψψψψξ) this.apiCore.getValue();
    }

    private final Context getContext() {
        int i = f1970476047604760476;
        if ((i * (f19604760476047604760476 + i)) % f195041A != 0) {
            f1970476047604760476 = m653041A();
            f19604760476047604760476 = 59;
        }
        int i2 = f1970476047604760476;
        if (((f19604760476047604760476 + i2) * i2) % f195041A != m65504760476047604760476()) {
            f1970476047604760476 = 56;
            f19604760476047604760476 = 30;
        }
        return (Context) this.context.getValue();
    }

    private final αίαίίίί getDelegate() {
        αίαίίίί r2 = (αίαίίίί) this.delegate.getValue();
        if (((m653041A() + f19604760476047604760476) * m653041A()) % f195041A != m65504760476047604760476()) {
            f1970476047604760476 = m653041A();
            f194041A041A = m653041A();
        }
        return r2;
    }

    @NotNull
    public static final MMEController getInstance() {
        MMEController companion = INSTANCE.getInstance();
        int i = f1970476047604760476;
        int i2 = f19604760476047604760476;
        int i3 = f195041A;
        int i4 = ((i + i2) * i) % i3;
        int i5 = f194041A041A;
        if (i4 != i5) {
            if (((i2 + i) * i) % i3 != i5) {
                f1970476047604760476 = 52;
                f194041A041A = 37;
            }
            f1970476047604760476 = m653041A();
            f194041A041A = 63;
        }
        return companion;
    }

    @JvmStatic
    @Nullable
    public static final Uba getUbaInstance() throws SDKLicenseException, SdkNotRegisteredException, PackageManager.NameNotFoundException, UbaUrlNotSetException {
        Uba ubaInstance = INSTANCE.getUbaInstance();
        int i = f1970476047604760476;
        if (((f19604760476047604760476 + i) * i) % f195041A != f194041A041A) {
            f1970476047604760476 = m653041A();
            f194041A041A = 89;
        }
        return ubaInstance;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void sendCustomLog$default(MMEController mMEController, Map map, String str, String str2, Map map2, InMobileStringObjectMapCallback inMobileStringObjectMapCallback, int i, Object obj) {
        int i2 = i & 1;
        int i3 = f1970476047604760476;
        if ((i3 * (f19604760476047604760476 + i3)) % f195041A != 0) {
            f1970476047604760476 = m653041A();
            f194041A041A = m653041A();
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
        int i4 = f1970476047604760476;
        if (((f19604760476047604760476 + i4) * i4) % f195041A != m65504760476047604760476()) {
            f1970476047604760476 = 52;
            f194041A041A = m653041A();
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
        int i2 = f1970476047604760476;
        int i3 = f19604760476047604760476;
        int i4 = f195041A;
        int i5 = ((i2 + i3) * i2) % i4;
        int i6 = f194041A041A;
        if (i5 != i6) {
            if (((i3 + i2) * i2) % i4 != i6) {
                f1970476047604760476 = m653041A();
                f194041A041A = m653041A();
            }
            f1970476047604760476 = 48;
            f194041A041A = 58;
        }
        mMEController.sendLogs(list, map, str, str2, map2, mLEventType, inMobileStringObjectMapCallback);
    }

    /* JADX INFO: renamed from: К041AК041AККК, reason: contains not printable characters */
    public static int m652041A041A() {
        return 2;
    }

    /* JADX INFO: renamed from: КК041AКККК, reason: contains not printable characters */
    public static int m653041A() {
        return 28;
    }

    /* JADX INFO: renamed from: ККК041AККК, reason: contains not printable characters */
    public static int m654041A() {
        return 1;
    }

    /* JADX INFO: renamed from: Ѷ0476Ѷ0476047604760476, reason: contains not printable characters */
    public static int m65504760476047604760476() {
        return 0;
    }

    public final void authenticate(@NotNull Application application, @NotNull r activity, @NotNull f.d promptInfo, @NotNull f.a callback) throws InMobileException {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(promptInfo, "promptInfo");
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i = f1970476047604760476;
        if ((i * (f19604760476047604760476 + i)) % f195041A != 0) {
            f1970476047604760476 = 29;
            f194041A041A = 87;
        }
        rrdmyaixwdidvtq.p0.g("7018", "a_apiStatsMMEControllerauthenticate", new C0147(activity, promptInfo, callback, null));
    }

    public final void getLocalModelState(@NotNull InMobileLocalModelLogCallback callback) {
        int i = f1970476047604760476;
        if (((f19604760476047604760476 + i) * i) % f195041A != f194041A041A) {
            f1970476047604760476 = 80;
            f194041A041A = 55;
        }
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (((m653041A() + f19604760476047604760476) * m653041A()) % f195041A != f194041A041A) {
            f1970476047604760476 = m653041A();
            f194041A041A = 63;
        }
        getLocalModelState(callback);
    }

    public final void getMalwareDetectionState(@NotNull InMobileMalwareLogCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i = f1970476047604760476;
        if ((i * (f19604760476047604760476 + i)) % f195041A != 0) {
            f1970476047604760476 = 91;
            f194041A041A = 1;
        }
        rrdmyaixwdidvtq.p0.i(this.scope, "7008", "a_apiStatsMmeControllerGetMalwareDetection", callback, new C0149(null));
    }

    public final void getPendingMessagesFromServer(@NotNull String serverURL, @NotNull InMobileCallback<List<InAuthenticateMessage>> callback) {
        Intrinsics.checkNotNullParameter(serverURL, "serverURL");
        int i = f1970476047604760476;
        int i2 = f19604760476047604760476;
        int i3 = (i + i2) * i;
        if ((i * (i2 + i)) % f195041A != 0) {
            f1970476047604760476 = m653041A();
            f194041A041A = m653041A();
        }
        if (i3 % f195041A != f194041A041A) {
            f1970476047604760476 = m653041A();
            f194041A041A = m653041A();
        }
        Intrinsics.checkNotNullParameter(callback, "callback");
        doGetPendingMessagesFromServer(null, serverURL, callback);
    }

    public final void getRootDetectionState(@NotNull InMobileRootLogCallback callback) {
        int i = f1970476047604760476;
        if ((i * (f19604760476047604760476 + i)) % f195041A != 0) {
            f1970476047604760476 = m653041A();
            int iM653041A = m653041A();
            f194041A041A = iM653041A;
            int i2 = f1970476047604760476;
            if (((f19604760476047604760476 + i2) * i2) % f195041A != iM653041A) {
                f1970476047604760476 = 36;
                f194041A041A = 3;
            }
        }
        Intrinsics.checkNotNullParameter(callback, "callback");
        getRootDetectionState(false, callback);
    }

    @Nullable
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

    public final void initiate(@NotNull Application application, @NotNull String accountGUID, @NotNull byte[] serverKeysMessage, @Nullable String applicationID, @NotNull String serverURL, @NotNull InMobileStringObjectMapCallback callback) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(accountGUID, "accountGUID");
        Intrinsics.checkNotNullParameter(serverKeysMessage, "serverKeysMessage");
        Intrinsics.checkNotNullParameter(serverURL, "serverURL");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (((f1970476047604760476 + m654041A()) * f1970476047604760476) % m652041A041A() != f194041A041A) {
            f1970476047604760476 = 86;
            f194041A041A = m653041A();
        }
        doInitiate(application, accountGUID, null, applicationID, null, null, serverKeysMessage, serverURL, callback);
    }

    public final void requestListUpdate(@NotNull List<String> requestSelectionList, @NotNull String serverURL, @NotNull InMobileStringObjectMapCallback callback) {
        int i = f1970476047604760476;
        if ((i * (f19604760476047604760476 + i)) % f195041A != 0) {
            f1970476047604760476 = m653041A();
            f194041A041A = 68;
        }
        Intrinsics.checkNotNullParameter(requestSelectionList, "requestSelectionList");
        Intrinsics.checkNotNullParameter(serverURL, "serverURL");
        if (((m653041A() + f19604760476047604760476) * m653041A()) % f195041A != f194041A041A) {
            f1970476047604760476 = m653041A();
            f194041A041A = m653041A();
        }
        Intrinsics.checkNotNullParameter(callback, "callback");
        requestListUpdate(requestSelectionList, null, serverURL, callback);
    }

    @NotNull
    public final String requestListVersion(@NotNull String signatureFile) throws InMobileException {
        Intrinsics.checkNotNullParameter(signatureFile, "signatureFile");
        C0145 c0145 = new C0145(signatureFile, null);
        int i = f1970476047604760476;
        if (((f19604760476047604760476 + i) * i) % f195041A != f194041A041A) {
            f1970476047604760476 = m653041A();
            f194041A041A = 21;
        }
        return (String) rrdmyaixwdidvtq.p0.g("7004", "a_apiStatsMmeControllerRequestListVersion", c0145);
    }

    public final void sendCustomLog(@Nullable Map<String, String> customLogMap, @Nullable String serverURL, @NotNull InMobileStringObjectMapCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i = f1970476047604760476;
        if (((f19604760476047604760476 + i) * i) % f195041A != f194041A041A) {
            f1970476047604760476 = m653041A();
            f194041A041A = 34;
        }
        doSendCustomLog$default(this, customLogMap, null, serverURL, null, null, callback, 26, null);
    }

    public final void sendCustomerResponse(@NotNull String response, @NotNull InAuthenticateMessage inAuthenticateMessage, @NotNull String serverURL, @NotNull InMobileCallback<Map<String, Object>> callback) {
        if (((f1970476047604760476 + m654041A()) * f1970476047604760476) % f195041A != f194041A041A) {
            f1970476047604760476 = m653041A();
            f194041A041A = m653041A();
        }
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(inAuthenticateMessage, "inAuthenticateMessage");
        Intrinsics.checkNotNullParameter(serverURL, "serverURL");
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i = f1970476047604760476;
        if ((i * (f19604760476047604760476 + i)) % f195041A != 0) {
            f1970476047604760476 = m653041A();
            f194041A041A = m653041A();
        }
        sendCustomerResponse(response, inAuthenticateMessage, serverURL, null, null, callback);
    }

    public final void sendLogs(@Nullable String serverURL, @NotNull InMobileStringObjectMapCallback callback) {
        int i = f1970476047604760476;
        if ((i * (f19604760476047604760476 + i)) % m652041A041A() != 0) {
            f1970476047604760476 = 52;
            f194041A041A = m653041A();
        }
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i2 = f1970476047604760476;
        if (((f19604760476047604760476 + i2) * i2) % f195041A != f194041A041A) {
            f1970476047604760476 = m653041A();
            f194041A041A = m653041A();
        }
        doSendLogs$default(this, null, null, null, serverURL, null, null, callback, 55, null);
    }

    public final void unregister(@Nullable Context context, @NotNull String serverURL, @NotNull InMobileStringObjectMapCallback callback) {
        Intrinsics.checkNotNullParameter(serverURL, "serverURL");
        if (((f1970476047604760476 + m654041A()) * f1970476047604760476) % f195041A != f194041A041A) {
            f1970476047604760476 = m653041A();
            f194041A041A = 66;
        }
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i = f1970476047604760476;
        if (((f19604760476047604760476 + i) * i) % f195041A != f194041A041A) {
            f1970476047604760476 = 71;
            f194041A041A = m653041A();
        }
        rrdmyaixwdidvtq.p0.h(context);
        unregister(serverURL, callback);
    }

    public final void updateDeviceToken(@Nullable String deviceToken, @Nullable String serverURL, @NotNull InMobileCallback<Map<String, Object>> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        kotlinx.coroutines.p0 p0Var = this.scope;
        int i = f1970476047604760476;
        if (((f19604760476047604760476 + i) * i) % f195041A != f194041A041A) {
            f1970476047604760476 = 13;
            f194041A041A = m653041A();
        }
        rrdmyaixwdidvtq.p0.i(p0Var, "3008", "MMEController:updateDeviceToken:", callback, new C0138(deviceToken, serverURL, null));
    }

    @NotNull
    public final String whiteBoxCreateItem(@NotNull String filename, @NotNull byte[] data, @NotNull WhiteboxPolicy... policies) throws InMobileException {
        Intrinsics.checkNotNullParameter(filename, "filename");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(policies, "policies");
        C0148 c0148 = new C0148(filename, data, policies, null);
        int i = f1970476047604760476;
        if (((f19604760476047604760476 + i) * i) % f195041A != f194041A041A) {
            int iM653041A = m653041A();
            f1970476047604760476 = iM653041A;
            f194041A041A = 80;
            if ((iM653041A * (f19604760476047604760476 + iM653041A)) % f195041A != 0) {
                f1970476047604760476 = m653041A();
                f194041A041A = m653041A();
            }
        }
        return (String) rrdmyaixwdidvtq.p0.g("7011", "a_apiStatsMMEControllerwhiteBoxCreateItem", c0148);
    }

    @NotNull
    public final String whiteBoxDestroyItem(@NotNull String filename, @NotNull WhiteboxPolicy... policies) throws InMobileException {
        Intrinsics.checkNotNullParameter(filename, "filename");
        Intrinsics.checkNotNullParameter(policies, "policies");
        return (String) rrdmyaixwdidvtq.p0.g("7014", "a_apiStatsMMEControllerwhiteBoxDestroyItem", new C0143(filename, policies, null));
    }

    @NotNull
    public final byte[] whiteBoxReadItem(@NotNull String filename, @NotNull WhiteboxPolicy... policies) throws InMobileException {
        int i = f1970476047604760476;
        if ((i * (f19604760476047604760476 + i)) % f195041A != 0) {
            f1970476047604760476 = m653041A();
            f194041A041A = 18;
        }
        Intrinsics.checkNotNullParameter(filename, "filename");
        Intrinsics.checkNotNullParameter(policies, "policies");
        byte[] bArr = (byte[]) rrdmyaixwdidvtq.p0.g("7012", "a_apiStatsMMEControllerwhiteBoxReadItem", new C0153(filename, policies, null));
        int i2 = f1970476047604760476;
        if ((i2 * (f19604760476047604760476 + i2)) % f195041A != 0) {
            f1970476047604760476 = 6;
            f194041A041A = m653041A();
        }
        return bArr;
    }

    @NotNull
    public final String whiteBoxUpdateItem(@NotNull String filename, @NotNull byte[] data, @NotNull WhiteboxPolicy... policies) throws InMobileException {
        Intrinsics.checkNotNullParameter(filename, "filename");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(policies, "policies");
        int i = f1970476047604760476;
        if (((f19604760476047604760476 + i) * i) % m652041A041A() != f194041A041A) {
            f1970476047604760476 = 83;
            f194041A041A = 12;
        }
        return (String) rrdmyaixwdidvtq.p0.g("7013", "a_apiStatsMMEControllerwhiteBoxUpdateItem", new C0136(filename, data, policies, null));
    }

    public MMEController(@NotNull kotlinx.coroutines.p0 p0Var) {
        Intrinsics.checkNotNullParameter(p0Var, "scope");
        this.scope = p0Var;
        this.context = LazyKt.lazy(C0142.f2380427042704270427);
        this.apiCore = LazyKt.lazy(C0137.f21604270427);
        this.delegate = LazyKt.lazy(C0152.f2820427);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void sendCustomLog$default(MMEController mMEController, Map map, String str, String str2, Map map2, MMEConstants.MLEventType mLEventType, InMobileStringObjectMapCallback inMobileStringObjectMapCallback, int i, Object obj) {
        if ((i & 1) != 0) {
            map = null;
        }
        if ((i & 2) != 0) {
            str = null;
        }
        int i2 = f1970476047604760476;
        if ((i2 * (f19604760476047604760476 + i2)) % f195041A != 0) {
            f1970476047604760476 = m653041A();
            f194041A041A = m653041A();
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
        int i3 = f1970476047604760476;
        if (((f19604760476047604760476 + i3) * i3) % f195041A != f194041A041A) {
            f1970476047604760476 = 71;
            f194041A041A = m653041A();
        }
        mMEController.sendCustomLog(map, str, str2, map2, mLEventType, inMobileStringObjectMapCallback);
    }

    public final void getLocalModelState(@NotNull MMEConstants.MLEventType eventType, @NotNull InMobileLocalModelLogCallback callback) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        int i = f1970476047604760476;
        if ((i * (f19604760476047604760476 + i)) % m652041A041A() != 0) {
            f1970476047604760476 = m653041A();
            f194041A041A = 89;
        }
        Intrinsics.checkNotNullParameter(callback, "callback");
        kotlinx.coroutines.p0 p0Var = this.scope;
        int i2 = f1970476047604760476;
        if ((i2 * (f19604760476047604760476 + i2)) % f195041A != 0) {
            f1970476047604760476 = m653041A();
            f194041A041A = m653041A();
        }
        rrdmyaixwdidvtq.p0.i(p0Var, "6027", "a_apiStatsGetLocalModelState", callback, new C0139(eventType, null));
    }

    public final void getPendingMessagesFromServer(@NotNull String uID, @NotNull String serverURL, @NotNull InMobileCallback<List<InAuthenticateMessage>> callback) {
        int i = f1970476047604760476;
        if (((f19604760476047604760476 + i) * i) % f195041A != f194041A041A) {
            f1970476047604760476 = m653041A();
            f194041A041A = 76;
        }
        Intrinsics.checkNotNullParameter(uID, "uID");
        Intrinsics.checkNotNullParameter(serverURL, "serverURL");
        Intrinsics.checkNotNullParameter(callback, "callback");
        doGetPendingMessagesFromServer(uID, serverURL, callback);
        int i2 = f1970476047604760476;
        if ((i2 * (f19604760476047604760476 + i2)) % f195041A != 0) {
            f1970476047604760476 = m653041A();
            f194041A041A = m653041A();
        }
    }

    public final void getRootDetectionState(boolean findHiddenBinaries, @NotNull InMobileRootLogCallback callback) {
        int i = f1970476047604760476;
        if (((f19604760476047604760476 + i) * i) % f195041A != m65504760476047604760476()) {
            f1970476047604760476 = 25;
            f194041A041A = m653041A();
        }
        Intrinsics.checkNotNullParameter(callback, "callback");
        rrdmyaixwdidvtq.p0.i(this.scope, "7007", "a_apiStatsgetRootDetectionState", callback, new C0144(findHiddenBinaries, null));
        int i2 = f1970476047604760476;
        if (((f19604760476047604760476 + i2) * i2) % f195041A != f194041A041A) {
            f1970476047604760476 = m653041A();
            f194041A041A = m653041A();
        }
    }

    public final void initiate(@NotNull Application application, @NotNull String accountGUID, @NotNull byte[] serverKeysMessage, @Nullable String applicationID, @Nullable String advertisingID, @NotNull String serverURL, @Nullable String deviceToken, @NotNull InMobileCallback<Map<String, Object>> callback) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(accountGUID, "accountGUID");
        Intrinsics.checkNotNullParameter(serverKeysMessage, "serverKeysMessage");
        Intrinsics.checkNotNullParameter(serverURL, "serverURL");
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i = f1970476047604760476;
        if (((f19604760476047604760476 + i) * i) % f195041A != f194041A041A) {
            int iM653041A = m653041A();
            f1970476047604760476 = iM653041A;
            if ((iM653041A * (f19604760476047604760476 + iM653041A)) % f195041A != 0) {
                f1970476047604760476 = 19;
                f194041A041A = 11;
            }
            f194041A041A = m653041A();
        }
        doInitiate(application, accountGUID, advertisingID, applicationID, null, deviceToken, serverKeysMessage, serverURL, callback);
    }

    public final void requestListUpdate(@NotNull List<String> requestSelectionList, @Nullable String deltaVersion, @NotNull String serverURL, @NotNull InMobileStringObjectMapCallback callback) {
        Intrinsics.checkNotNullParameter(requestSelectionList, "requestSelectionList");
        Intrinsics.checkNotNullParameter(serverURL, "serverURL");
        int i = f1970476047604760476;
        if ((i * (f19604760476047604760476 + i)) % m652041A041A() != 0) {
            f1970476047604760476 = 46;
            f194041A041A = 78;
        }
        Intrinsics.checkNotNullParameter(callback, "callback");
        kotlinx.coroutines.p0 p0Var = this.scope;
        String str = deltaVersion == null ? "a_apiStatsrequestListUpdateOverloads" : "a_apiStatsMmeControllerRequestListUpdate";
        C0134 c0134 = new C0134(requestSelectionList, deltaVersion, serverURL, null);
        int i2 = f1970476047604760476;
        if ((i2 * (f19604760476047604760476 + i2)) % m652041A041A() != 0) {
            f1970476047604760476 = 36;
            f194041A041A = m653041A();
        }
        rrdmyaixwdidvtq.p0.i(p0Var, "7005", str, callback, c0134);
    }

    public final void sendCustomLog(@Nullable Map<String, String> customLogMap, @Nullable String transactionId, @Nullable String serverURL, @NotNull InMobileStringObjectMapCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i = f1970476047604760476;
        int i2 = f19604760476047604760476;
        int i3 = (i + i2) * i;
        int i4 = f195041A;
        if (i3 % i4 != f194041A041A) {
            f1970476047604760476 = 25;
            f194041A041A = 81;
            if (((i2 + 25) * 25) % i4 != 81) {
                f1970476047604760476 = 41;
                f194041A041A = m653041A();
            }
        }
        doSendCustomLog$default(this, customLogMap, transactionId, serverURL, null, null, callback, 24, null);
    }

    public final void sendCustomerResponse(@NotNull String response, @NotNull InAuthenticateMessage inAuthenticateMessage, @NotNull String serverURL, @Nullable String eventId, @Nullable String priority, @NotNull InMobileCallback<Map<String, Object>> callback) {
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(inAuthenticateMessage, "inAuthenticateMessage");
        Intrinsics.checkNotNullParameter(serverURL, "serverURL");
        Intrinsics.checkNotNullParameter(callback, "callback");
        kotlinx.coroutines.p0 p0Var = this.scope;
        C0140 c0140 = new C0140(response, inAuthenticateMessage, serverURL, eventId, priority, null);
        int iM654041A = f1970476047604760476 + m654041A();
        int i = f1970476047604760476;
        int i2 = f195041A;
        int i3 = (iM654041A * i) % i2;
        int i4 = f194041A041A;
        if (i3 != i4) {
            if (((f19604760476047604760476 + i) * i) % i2 != i4) {
                f1970476047604760476 = 35;
                f194041A041A = 9;
            }
            f1970476047604760476 = m653041A();
            f194041A041A = m653041A();
        }
        rrdmyaixwdidvtq.p0.i(p0Var, "3001", "MMEController:sendCustomerResponse:", callback, c0140);
    }

    public final void sendLogs(@Nullable String transactionId, @Nullable String serverURL, @NotNull InMobileStringObjectMapCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i = f1970476047604760476;
        if ((i * (f19604760476047604760476 + i)) % f195041A != 0) {
            f1970476047604760476 = 53;
            f194041A041A = m653041A();
        }
        doSendLogs$default(this, null, null, transactionId, serverURL, null, null, callback, 51, null);
        if (((m653041A() + f19604760476047604760476) * m653041A()) % f195041A != f194041A041A) {
            f1970476047604760476 = m653041A();
            f194041A041A = m653041A();
        }
    }

    @Deprecated(message = "Prefer the overload providing Context", replaceWith = @ReplaceWith(expression = "unregister(context, callback)", imports = {}))
    public final void unregister(@NotNull String serverURL, @NotNull InMobileStringObjectMapCallback callback) {
        Intrinsics.checkNotNullParameter(serverURL, "serverURL");
        Intrinsics.checkNotNullParameter(callback, "callback");
        kotlinx.coroutines.p0 p0Var = this.scope;
        if (((m653041A() + f19604760476047604760476) * m653041A()) % f195041A != m65504760476047604760476()) {
            f1970476047604760476 = m653041A();
            f194041A041A = m653041A();
        }
        C0150 c0150 = new C0150(serverURL, null);
        if (((m653041A() + m654041A()) * m653041A()) % f195041A != f194041A041A) {
            f1970476047604760476 = 90;
            f194041A041A = m653041A();
        }
        rrdmyaixwdidvtq.p0.i(p0Var, "7001", "a_apiStatsMMEControllerUnregister", callback, c0150);
    }

    public /* synthetic */ MMEController(kotlinx.coroutines.p0 p0Var, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? kotlinx.coroutines.q0.a(g1.a().plus(b3.b((f2) null, 1, (Object) null))) : p0Var);
    }

    public final void initiate(@NotNull Application application, @NotNull String accountGUID, @NotNull byte[] serverKeysMessage, @Nullable String applicationID, @Nullable String advertisingID, @Nullable Map<String, String> customMap, @NotNull String serverURL, @NotNull InMobileStringObjectMapCallback callback) {
        int i = f1970476047604760476;
        if (((f19604760476047604760476 + i) * i) % f195041A != f194041A041A) {
            f1970476047604760476 = m653041A();
            f194041A041A = 94;
        }
        if (((f1970476047604760476 + m654041A()) * f1970476047604760476) % f195041A != f194041A041A) {
            f1970476047604760476 = m653041A();
            f194041A041A = 91;
        }
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(accountGUID, "accountGUID");
        Intrinsics.checkNotNullParameter(serverKeysMessage, "serverKeysMessage");
        Intrinsics.checkNotNullParameter(serverURL, "serverURL");
        Intrinsics.checkNotNullParameter(callback, "callback");
        doInitiate(application, accountGUID, advertisingID, applicationID, customMap, null, serverKeysMessage, serverURL, callback);
    }

    public final void sendCustomLog(@Nullable Map<String, String> customLogMap, @Nullable String transactionId, @Nullable String serverURL, @Nullable Map<MMEConstants.DISCLOSURES, Boolean> disclosureMap, @NotNull InMobileStringObjectMapCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i = f1970476047604760476;
        if (((f19604760476047604760476 + i) * i) % f195041A != f194041A041A) {
            f1970476047604760476 = 11;
            f194041A041A = 40;
        }
        doSendCustomLog$default(this, customLogMap, transactionId, serverURL, disclosureMap, null, callback, 16, null);
    }

    public final void sendCustomerResponse(@NotNull String response, @NotNull InAuthenticateMessage inAuthenticateMessage, @NotNull String serverURL, @Nullable Map<String, String> customMap, @Nullable String eventId, @Nullable String priority, @NotNull InMobileCallback<Map<String, Object>> callback) {
        int i = f1970476047604760476;
        if (((f19604760476047604760476 + i) * i) % f195041A != f194041A041A) {
            f1970476047604760476 = m653041A();
            f194041A041A = m653041A();
        }
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(inAuthenticateMessage, "inAuthenticateMessage");
        Intrinsics.checkNotNullParameter(serverURL, "serverURL");
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i2 = f1970476047604760476;
        if (((f19604760476047604760476 + i2) * i2) % f195041A != f194041A041A) {
            f1970476047604760476 = m653041A();
            f194041A041A = 27;
        }
        sendCustomerResponse(response, inAuthenticateMessage, serverURL, eventId, priority, callback);
    }

    public final void sendLogs(@Nullable List<String> logSelectionList, @Nullable String serverURL, @NotNull InMobileStringObjectMapCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i = f1970476047604760476;
        if (((f19604760476047604760476 + i) * i) % m652041A041A() != f194041A041A) {
            f1970476047604760476 = m653041A();
            f194041A041A = 82;
        }
        int i2 = f1970476047604760476;
        if (((f19604760476047604760476 + i2) * i2) % f195041A != f194041A041A) {
            f1970476047604760476 = m653041A();
            f194041A041A = 92;
        }
        doSendLogs$default(this, logSelectionList, null, null, serverURL, null, null, callback, 54, null);
    }

    public final void initiate(@NotNull Application application, @NotNull String accountGUID, @NotNull byte[] serverKeysMessage, @Nullable String applicationID, @Nullable String advertisingID, @Nullable Map<String, String> customMap, @NotNull String serverURL, @Nullable String deviceToken, @NotNull InMobileCallback<Map<String, Object>> callback) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(accountGUID, "accountGUID");
        Intrinsics.checkNotNullParameter(serverKeysMessage, "serverKeysMessage");
        Intrinsics.checkNotNullParameter(serverURL, "serverURL");
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i = f1970476047604760476;
        if ((i * (f19604760476047604760476 + i)) % f195041A != 0) {
            f1970476047604760476 = 96;
            f194041A041A = m653041A();
        }
        doInitiate(application, accountGUID, advertisingID, applicationID, customMap, deviceToken, serverKeysMessage, serverURL, callback);
    }

    public final void sendCustomLog(@Nullable Map<String, String> customLogMap, @Nullable String transactionId, @Nullable String serverURL, @Nullable Map<MMEConstants.DISCLOSURES, Boolean> disclosureMap, @Nullable MMEConstants.MLEventType eventType, @NotNull InMobileStringObjectMapCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i = f1970476047604760476;
        if (((f19604760476047604760476 + i) * i) % f195041A != f194041A041A) {
            f1970476047604760476 = m653041A();
            f194041A041A = 68;
        }
        if (((f1970476047604760476 + m654041A()) * f1970476047604760476) % f195041A != f194041A041A) {
            f1970476047604760476 = 22;
            f194041A041A = m653041A();
        }
        doSendCustomLog(customLogMap, transactionId, serverURL, disclosureMap, eventType, callback);
    }

    public final void sendLogs(@Nullable List<String> logSelectionList, @Nullable String transactionId, @Nullable String serverURL, @NotNull InMobileStringObjectMapCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i = f1970476047604760476;
        if (((f19604760476047604760476 + i) * i) % f195041A != f194041A041A) {
            f1970476047604760476 = 62;
            f194041A041A = 92;
            if (((m653041A() + f19604760476047604760476) * m653041A()) % f195041A != f194041A041A) {
                f1970476047604760476 = m653041A();
                f194041A041A = m653041A();
            }
        }
        doSendLogs$default(this, logSelectionList, null, transactionId, serverURL, null, null, callback, 50, null);
    }

    public final void initiate(@NotNull Application application, @NotNull String accountGUID, @NotNull byte[] serverKeysMessage, @Nullable String applicationID, @Nullable Map<String, String> customMap, @NotNull String serverURL, @NotNull InMobileStringObjectMapCallback callback) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(accountGUID, "accountGUID");
        Intrinsics.checkNotNullParameter(serverKeysMessage, "serverKeysMessage");
        Intrinsics.checkNotNullParameter(serverURL, "serverURL");
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i = f1970476047604760476;
        int i2 = f19604760476047604760476;
        int i3 = ((i + i2) * i) % f195041A;
        if (((i2 + i) * i) % m652041A041A() != m65504760476047604760476()) {
            f1970476047604760476 = m653041A();
            f194041A041A = m653041A();
        }
        if (i3 != f194041A041A) {
            f1970476047604760476 = 6;
            f194041A041A = m653041A();
        }
        doInitiate(application, accountGUID, null, applicationID, customMap, null, serverKeysMessage, serverURL, callback);
    }

    public final void sendLogs(@Nullable List<String> logSelectionList, @Nullable Map<String, String> customMap, @Nullable String transactionId, @Nullable String serverURL, @NotNull InMobileStringObjectMapCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        int iM653041A = m653041A();
        if ((iM653041A * (f19604760476047604760476 + iM653041A)) % f195041A != 0) {
            f1970476047604760476 = 31;
            f194041A041A = m653041A();
        }
        doSendLogs$default(this, logSelectionList, customMap, transactionId, serverURL, null, null, callback, 48, null);
    }

    public final void sendLogs(@Nullable List<String> logSelectionList, @Nullable Map<String, String> customMap, @Nullable String transactionId, @Nullable String serverURL, @Nullable Map<MMEConstants.DISCLOSURES, Boolean> disclosureMap, @NotNull InMobileStringObjectMapCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i = f1970476047604760476;
        if (((f19604760476047604760476 + i) * i) % f195041A != f194041A041A) {
            f1970476047604760476 = 99;
            f194041A041A = m653041A();
        }
        doSendLogs$default(this, logSelectionList, customMap, transactionId, serverURL, disclosureMap, null, callback, 32, null);
    }

    public final void sendLogs(@Nullable List<String> logSelectionList, @Nullable Map<String, String> customMap, @Nullable String transactionId, @Nullable String serverURL, @Nullable Map<MMEConstants.DISCLOSURES, Boolean> disclosureMap, @Nullable MMEConstants.MLEventType eventType, @NotNull InMobileStringObjectMapCallback callback) {
        int i = f1970476047604760476;
        if ((i * (f19604760476047604760476 + i)) % f195041A != 0) {
            f1970476047604760476 = m653041A();
            f194041A041A = m653041A();
        }
        Intrinsics.checkNotNullParameter(callback, "callback");
        doSendLogs(logSelectionList, customMap, transactionId, serverURL, disclosureMap, eventType, callback);
    }
}
