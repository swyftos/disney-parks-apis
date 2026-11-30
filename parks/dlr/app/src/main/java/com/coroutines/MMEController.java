package com.coroutines;

import android.app.Application;
import android.content.Context;
import android.content.pm.PackageManager;
import androidx.fragment.app.r;
import com.coroutines.uba.Uba;
import com.coroutines.uba.UbaUrlNotSetException;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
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

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u0082\u00012\u00020\u0001:\u0002\u0082\u0001B\u0013\b\u0000\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J}\u0010\u0015\u001a\u00020\u00142\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00072\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\t2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016Jg\u0010\u0018\u001a\u00020\u00142\u0014\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u00072\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\t2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J9\u0010\u001d\u001a\u00020\u00142\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u00072\u0012\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u00060\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u007f\u0010(\u001a\u00020\u00142\b\u0010 \u001a\u0004\u0018\u00010\u001f2\u0006\u0010!\u001a\u00020\u00072\b\u0010\"\u001a\u0004\u0018\u00010\u00072\b\u0010#\u001a\u0004\u0018\u00010\u00072\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t2\b\u0010$\u001a\u0004\u0018\u00010\u00072\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020\u00072\u0018\u0010\u0013\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\t0\u001bH\u0002¢\u0006\u0004\b(\u0010)J\u0011\u0010-\u001a\u0004\u0018\u00010*H\u0000¢\u0006\u0004\b+\u0010,J?\u0010.\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u00072\u0006\u0010&\u001a\u00020%2\b\u0010#\u001a\u0004\u0018\u00010\u00072\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b.\u0010/J_\u0010.\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u00072\u0006\u0010&\u001a\u00020%2\b\u0010#\u001a\u0004\u0018\u00010\u00072\b\u0010\"\u001a\u0004\u0018\u00010\u00072\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b.\u00100JU\u0010.\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u00072\u0006\u0010&\u001a\u00020%2\b\u0010#\u001a\u0004\u0018\u00010\u00072\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b.\u00101J\u001f\u00102\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b2\u00103J'\u00102\u001a\u00020\u00142\b\u00105\u001a\u0004\u0018\u0001042\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b2\u00106J\u001f\u00107\u001a\u00020\u00142\b\u0010\f\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b7\u00103J)\u00107\u001a\u00020\u00142\b\u0010\u000b\u001a\u0004\u0018\u00010\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b7\u00108J/\u00107\u001a\u00020\u00142\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b7\u00109J9\u00107\u001a\u00020\u00142\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b7\u0010:JO\u00107\u001a\u00020\u00142\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b7\u0010;Je\u00107\u001a\u00020\u00142\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u00072\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\t2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b7\u0010<Jy\u00107\u001a\u00020\u00142\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u00072\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\t2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b7\u0010\u0016J5\u0010=\u001a\u00020\u00142\u0014\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b=\u0010>J?\u0010=\u001a\u00020\u00142\u0014\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b=\u0010?J]\u0010=\u001a\u00020\u00142\u0016\b\u0002\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00072\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\t2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b=\u0010@Ji\u0010=\u001a\u00020\u00142\u0016\b\u0002\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00072\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\t2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b=\u0010\u0019J\u0015\u0010B\u001a\u00020\u00072\u0006\u0010A\u001a\u00020\u0007¢\u0006\u0004\bB\u0010CJ+\u0010E\u001a\u00020\u00142\f\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\bE\u00109J5\u0010E\u001a\u00020\u00142\f\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\u0010F\u001a\u0004\u0018\u00010\u00072\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\bE\u0010:J\u0015\u0010H\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020G¢\u0006\u0004\bH\u0010IJ\u001d\u0010H\u001a\u00020\u00142\u0006\u0010J\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020G¢\u0006\u0004\bH\u0010KJ\u0015\u0010M\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020L¢\u0006\u0004\bM\u0010NJ\u001d\u0010M\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020L¢\u0006\u0004\bM\u0010OJ\u0015\u0010Q\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020P¢\u0006\u0004\bQ\u0010RJ5\u0010X\u001a\u00020\u00072\u0006\u0010S\u001a\u00020\u00072\u0006\u0010T\u001a\u00020%2\u0016\u0010W\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010V0U\"\u0004\u0018\u00010V¢\u0006\u0004\bX\u0010YJ-\u0010Z\u001a\u00020%2\u0006\u0010S\u001a\u00020\u00072\u0016\u0010W\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010V0U\"\u0004\u0018\u00010V¢\u0006\u0004\bZ\u0010[J5\u0010\\\u001a\u00020\u00072\u0006\u0010S\u001a\u00020\u00072\u0006\u0010T\u001a\u00020%2\u0016\u0010W\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010V0U\"\u0004\u0018\u00010V¢\u0006\u0004\b\\\u0010YJ-\u0010]\u001a\u00020\u00072\u0006\u0010S\u001a\u00020\u00072\u0016\u0010W\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010V0U\"\u0004\u0018\u00010V¢\u0006\u0004\b]\u0010^J-\u0010d\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010`\u001a\u00020_2\u0006\u0010b\u001a\u00020a2\u0006\u0010\u0013\u001a\u00020c¢\u0006\u0004\bd\u0010eJe\u0010.\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u00072\u0006\u0010&\u001a\u00020%2\b\u0010#\u001a\u0004\u0018\u00010\u00072\b\u0010\"\u001a\u0004\u0018\u00010\u00072\u0006\u0010\f\u001a\u00020\u00072\b\u0010$\u001a\u0004\u0018\u00010\u00072\u0018\u0010\u0013\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\t0\u001b¢\u0006\u0004\b.\u0010fJ{\u0010.\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u00072\u0006\u0010&\u001a\u00020%2\b\u0010#\u001a\u0004\u0018\u00010\u00072\b\u0010\"\u001a\u0004\u0018\u00010\u00072\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u00072\b\u0010$\u001a\u0004\u0018\u00010\u00072\u0018\u0010\u0013\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\t0\u001b¢\u0006\u0004\b.\u0010gJ;\u0010h\u001a\u00020\u00142\b\u0010$\u001a\u0004\u0018\u00010\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u00072\u0018\u0010\u0013\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\t0\u001b¢\u0006\u0004\bh\u0010\u001eJ)\u0010i\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\u00072\u0012\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u00060\u001b¢\u0006\u0004\bi\u0010jJ1\u0010i\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\u0012\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u00060\u001b¢\u0006\u0004\bi\u0010\u001eJ?\u0010m\u001a\u00020\u00142\u0006\u0010k\u001a\u00020\u00072\u0006\u0010l\u001a\u00020\u001c2\u0006\u0010\f\u001a\u00020\u00072\u0018\u0010\u0013\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\t0\u001b¢\u0006\u0004\bm\u0010nJS\u0010m\u001a\u00020\u00142\u0006\u0010k\u001a\u00020\u00072\u0006\u0010l\u001a\u00020\u001c2\u0006\u0010\f\u001a\u00020\u00072\b\u0010o\u001a\u0004\u0018\u00010\u00072\b\u0010p\u001a\u0004\u0018\u00010\u00072\u0018\u0010\u0013\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\t0\u001b¢\u0006\u0004\bm\u0010qJi\u0010m\u001a\u00020\u00142\u0006\u0010k\u001a\u00020\u00072\u0006\u0010l\u001a\u00020\u001c2\u0006\u0010\f\u001a\u00020\u00072\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t2\b\u0010o\u001a\u0004\u0018\u00010\u00072\b\u0010p\u001a\u0004\u0018\u00010\u00072\u0018\u0010\u0013\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\t0\u001b¢\u0006\u0004\bm\u0010rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010sR\u001b\u00105\u001a\u0002048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bt\u0010u\u001a\u0004\bv\u0010wR\u001b\u0010|\u001a\u00020x8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\by\u0010u\u001a\u0004\bz\u0010{R\u001d\u0010\u0081\u0001\u001a\u00020}8BX\u0082\u0084\u0002¢\u0006\r\n\u0004\b~\u0010u\u001a\u0005\b\u007f\u0010\u0080\u0001¨\u0006\u0083\u0001"}, d2 = {"Lcom/inmobile/MMEController;", "", "Lkotlinx/coroutines/p0;", "scope", "<init>", "(Lkotlinx/coroutines/p0;)V", "", "", "logSelectionList", "", "customMap", "transactionId", "serverURL", "Lcom/inmobile/MMEConstants$DISCLOSURES;", "", "disclosureMap", "Lcom/inmobile/MMEConstants$MLEventType;", AnalyticsAttribute.EVENT_TYPE_ATTRIBUTE, "Lcom/inmobile/InMobileStringObjectMapCallback;", "callback", "", "doSendLogs", "(Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lcom/inmobile/MMEConstants$MLEventType;Lcom/inmobile/InMobileStringObjectMapCallback;)V", "customLogMap", "doSendCustomLog", "(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lcom/inmobile/MMEConstants$MLEventType;Lcom/inmobile/InMobileStringObjectMapCallback;)V", "uID", "Lcom/inmobile/InMobileCallback;", "Lcom/inmobile/InAuthenticateMessage;", "doGetPendingMessagesFromServer", "(Ljava/lang/String;Ljava/lang/String;Lcom/inmobile/InMobileCallback;)V", "Landroid/app/Application;", "application", "accountGUID", "advertisingID", "applicationID", "deviceToken", "", "serverKeysMessage", "serverUrl", "doInitiate", "(Landroid/app/Application;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;[BLjava/lang/String;Lcom/inmobile/InMobileCallback;)V", "Lcom/inmobile/uba/Uba;", "getUbaInstanceInternal$sse_stNormalRelease", "()Lcom/inmobile/uba/Uba;", "getUbaInstanceInternal", "initiate", "(Landroid/app/Application;Ljava/lang/String;[BLjava/lang/String;Ljava/lang/String;Lcom/inmobile/InMobileStringObjectMapCallback;)V", "(Landroid/app/Application;Ljava/lang/String;[BLjava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Lcom/inmobile/InMobileStringObjectMapCallback;)V", "(Landroid/app/Application;Ljava/lang/String;[BLjava/lang/String;Ljava/util/Map;Ljava/lang/String;Lcom/inmobile/InMobileStringObjectMapCallback;)V", "unregister", "(Ljava/lang/String;Lcom/inmobile/InMobileStringObjectMapCallback;)V", "Landroid/content/Context;", "context", "(Landroid/content/Context;Ljava/lang/String;Lcom/inmobile/InMobileStringObjectMapCallback;)V", "sendLogs", "(Ljava/lang/String;Ljava/lang/String;Lcom/inmobile/InMobileStringObjectMapCallback;)V", "(Ljava/util/List;Ljava/lang/String;Lcom/inmobile/InMobileStringObjectMapCallback;)V", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lcom/inmobile/InMobileStringObjectMapCallback;)V", "(Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lcom/inmobile/InMobileStringObjectMapCallback;)V", "(Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lcom/inmobile/InMobileStringObjectMapCallback;)V", "sendCustomLog", "(Ljava/util/Map;Ljava/lang/String;Lcom/inmobile/InMobileStringObjectMapCallback;)V", "(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lcom/inmobile/InMobileStringObjectMapCallback;)V", "(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lcom/inmobile/InMobileStringObjectMapCallback;)V", "signatureFile", "requestListVersion", "(Ljava/lang/String;)Ljava/lang/String;", "requestSelectionList", "requestListUpdate", "deltaVersion", "Lcom/inmobile/InMobileRootLogCallback;", "getRootDetectionState", "(Lcom/inmobile/InMobileRootLogCallback;)V", "findHiddenBinaries", "(ZLcom/inmobile/InMobileRootLogCallback;)V", "Lcom/inmobile/InMobileLocalModelLogCallback;", "getLocalModelState", "(Lcom/inmobile/InMobileLocalModelLogCallback;)V", "(Lcom/inmobile/MMEConstants$MLEventType;Lcom/inmobile/InMobileLocalModelLogCallback;)V", "Lcom/inmobile/InMobileMalwareLogCallback;", "getMalwareDetectionState", "(Lcom/inmobile/InMobileMalwareLogCallback;)V", "filename", "data", "", "Lcom/inmobile/WhiteboxPolicy;", "policies", "whiteBoxCreateItem", "(Ljava/lang/String;[B[Lcom/inmobile/WhiteboxPolicy;)Ljava/lang/String;", "whiteBoxReadItem", "(Ljava/lang/String;[Lcom/inmobile/WhiteboxPolicy;)[B", "whiteBoxUpdateItem", "whiteBoxDestroyItem", "(Ljava/lang/String;[Lcom/inmobile/WhiteboxPolicy;)Ljava/lang/String;", "Landroidx/fragment/app/r;", "activity", "Ls/f$d;", "promptInfo", "Ls/f$a;", "authenticate", "(Landroid/app/Application;Landroidx/fragment/app/r;Ls/f$d;Ls/f$a;)V", "(Landroid/app/Application;Ljava/lang/String;[BLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/inmobile/InMobileCallback;)V", "(Landroid/app/Application;Ljava/lang/String;[BLjava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lcom/inmobile/InMobileCallback;)V", "updateDeviceToken", "getPendingMessagesFromServer", "(Ljava/lang/String;Lcom/inmobile/InMobileCallback;)V", "response", "inAuthenticateMessage", "sendCustomerResponse", "(Ljava/lang/String;Lcom/inmobile/InAuthenticateMessage;Ljava/lang/String;Lcom/inmobile/InMobileCallback;)V", "eventId", "priority", "(Ljava/lang/String;Lcom/inmobile/InAuthenticateMessage;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/inmobile/InMobileCallback;)V", "(Ljava/lang/String;Lcom/inmobile/InAuthenticateMessage;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lcom/inmobile/InMobileCallback;)V", "Lkotlinx/coroutines/p0;", "context$delegate", "Lkotlin/Lazy;", "getContext", "()Landroid/content/Context;", "Lcom/inmobile/sse/core/api/ApiCore;", "apiCore$delegate", "getApiCore", "()Lcom/inmobile/sse/core/api/ApiCore;", "apiCore", "Lcom/inmobile/sse/MMECommon;", "delegate$delegate", "getDelegate", "()Lcom/inmobile/sse/MMECommon;", "delegate", "Companion", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MMEController {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final Lazy<MMEController> instance$delegate = LazyKt.lazy(new Function0<MMEController>() { // from class: com.inmobile.MMEController$Companion$instance$2
        static {
            int iM560041A041A041A = m560041A041A041A();
            int iM561041A = (iM560041A041A041A * (m561041A() + iM560041A041A041A)) % m559041A041A();
        }

        /* JADX INFO: renamed from: К041A041A041A041AКК, reason: contains not printable characters */
        public static int m558041A041A041A041A() {
            return 0;
        }

        /* JADX INFO: renamed from: К041AККК041AК, reason: contains not printable characters */
        public static int m559041A041A() {
            return 2;
        }

        /* JADX INFO: renamed from: КК041A041A041AКК, reason: contains not printable characters */
        public static int m560041A041A041A() {
            return 2;
        }

        /* JADX INFO: renamed from: ККККК041AК, reason: contains not printable characters */
        public static int m561041A() {
            return 1;
        }

        @NotNull
        public final MMEController invoke() {
            p0 p0Var = null;
            MMEController mMEController = new MMEController(p0Var, 1, p0Var);
            if (((m560041A041A041A() + m561041A()) * m560041A041A041A()) % m559041A041A() != m558041A041A041A041A()) {
                int iM560041A041A041A = m560041A041A041A();
                int iM561041A = (iM560041A041A041A * (m561041A() + iM560041A041A041A)) % m559041A041A();
            }
            return mMEController;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public /* bridge */ /* synthetic */ Object m562invoke() {
            MMEController mMEControllerInvoke = invoke();
            int iM560041A041A041A = (m560041A041A041A() + m561041A()) * m560041A041A041A();
            int iM560041A041A041A2 = m560041A041A041A();
            int iM561041A = (iM560041A041A041A2 * (m561041A() + iM560041A041A041A2)) % m559041A041A();
            int iM559041A041A = iM560041A041A041A % m559041A041A();
            m558041A041A041A041A();
            return mMEControllerInvoke;
        }
    });

    @NotNull
    private static final Object lockUba;

    /* JADX INFO: renamed from: К041A041AКККК, reason: contains not printable characters */
    public static int f163041A041A = 0;

    /* JADX INFO: renamed from: К041AККККК, reason: contains not printable characters */
    public static int f164041A = 2;

    /* JADX INFO: renamed from: ѶѶ04760476047604760476, reason: contains not printable characters */
    public static int f16504760476047604760476 = 1;

    /* JADX INFO: renamed from: ѶѶѶ0476047604760476, reason: contains not printable characters */
    public static int f1660476047604760476 = 1;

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
        public static int f167041A041A041A = 0;

        /* JADX INFO: renamed from: КК041A041AККК, reason: contains not printable characters */
        public static int f168041A041A = 34;

        /* JADX INFO: renamed from: КК041AК041AКК, reason: contains not printable characters */
        public static int f169041A041A = 1;

        /* JADX INFO: renamed from: КККК041AКК, reason: contains not printable characters */
        public static int f170041A = 2;

        private Companion() {
        }

        @JvmStatic
        public static /* synthetic */ void getInstance$annotations() {
        }

        /* JADX INFO: renamed from: К041A041A041AККК, reason: contains not printable characters */
        public static int m554041A041A041A() {
            return 1;
        }

        /* JADX INFO: renamed from: К041A041AК041AКК, reason: contains not printable characters */
        public static int m555041A041A041A() {
            return 2;
        }

        /* JADX INFO: renamed from: К041AКК041AКК, reason: contains not printable characters */
        public static int m556041A041A() {
            return 53;
        }

        /* JADX INFO: renamed from: ККК041A041AКК, reason: contains not printable characters */
        public static int m557041A041A() {
            return 0;
        }

        @NotNull
        public final MMEController getInstance() {
            int i = f168041A041A;
            if ((i * (m554041A041A041A() + i)) % f170041A != 0) {
                f168041A041A = m556041A041A();
                f170041A = 17;
            }
            Lazy lazy = MMEController.instance$delegate;
            int i2 = f168041A041A;
            if ((i2 * (f169041A041A + i2)) % m555041A041A041A() != 0) {
                f168041A041A = 44;
                f169041A041A = 5;
            }
            return (MMEController) lazy.getValue();
        }

        @NotNull
        public final MMEControllerSuspendable getInstanceSuspendable(@NotNull Context context) {
            int i = f168041A041A;
            if ((i * (f169041A041A + i)) % f170041A != 0) {
                f168041A041A = m556041A041A();
                f169041A041A = m556041A041A();
            }
            Intrinsics.checkNotNullParameter(context, "context");
            MMEControllerSuspendable mMEControllerSuspendableP = k0.a.a(context).p();
            if (((f168041A041A + m554041A041A041A()) * f168041A041A) % f170041A != m557041A041A()) {
                f168041A041A = 32;
                f169041A041A = m556041A041A();
            }
            return mMEControllerSuspendableP;
        }

        @NotNull
        public final Object getLockUba$sse_stNormalRelease() {
            Object objAccess$getLockUba$cp = MMEController.access$getLockUba$cp();
            int i = f168041A041A;
            int i2 = f169041A041A;
            int i3 = f170041A;
            if (((i + i2) * i) % i3 != 0) {
                if ((i * (i2 + i)) % i3 != 0) {
                    f168041A041A = 61;
                    f169041A041A = m556041A041A();
                }
                f168041A041A = m556041A041A();
                f169041A041A = 32;
            }
            return objAccess$getLockUba$cp;
        }

        @JvmStatic
        @Nullable
        public final Uba getUbaInstance() throws SDKLicenseException, SdkNotRegisteredException, PackageManager.NameNotFoundException, UbaUrlNotSetException {
            int i = f168041A041A;
            if (((f169041A041A + i) * i) % f170041A != f167041A041A041A) {
                f168041A041A = 66;
                f167041A041A041A = m556041A041A();
            }
            Uba ubaInstanceInternal$sse_stNormalRelease = getInstance().getUbaInstanceInternal$sse_stNormalRelease();
            int i2 = f168041A041A;
            if (((f169041A041A + i2) * i2) % f170041A != m557041A041A()) {
                f168041A041A = 4;
                f167041A041A041A = 68;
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
    public static final class C0045 extends SuspendLambda implements Function1<Continuation<? super Map<String, Object>>, Object> {

        /* JADX INFO: renamed from: Ч042704270427Ч04270427, reason: contains not printable characters */
        public int f17104270427042704270427;

        /* JADX INFO: renamed from: Ч04270427Ч042704270427, reason: contains not printable characters */
        public final /* synthetic */ String f17204270427042704270427;

        /* JADX INFO: renamed from: Ч0427ЧЧ042704270427, reason: contains not printable characters */
        public final /* synthetic */ List<String> f1730427042704270427;

        /* JADX INFO: renamed from: ЧЧ0427Ч042704270427, reason: contains not printable characters */
        public final /* synthetic */ String f1740427042704270427;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0045(List<String> list, String str, String str2, Continuation<? super C0045> continuation) {
            super(1, continuation);
            this.f1730427042704270427 = list;
            this.f1740427042704270427 = str;
            this.f17204270427042704270427 = str2;
        }

        /* JADX INFO: renamed from: Н041D041D041DННН, reason: contains not printable characters */
        public static int m563041D041D041D() {
            return 2;
        }

        /* JADX INFO: renamed from: Н041DН041DННН, reason: contains not printable characters */
        public static int m564041D041D() {
            return 0;
        }

        /* JADX INFO: renamed from: НН041D041DННН, reason: contains not printable characters */
        public static int m565041D041D() {
            return 1;
        }

        /* JADX INFO: renamed from: ННН041DННН, reason: contains not printable characters */
        public static int m566041D() {
            return 40;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            int iM566041D = m566041D();
            if ((iM566041D * (m565041D041D() + iM566041D)) % m563041D041D041D() != 0) {
                int iM566041D2 = ((m566041D() + m565041D041D()) * m566041D()) % m563041D041D041D();
                m564041D041D();
            }
            return MMEController.this.new C0045(this.f1730427042704270427, this.f1740427042704270427, this.f17204270427042704270427, continuation);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM566041D = m566041D();
            int iM565041D041D = (iM566041D * (m565041D041D() + iM566041D)) % m563041D041D041D();
            Object objM5670400040004000400 = m5670400040004000400((Continuation) obj);
            int iM566041D2 = ((m566041D() + m565041D041D()) * m566041D()) % m563041D041D041D();
            m564041D041D();
            return objM5670400040004000400;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f17104270427042704270427;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            αίαίίίί r7 = MMEController.access$getDelegate(MMEController.this);
            List<String> list = this.f1730427042704270427;
            int iM566041D = m566041D();
            int iM565041D041D = (iM566041D * (m565041D041D() + iM566041D)) % m563041D041D041D();
            String str = this.f1740427042704270427;
            String str2 = this.f17204270427042704270427;
            this.f17104270427042704270427 = 1;
            int iM566041D2 = ((m566041D() + m565041D041D()) * m566041D()) % m563041D041D041D();
            m564041D041D();
            Object objF = r7.f(list, str, str2, this);
            return objF == coroutine_suspended ? coroutine_suspended : objF;
        }

        @Nullable
        /* JADX INFO: renamed from: Ѐ0400ЀЀ040004000400, reason: contains not printable characters */
        public final Object m5670400040004000400(@Nullable Continuation<? super Map<String, Object>> continuation) {
            C0045 c0045Create = create(continuation);
            int iM566041D = ((m566041D() + m565041D041D()) * m566041D()) % m563041D041D041D();
            m564041D041D();
            int iM566041D2 = m566041D();
            int iM565041D041D = (iM566041D2 * (m565041D041D() + iM566041D2)) % m563041D041D041D();
            return c0045Create.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MMEController$θθθθπθπ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", "", "Lcom/inmobile/InAuthenticateMessage;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MMEController$doGetPendingMessagesFromServer$1", f = "MMEController.kt", i = {}, l = {1135}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0046 extends SuspendLambda implements Function1<Continuation<? super List<? extends InAuthenticateMessage>>, Object> {

        /* JADX INFO: renamed from: Ч04270427ЧЧ0427Ч, reason: contains not printable characters */
        public final /* synthetic */ String f176042704270427;

        /* JADX INFO: renamed from: Ч0427ЧЧЧ0427Ч, reason: contains not printable characters */
        public int f17704270427;

        /* JADX INFO: renamed from: ЧЧЧ0427Ч0427Ч, reason: contains not printable characters */
        public final /* synthetic */ String f17904270427;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0046(String str, String str2, Continuation<? super C0046> continuation) {
            super(1, continuation);
            this.f176042704270427 = str;
            this.f17904270427 = str2;
        }

        /* JADX INFO: renamed from: К041A041AККК041A, reason: contains not printable characters */
        public static int m568041A041A041A() {
            return 1;
        }

        /* JADX INFO: renamed from: К041AК041AКК041A, reason: contains not printable characters */
        public static int m569041A041A041A() {
            return 0;
        }

        /* JADX INFO: renamed from: КК041AККК041A, reason: contains not printable characters */
        public static int m570041A041A() {
            return 47;
        }

        /* JADX INFO: renamed from: ККК041AКК041A, reason: contains not printable characters */
        public static int m571041A041A() {
            return 2;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            C0046 c0046 = MMEController.this.new C0046(this.f176042704270427, this.f17904270427, continuation);
            if (((m570041A041A() + m568041A041A041A()) * m570041A041A()) % m571041A041A() != m569041A041A041A()) {
                int iM570041A041A = ((m570041A041A() + m568041A041A041A()) * m570041A041A()) % m571041A041A();
                m569041A041A041A();
            }
            return c0046;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM570041A041A = m570041A041A();
            int iM568041A041A041A = (iM570041A041A * (m568041A041A041A() + iM570041A041A)) % m571041A041A();
            int iM570041A041A2 = m570041A041A();
            int iM568041A041A041A2 = (iM570041A041A2 * (m568041A041A041A() + iM570041A041A2)) % m571041A041A();
            return m572040004000400((Continuation) obj);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f17704270427;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                int iM570041A041A = ((m570041A041A() + m568041A041A041A()) * m570041A041A()) % m571041A041A();
                m569041A041A041A();
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
            int iM570041A041A2 = m570041A041A();
            int iM568041A041A041A = (iM570041A041A2 * (m568041A041A041A() + iM570041A041A2)) % m571041A041A();
            αίαίίίί r5 = MMEController.access$getDelegate(MMEController.this);
            String str = this.f176042704270427;
            String str2 = this.f17904270427;
            this.f17704270427 = 1;
            Object objH = r5.h(str, str2, this);
            return objH == coroutine_suspended ? coroutine_suspended : objH;
        }

        @Nullable
        /* JADX INFO: renamed from: Ѐ0400ЀЀЀ04000400, reason: contains not printable characters */
        public final Object m572040004000400(@Nullable Continuation<? super List<InAuthenticateMessage>> continuation) {
            int iM570041A041A = ((m570041A041A() + m568041A041A041A()) * m570041A041A()) % m571041A041A();
            m569041A041A041A();
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MMEController$θθθθπππ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MMEController$whiteBoxUpdateItem$1", f = "MMEController.kt", i = {}, l = {910}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0047 extends SuspendLambda implements Function1<Continuation<? super String>, Object> {

        /* JADX INFO: renamed from: Ѵ04740474047404740474Ѵ, reason: contains not printable characters */
        public final /* synthetic */ byte[] f18004740474047404740474;

        /* JADX INFO: renamed from: ѴѴ0474047404740474Ѵ, reason: contains not printable characters */
        public final /* synthetic */ String f1820474047404740474;

        /* JADX INFO: renamed from: ѴѴѴ047404740474Ѵ, reason: contains not printable characters */
        public int f183047404740474;

        /* JADX INFO: renamed from: ѴѴѴѴѴѴ0474, reason: contains not printable characters */
        public final /* synthetic */ WhiteboxPolicy[] f1840474;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0047(String str, byte[] bArr, WhiteboxPolicy[] whiteboxPolicyArr, Continuation<? super C0047> continuation) {
            super(1, continuation);
            this.f1820474047404740474 = str;
            this.f18004740474047404740474 = bArr;
            this.f1840474 = whiteboxPolicyArr;
        }

        /* JADX INFO: renamed from: Н041D041D041DНН041D, reason: contains not printable characters */
        public static int m573041D041D041D041D() {
            return 0;
        }

        /* JADX INFO: renamed from: Н041DН041DНН041D, reason: contains not printable characters */
        public static int m574041D041D041D() {
            return 1;
        }

        /* JADX INFO: renamed from: НН041D041DНН041D, reason: contains not printable characters */
        public static int m575041D041D041D() {
            return 2;
        }

        /* JADX INFO: renamed from: ННН041DНН041D, reason: contains not printable characters */
        public static int m576041D041D() {
            return 43;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            C0047 c0047 = MMEController.this.new C0047(this.f1820474047404740474, this.f18004740474047404740474, this.f1840474, continuation);
            if (((m576041D041D() + m574041D041D041D()) * m576041D041D()) % m575041D041D041D() != m573041D041D041D041D()) {
                int iM576041D041D = ((m576041D041D() + m574041D041D041D()) * m576041D041D()) % m575041D041D041D();
                m573041D041D041D041D();
            }
            return c0047;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            if (((m576041D041D() + m574041D041D041D()) * m576041D041D()) % m575041D041D041D() != m573041D041D041D041D()) {
                int iM576041D041D = m576041D041D();
                int iM574041D041D041D = (iM576041D041D * (m574041D041D041D() + iM576041D041D)) % m575041D041D041D();
            }
            return m57704080408((Continuation) obj);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int iM576041D041D = m576041D041D();
            int iM574041D041D041D = (iM576041D041D * (m574041D041D041D() + iM576041D041D)) % m575041D041D041D();
            int i = this.f183047404740474;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return MMEConstants.STORAGE_TYPE_SSE;
            }
            ResultKt.throwOnFailure(obj);
            ψψψψψψξ r8 = MMEController.access$getApiCore(MMEController.this);
            String str = this.f1820474047404740474;
            byte[] bArr = this.f18004740474047404740474;
            WhiteboxPolicy[] whiteboxPolicyArr = this.f1840474;
            int iM576041D041D2 = m576041D041D();
            int iM574041D041D041D2 = (iM576041D041D2 * (m574041D041D041D() + iM576041D041D2)) % m575041D041D041D();
            WhiteboxPolicy[] whiteboxPolicyArr2 = (WhiteboxPolicy[]) Arrays.copyOf(whiteboxPolicyArr, this.f1840474.length);
            this.f183047404740474 = 1;
            return r8.O(str, bArr, whiteboxPolicyArr2, this) == coroutine_suspended ? coroutine_suspended : MMEConstants.STORAGE_TYPE_SSE;
        }

        @Nullable
        /* JADX INFO: renamed from: Ј04080408ЈЈЈЈ, reason: contains not printable characters */
        public final Object m57704080408(@Nullable Continuation<? super String> continuation) {
            C0047 c0047Create = create(continuation);
            if (((m576041D041D() + m574041D041D041D()) * m576041D041D()) % m575041D041D041D() != m573041D041D041D041D()) {
                int iM576041D041D = ((m576041D041D() + m574041D041D041D()) * m576041D041D()) % m575041D041D041D();
                m573041D041D041D041D();
            }
            return c0047Create.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MMEController$θθθπθθπ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/inmobile/sse/core/api/ApiCore;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class C0048 extends Lambda implements Function0<ψψψψψψξ> {

        /* JADX INFO: renamed from: Ч0427ЧЧ0427ЧЧ, reason: contains not printable characters */
        public static final C0048 f18504270427 = new C0048();

        static {
            int iM580041A041A = ((m580041A041A() + m578041A041A041A()) * m580041A041A()) % m581041A041A();
            m579041A041A041A();
        }

        public C0048() {
            super(0);
        }

        /* JADX INFO: renamed from: К041A041AКК041AК, reason: contains not printable characters */
        public static int m578041A041A041A() {
            return 1;
        }

        /* JADX INFO: renamed from: К041AК041AК041AК, reason: contains not printable characters */
        public static int m579041A041A041A() {
            return 0;
        }

        /* JADX INFO: renamed from: КК041AКК041AК, reason: contains not printable characters */
        public static int m580041A041A() {
            return 83;
        }

        /* JADX INFO: renamed from: ККК041AК041AК, reason: contains not printable characters */
        public static int m581041A041A() {
            return 2;
        }

        @NotNull
        /* JADX INFO: renamed from: Ѐ0400Ѐ04000400Ѐ0400, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public final ψψψψψψξ invoke() {
            n0 n0VarA = n0.u.a();
            int iM580041A041A = m580041A041A();
            int iM578041A041A041A = (iM580041A041A * (m578041A041A041A() + iM580041A041A)) % m581041A041A();
            int iM580041A041A2 = m580041A041A();
            int iM578041A041A041A2 = (iM580041A041A2 * (m578041A041A041A() + iM580041A041A2)) % m581041A041A();
            return n0VarA.b();
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MMEController$θθθπθππ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\u0010\u0000\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", "", "", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MMEController$updateDeviceToken$1", f = "MMEController.kt", i = {}, l = {1076}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0049 extends SuspendLambda implements Function1<Continuation<? super Map<String, ?>>, Object> {

        /* JADX INFO: renamed from: Ѵ04740474Ѵ0474ѴѴ, reason: contains not printable characters */
        public int f186047404740474;

        /* JADX INFO: renamed from: Ѵ0474Ѵ04740474ѴѴ, reason: contains not printable characters */
        public final /* synthetic */ String f187047404740474;

        /* JADX INFO: renamed from: ѴѴ047404740474ѴѴ, reason: contains not printable characters */
        public final /* synthetic */ String f188047404740474;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0049(String str, String str2, Continuation<? super C0049> continuation) {
            super(1, continuation);
            this.f187047404740474 = str;
            this.f188047404740474 = str2;
        }

        /* JADX INFO: renamed from: Н041D041D041DН041DН, reason: contains not printable characters */
        public static int m583041D041D041D041D() {
            return 0;
        }

        /* JADX INFO: renamed from: Н041DН041DН041DН, reason: contains not printable characters */
        public static int m584041D041D041D() {
            return 1;
        }

        /* JADX INFO: renamed from: НН041D041DН041DН, reason: contains not printable characters */
        public static int m585041D041D041D() {
            return 2;
        }

        /* JADX INFO: renamed from: ННН041DН041DН, reason: contains not printable characters */
        public static int m586041D041D() {
            return 48;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            C0049 c0049 = MMEController.this.new C0049(this.f187047404740474, this.f188047404740474, continuation);
            int iM586041D041D = m586041D041D();
            if ((iM586041D041D * (m584041D041D041D() + iM586041D041D)) % m585041D041D041D() != 0) {
                int iM586041D041D2 = ((m586041D041D() + m584041D041D041D()) * m586041D041D()) % m585041D041D041D();
                m583041D041D041D041D();
            }
            return c0049;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM586041D041D = m586041D041D();
            int iM584041D041D041D = m584041D041D041D() + iM586041D041D;
            int iM586041D041D2 = ((m586041D041D() + m584041D041D041D()) * m586041D041D()) % m585041D041D041D();
            m583041D041D041D041D();
            int iM585041D041D041D = (iM586041D041D * iM584041D041D041D) % m585041D041D041D();
            return m58704000400040004000400((Continuation) obj);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            int iM586041D041D = m586041D041D();
            int iM584041D041D041D = (iM586041D041D * (m584041D041D041D() + iM586041D041D)) % m585041D041D041D();
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f186047404740474;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                αίαίίίί r5 = MMEController.access$getDelegate(MMEController.this);
                String str = this.f187047404740474;
                String str2 = this.f188047404740474;
                this.f186047404740474 = 1;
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
        public final Object m58704000400040004000400(@Nullable Continuation<? super Map<String, ?>> continuation) {
            C0049 c0049Create = create(continuation);
            Unit unit = Unit.INSTANCE;
            int iM586041D041D = ((m586041D041D() + m584041D041D041D()) * m586041D041D()) % m585041D041D041D();
            m583041D041D041D041D();
            return c0049Create.invokeSuspend(unit);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MMEController$θθθππθπ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", "Lcom/inmobile/MLScoringLog;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MMEController$getLocalModelState$1", f = "MMEController.kt", i = {}, l = {816}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0050 extends SuspendLambda implements Function1<Continuation<? super MLScoringLog>, Object> {

        /* JADX INFO: renamed from: ЧЧ042704270427Ч0427, reason: contains not printable characters */
        public int f1910427042704270427;

        /* JADX INFO: renamed from: ЧЧЧЧЧ04270427, reason: contains not printable characters */
        public final /* synthetic */ MMEConstants.MLEventType f19204270427;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0050(MMEConstants.MLEventType mLEventType, Continuation<? super C0050> continuation) {
            super(1, continuation);
            this.f19204270427 = mLEventType;
        }

        /* JADX INFO: renamed from: К041A041AКК041A041A, reason: contains not printable characters */
        public static int m588041A041A041A041A() {
            return 0;
        }

        /* JADX INFO: renamed from: К041AК041AК041A041A, reason: contains not printable characters */
        public static int m589041A041A041A041A() {
            return 2;
        }

        /* JADX INFO: renamed from: КК041AКК041A041A, reason: contains not printable characters */
        public static int m590041A041A041A() {
            return 25;
        }

        /* JADX INFO: renamed from: ККК041AК041A041A, reason: contains not printable characters */
        public static int m591041A041A041A() {
            return 1;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            int iM590041A041A041A = m590041A041A041A();
            int iM591041A041A041A = (iM590041A041A041A * (m591041A041A041A() + iM590041A041A041A)) % m589041A041A041A041A();
            C0050 c0050 = MMEController.this.new C0050(this.f19204270427, continuation);
            int iM590041A041A041A2 = ((m590041A041A041A() + m591041A041A041A()) * m590041A041A041A()) % m589041A041A041A041A();
            m588041A041A041A041A();
            return c0050;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            Continuation<? super MLScoringLog> continuation = (Continuation) obj;
            if (((m590041A041A041A() + m591041A041A041A()) * m590041A041A041A()) % m589041A041A041A041A() != m588041A041A041A041A()) {
                int iM590041A041A041A = m590041A041A041A();
                int iM591041A041A041A = (iM590041A041A041A * (m591041A041A041A() + iM590041A041A041A)) % m589041A041A041A041A();
            }
            return m5920400040004000400(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f1910427042704270427;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            int iM590041A041A041A = ((m590041A041A041A() + m591041A041A041A()) * m590041A041A041A()) % m589041A041A041A041A();
            m588041A041A041A041A();
            ResultKt.throwOnFailure(obj);
            ψψψψψψξ r5 = MMEController.access$getApiCore(MMEController.this);
            int iM590041A041A041A2 = ((m590041A041A041A() + m591041A041A041A()) * m590041A041A041A()) % m589041A041A041A041A();
            m588041A041A041A041A();
            MMEConstants.MLEventType mLEventType = this.f19204270427;
            this.f1910427042704270427 = 1;
            Object objT = r5.t(mLEventType, this);
            return objT == coroutine_suspended ? coroutine_suspended : objT;
        }

        @Nullable
        /* JADX INFO: renamed from: Ѐ0400Ѐ0400Ѐ04000400, reason: contains not printable characters */
        public final Object m5920400040004000400(@Nullable Continuation<? super MLScoringLog> continuation) {
            C0050 c0050Create = create(continuation);
            int iM590041A041A041A = m590041A041A041A();
            int iM591041A041A041A = (iM590041A041A041A * (m591041A041A041A() + iM590041A041A041A)) % m589041A041A041A041A();
            int iM590041A041A041A2 = m590041A041A041A();
            int iM591041A041A041A2 = (iM590041A041A041A2 * (m591041A041A041A() + iM590041A041A041A2)) % m589041A041A041A041A();
            return c0050Create.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MMEController$θθπθθππ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\u0010\u0000\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", "", "", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MMEController$sendCustomerResponse$1", f = "MMEController.kt", i = {}, l = {1204}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0051 extends SuspendLambda implements Function1<Continuation<? super Map<String, ?>>, Object> {

        /* JADX INFO: renamed from: Ѵ047404740474ѴѴѴ, reason: contains not printable characters */
        public final /* synthetic */ String f193047404740474;

        /* JADX INFO: renamed from: Ѵ04740474ѴѴѴѴ, reason: contains not printable characters */
        public final /* synthetic */ String f19404740474;

        /* JADX INFO: renamed from: Ѵ0474Ѵ0474ѴѴѴ, reason: contains not printable characters */
        public final /* synthetic */ String f19504740474;

        /* JADX INFO: renamed from: Ѵ0474ѴѴѴѴѴ, reason: contains not printable characters */
        public int f1960474;

        /* JADX INFO: renamed from: ѴѴ04740474ѴѴѴ, reason: contains not printable characters */
        public final /* synthetic */ String f19704740474;

        /* JADX INFO: renamed from: ѴѴѴ0474ѴѴѴ, reason: contains not printable characters */
        public final /* synthetic */ InAuthenticateMessage f1990474;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0051(String str, InAuthenticateMessage inAuthenticateMessage, String str2, String str3, String str4, Continuation<? super C0051> continuation) {
            super(1, continuation);
            this.f19404740474 = str;
            this.f1990474 = inAuthenticateMessage;
            this.f19504740474 = str2;
            this.f19704740474 = str3;
            this.f193047404740474 = str4;
        }

        /* JADX INFO: renamed from: Н041D041D041D041DНН, reason: contains not printable characters */
        public static int m593041D041D041D041D() {
            return 0;
        }

        /* JADX INFO: renamed from: Н041DН041D041DНН, reason: contains not printable characters */
        public static int m594041D041D041D() {
            return 1;
        }

        /* JADX INFO: renamed from: НН041D041D041DНН, reason: contains not printable characters */
        public static int m595041D041D041D() {
            return 2;
        }

        /* JADX INFO: renamed from: ННН041D041DНН, reason: contains not printable characters */
        public static int m596041D041D() {
            return 64;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            C0051 c0051 = MMEController.this.new C0051(this.f19404740474, this.f1990474, this.f19504740474, this.f19704740474, this.f193047404740474, continuation);
            int iM596041D041D = m596041D041D();
            int iM594041D041D041D = (iM596041D041D * (m594041D041D041D() + iM596041D041D)) % m595041D041D041D();
            int iM596041D041D2 = ((m596041D041D() + m594041D041D041D()) * m596041D041D()) % m595041D041D041D();
            m593041D041D041D041D();
            return c0051;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM596041D041D = ((m596041D041D() + m594041D041D041D()) * m596041D041D()) % m595041D041D041D();
            m593041D041D041D041D();
            int iM596041D041D2 = ((m596041D041D() + m594041D041D041D()) * m596041D041D()) % m595041D041D041D();
            m593041D041D041D041D();
            return m59704000400040004000400((Continuation) obj);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f1960474;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            αίαίίίί r3 = MMEController.access$getDelegate(MMEController.this);
            String str = this.f19404740474;
            InAuthenticateMessage inAuthenticateMessage = this.f1990474;
            String str2 = this.f19504740474;
            String str3 = this.f19704740474;
            String priority = this.f193047404740474;
            if (priority == null) {
                priority = inAuthenticateMessage.getPriority();
            }
            this.f1960474 = 1;
            Object objI = r3.i(str, inAuthenticateMessage, str2, str3, priority, this);
            return objI == coroutine_suspended ? coroutine_suspended : objI;
        }

        @Nullable
        /* JADX INFO: renamed from: Ѐ04000400Ѐ040004000400, reason: contains not printable characters */
        public final Object m59704000400040004000400(@Nullable Continuation<? super Map<String, ?>> continuation) {
            Object objInvokeSuspend = create(continuation).invokeSuspend(Unit.INSTANCE);
            int iM596041D041D = (m596041D041D() + m594041D041D041D()) * m596041D041D();
            int iM595041D041D041D = m595041D041D041D();
            int iM596041D041D2 = m596041D041D();
            int iM594041D041D041D = (iM596041D041D2 * (m594041D041D041D() + iM596041D041D2)) % m595041D041D041D();
            int i = iM596041D041D % iM595041D041D041D;
            m593041D041D041D041D();
            return objInvokeSuspend;
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MMEController$θθπθπθπ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010$\u0010\u0000\u001aD\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00040\u0004\u0018\u0001 \u0003* \u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00050\u0001H\u008a@"}, d2 = {"<anonymous>", "", "", "kotlin.jvm.PlatformType", "", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MMEController$doSendCustomLog$1", f = "MMEController.kt", i = {}, l = {670}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0052 extends SuspendLambda implements Function1<Continuation<? super Map<String, Object>>, Object> {

        /* JADX INFO: renamed from: Ч04270427042704270427Ч, reason: contains not printable characters */
        public int f20004270427042704270427;

        /* JADX INFO: renamed from: Ч04270427ЧЧЧ0427, reason: contains not printable characters */
        public final /* synthetic */ String f201042704270427;

        /* JADX INFO: renamed from: Ч0427Ч0427ЧЧ0427, reason: contains not printable characters */
        public final /* synthetic */ MMEConstants.MLEventType f202042704270427;

        /* JADX INFO: renamed from: Ч0427ЧЧЧЧ0427, reason: contains not printable characters */
        public final /* synthetic */ Map<String, String> f20304270427;

        /* JADX INFO: renamed from: ЧЧ0427ЧЧЧ0427, reason: contains not printable characters */
        public final /* synthetic */ MMEController f20404270427;

        /* JADX INFO: renamed from: ЧЧЧ0427ЧЧ0427, reason: contains not printable characters */
        public final /* synthetic */ Map<MMEConstants.DISCLOSURES, Boolean> f20504270427;

        /* JADX INFO: renamed from: ЧЧЧЧЧЧ0427, reason: contains not printable characters */
        public final /* synthetic */ String f2060427;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0052(String str, Map<String, String> map, MMEController mMEController, String str2, Map<MMEConstants.DISCLOSURES, Boolean> map2, MMEConstants.MLEventType mLEventType, Continuation<? super C0052> continuation) {
            super(1, continuation);
            this.f2060427 = str;
            this.f20304270427 = map;
            this.f20404270427 = mMEController;
            this.f201042704270427 = str2;
            this.f20504270427 = map2;
            this.f202042704270427 = mLEventType;
        }

        /* JADX INFO: renamed from: К041A041AК041AК041A, reason: contains not printable characters */
        public static int m598041A041A041A041A() {
            return 0;
        }

        /* JADX INFO: renamed from: К041AК041A041AК041A, reason: contains not printable characters */
        public static int m599041A041A041A041A() {
            return 2;
        }

        /* JADX INFO: renamed from: КК041AК041AК041A, reason: contains not printable characters */
        public static int m600041A041A041A() {
            return 60;
        }

        /* JADX INFO: renamed from: ККК041A041AК041A, reason: contains not printable characters */
        public static int m601041A041A041A() {
            return 1;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            C0052 c0052 = new C0052(this.f2060427, this.f20304270427, this.f20404270427, this.f201042704270427, this.f20504270427, this.f202042704270427, continuation);
            int iM600041A041A041A = m600041A041A041A() + m601041A041A041A();
            int iM600041A041A041A2 = m600041A041A041A();
            int iM600041A041A041A3 = ((m600041A041A041A() + m601041A041A041A()) * m600041A041A041A()) % m599041A041A041A041A();
            m598041A041A041A041A();
            int iM599041A041A041A041A = (iM600041A041A041A * iM600041A041A041A2) % m599041A041A041A041A();
            m598041A041A041A041A();
            return c0052;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM600041A041A041A = m600041A041A041A();
            if ((iM600041A041A041A * (m601041A041A041A() + iM600041A041A041A)) % m599041A041A041A041A() != 0) {
                int iM600041A041A041A2 = ((m600041A041A041A() + m601041A041A041A()) * m600041A041A041A()) % m599041A041A041A041A();
                m598041A041A041A041A();
            }
            return m6020400040004000400((Continuation) obj);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws InvalidParameterException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f20004270427042704270427;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            String str = this.f2060427;
            if (str == null || str.length() == 0) {
                throw new InvalidParameterException(MMEConstants.MISSING_PARAMETER_SERVER_URL, "ServerURL parameter is null or empty");
            }
            Map<String, String> map = this.f20304270427;
            if (map == null || map.isEmpty()) {
                throw new InvalidParameterException(MMEConstants.MISSING_PARAMETER_CUSTOMLOG, "CustomLog parameter is null or empty");
            }
            αίαίίίί r3 = MMEController.access$getDelegate(this.f20404270427);
            List listEmptyList = CollectionsKt.emptyList();
            Map<String, String> map2 = this.f20304270427;
            String str2 = this.f201042704270427;
            String str3 = this.f2060427;
            Map<MMEConstants.DISCLOSURES, Boolean> map3 = this.f20504270427;
            MMEConstants.MLEventType mLEventType = this.f202042704270427;
            this.f20004270427042704270427 = 1;
            Object objM = r3.m(listEmptyList, map2, str2, str3, map3, mLEventType, this);
            int iM600041A041A041A = m600041A041A041A();
            int iM601041A041A041A = (iM600041A041A041A * (m601041A041A041A() + iM600041A041A041A)) % m599041A041A041A041A();
            return objM == coroutine_suspended ? coroutine_suspended : objM;
        }

        @Nullable
        /* JADX INFO: renamed from: Ѐ04000400ЀЀ04000400, reason: contains not printable characters */
        public final Object m6020400040004000400(@Nullable Continuation<? super Map<String, Object>> continuation) {
            C0052 c0052Create = create(continuation);
            int iM600041A041A041A = m600041A041A041A();
            if ((iM600041A041A041A * (m601041A041A041A() + iM600041A041A041A)) % m599041A041A041A041A() != 0) {
                int iM600041A041A041A2 = ((m600041A041A041A() + m601041A041A041A()) * m600041A041A041A()) % m599041A041A041A041A();
                m598041A041A041A041A();
            }
            return c0052Create.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MMEController$θθππθθπ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroid/content/Context;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class C0053 extends Lambda implements Function0<Context> {

        /* JADX INFO: renamed from: Ч0427042704270427ЧЧ, reason: contains not printable characters */
        public static final C0053 f2070427042704270427 = new C0053();

        public C0053() {
            super(0);
        }

        /* JADX INFO: renamed from: К041A041AК041A041AК, reason: contains not printable characters */
        public static int m603041A041A041A041A() {
            return 0;
        }

        /* JADX INFO: renamed from: К041AК041A041A041AК, reason: contains not printable characters */
        public static int m604041A041A041A041A() {
            return 2;
        }

        /* JADX INFO: renamed from: КК041AК041A041AК, reason: contains not printable characters */
        public static int m605041A041A041A() {
            return 82;
        }

        /* JADX INFO: renamed from: ККК041A041A041AК, reason: contains not printable characters */
        public static int m606041A041A041A() {
            return 1;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            Context contextM60704000400040004000400 = m60704000400040004000400();
            int iM605041A041A041A = m605041A041A041A();
            if ((iM605041A041A041A * (m606041A041A041A() + iM605041A041A041A)) % m604041A041A041A041A() != 0) {
                int iM605041A041A041A2 = m605041A041A041A();
                int iM606041A041A041A = (iM605041A041A041A2 * (m606041A041A041A() + iM605041A041A041A2)) % m604041A041A041A041A();
            }
            return contextM60704000400040004000400;
        }

        @NotNull
        /* JADX INFO: renamed from: Ѐ0400040004000400Ѐ0400, reason: contains not printable characters */
        public final Context m60704000400040004000400() {
            Context contextG = n0.u.a().g();
            int iM605041A041A041A = ((m605041A041A041A() + m606041A041A041A()) * m605041A041A041A()) % m604041A041A041A041A();
            int iM605041A041A041A2 = ((m605041A041A041A() + m606041A041A041A()) * m605041A041A041A()) % m604041A041A041A041A();
            m603041A041A041A041A();
            m603041A041A041A041A();
            return contextG;
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MMEController$θθππθππ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MMEController$whiteBoxDestroyItem$1", f = "MMEController.kt", i = {}, l = {934}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0054 extends SuspendLambda implements Function1<Continuation<? super String>, Object> {

        /* JADX INFO: renamed from: Ѵ047404740474Ѵ0474Ѵ, reason: contains not printable characters */
        public final /* synthetic */ WhiteboxPolicy[] f2080474047404740474;

        /* JADX INFO: renamed from: ѴѴ04740474Ѵ0474Ѵ, reason: contains not printable characters */
        public final /* synthetic */ String f210047404740474;

        /* JADX INFO: renamed from: ѴѴѴ0474Ѵ0474Ѵ, reason: contains not printable characters */
        public int f21104740474;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0054(String str, WhiteboxPolicy[] whiteboxPolicyArr, Continuation<? super C0054> continuation) {
            super(1, continuation);
            this.f210047404740474 = str;
            this.f2080474047404740474 = whiteboxPolicyArr;
        }

        /* JADX INFO: renamed from: Н041D041D041D041D041DН, reason: contains not printable characters */
        public static int m608041D041D041D041D041D() {
            return 2;
        }

        /* JADX INFO: renamed from: Н041DН041D041D041DН, reason: contains not printable characters */
        public static int m609041D041D041D041D() {
            return 0;
        }

        /* JADX INFO: renamed from: НН041D041D041D041DН, reason: contains not printable characters */
        public static int m610041D041D041D041D() {
            return 1;
        }

        /* JADX INFO: renamed from: ННН041D041D041DН, reason: contains not printable characters */
        public static int m611041D041D041D() {
            return 87;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            C0054 c0054 = MMEController.this.new C0054(this.f210047404740474, this.f2080474047404740474, continuation);
            int iM611041D041D041D = ((m611041D041D041D() + m610041D041D041D041D()) * m611041D041D041D()) % m608041D041D041D041D041D();
            m609041D041D041D041D();
            return c0054;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM611041D041D041D = m611041D041D041D();
            int iM610041D041D041D041D = (iM611041D041D041D * (m610041D041D041D041D() + iM611041D041D041D)) % m608041D041D041D041D041D();
            int iM611041D041D041D2 = m611041D041D041D();
            int iM610041D041D041D041D2 = (iM611041D041D041D2 * (m610041D041D041D041D() + iM611041D041D041D2)) % m608041D041D041D041D041D();
            return m6120408((Continuation) obj);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f21104740474;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ψψψψψψξ r6 = MMEController.access$getApiCore(MMEController.this);
                String str = this.f210047404740474;
                WhiteboxPolicy[] whiteboxPolicyArr = this.f2080474047404740474;
                WhiteboxPolicy[] whiteboxPolicyArr2 = (WhiteboxPolicy[]) Arrays.copyOf(whiteboxPolicyArr, whiteboxPolicyArr.length);
                this.f21104740474 = 1;
                return r6.Q(str, whiteboxPolicyArr2, this) == coroutine_suspended ? coroutine_suspended : MMEConstants.SUCCESS;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                int iM611041D041D041D = ((m611041D041D041D() + m610041D041D041D041D()) * m611041D041D041D()) % m608041D041D041D041D041D();
                m609041D041D041D041D();
                return MMEConstants.SUCCESS;
            }
            IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            int iM611041D041D041D2 = ((m611041D041D041D() + m610041D041D041D041D()) * m611041D041D041D()) % m608041D041D041D041D041D();
            m609041D041D041D041D();
            throw illegalStateException;
        }

        @Nullable
        /* JADX INFO: renamed from: Ј0408ЈЈЈЈЈ, reason: contains not printable characters */
        public final Object m6120408(@Nullable Continuation<? super String> continuation) {
            int iM611041D041D041D = m611041D041D041D();
            int iM610041D041D041D041D = (iM611041D041D041D * (m610041D041D041D041D() + iM611041D041D041D)) % m608041D041D041D041D041D();
            Object objInvokeSuspend = create(continuation).invokeSuspend(Unit.INSTANCE);
            int iM611041D041D041D2 = ((m611041D041D041D() + m610041D041D041D041D()) * m611041D041D041D()) % m608041D041D041D041D041D();
            m609041D041D041D041D();
            return objInvokeSuspend;
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MMEController$θθπππθπ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", "Lcom/inmobile/RootLog;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MMEController$getRootDetectionState$1", f = "MMEController.kt", i = {}, l = {802}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0055 extends SuspendLambda implements Function1<Continuation<? super RootLog>, Object> {

        /* JADX INFO: renamed from: Ч04270427ЧЧ04270427, reason: contains not printable characters */
        public int f2120427042704270427;

        /* JADX INFO: renamed from: Ч0427Ч0427Ч04270427, reason: contains not printable characters */
        public final /* synthetic */ boolean f2130427042704270427;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0055(boolean z, Continuation<? super C0055> continuation) {
            super(1, continuation);
            this.f2130427042704270427 = z;
        }

        /* JADX INFO: renamed from: К041A041AК041A041A041A, reason: contains not printable characters */
        public static int m613041A041A041A041A041A() {
            return 1;
        }

        /* JADX INFO: renamed from: К041AК041A041A041A041A, reason: contains not printable characters */
        public static int m614041A041A041A041A041A() {
            return 0;
        }

        /* JADX INFO: renamed from: КК041AК041A041A041A, reason: contains not printable characters */
        public static int m615041A041A041A041A() {
            return 61;
        }

        /* JADX INFO: renamed from: ККК041A041A041A041A, reason: contains not printable characters */
        public static int m616041A041A041A041A() {
            return 2;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            C0055 c0055 = MMEController.this.new C0055(this.f2130427042704270427, continuation);
            if (((m615041A041A041A041A() + m613041A041A041A041A041A()) * m615041A041A041A041A()) % m616041A041A041A041A() != m614041A041A041A041A041A()) {
                int iM615041A041A041A041A = m615041A041A041A041A();
                int iM613041A041A041A041A041A = (iM615041A041A041A041A * (m613041A041A041A041A041A() + iM615041A041A041A041A)) % m616041A041A041A041A();
            }
            return c0055;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM615041A041A041A041A = m615041A041A041A041A();
            int iM613041A041A041A041A041A = m613041A041A041A041A041A();
            int iM615041A041A041A041A2 = ((m615041A041A041A041A() + m613041A041A041A041A041A()) * m615041A041A041A041A()) % m616041A041A041A041A();
            m614041A041A041A041A041A();
            int iM615041A041A041A041A3 = ((iM615041A041A041A041A + iM613041A041A041A041A041A) * m615041A041A041A041A()) % m616041A041A041A041A();
            m614041A041A041A041A041A();
            return m61704000400040004000400((Continuation) obj);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f2120427042704270427;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ψψψψψψξ r4 = MMEController.access$getApiCore(MMEController.this);
                boolean z = this.f2130427042704270427;
                this.f2120427042704270427 = 1;
                Object objG = r4.G(z, this);
                return objG == coroutine_suspended ? coroutine_suspended : objG;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            int iM615041A041A041A041A = m615041A041A041A041A();
            int iM613041A041A041A041A041A = (iM615041A041A041A041A * (m613041A041A041A041A041A() + iM615041A041A041A041A)) % m616041A041A041A041A();
            int iM615041A041A041A041A2 = m615041A041A041A041A();
            int iM613041A041A041A041A041A2 = (iM615041A041A041A041A2 * (m613041A041A041A041A041A() + iM615041A041A041A041A2)) % m616041A041A041A041A();
            throw illegalStateException;
        }

        @Nullable
        /* JADX INFO: renamed from: Ѐ040004000400Ѐ04000400, reason: contains not printable characters */
        public final Object m61704000400040004000400(@Nullable Continuation<? super RootLog> continuation) {
            Object objInvokeSuspend = create(continuation).invokeSuspend(Unit.INSTANCE);
            int iM615041A041A041A041A = ((m615041A041A041A041A() + m613041A041A041A041A041A()) * m615041A041A041A041A()) % m616041A041A041A041A();
            m614041A041A041A041A041A();
            return objInvokeSuspend;
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MMEController$θπθθθππ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MMEController$requestListVersion$1", f = "MMEController.kt", i = {}, l = {697}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0056 extends SuspendLambda implements Function1<Continuation<? super String>, Object> {

        /* JADX INFO: renamed from: ЧЧ04270427042704270427, reason: contains not printable characters */
        public final /* synthetic */ String f21604270427042704270427;

        /* JADX INFO: renamed from: ЧЧЧ0427042704270427, reason: contains not printable characters */
        public int f2170427042704270427;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0056(String str, Continuation<? super C0056> continuation) {
            super(1, continuation);
            this.f21604270427042704270427 = str;
        }

        /* JADX INFO: renamed from: Н041D041DН041DНН, reason: contains not printable characters */
        public static int m618041D041D041D() {
            return 2;
        }

        /* JADX INFO: renamed from: Н041DНН041DНН, reason: contains not printable characters */
        public static int m619041D041D() {
            return 0;
        }

        /* JADX INFO: renamed from: НН041DН041DНН, reason: contains not printable characters */
        public static int m620041D041D() {
            return 1;
        }

        /* JADX INFO: renamed from: НННН041DНН, reason: contains not printable characters */
        public static int m621041D() {
            return 65;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            C0056 c0056 = MMEController.this.new C0056(this.f21604270427042704270427, continuation);
            int iM621041D = m621041D();
            int iM620041D041D = (iM621041D * (m620041D041D() + iM621041D)) % m618041D041D041D();
            return c0056;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM621041D = ((m621041D() + m620041D041D()) * m621041D()) % m618041D041D041D();
            m619041D041D();
            int iM621041D2 = ((m621041D() + m620041D041D()) * m621041D()) % m618041D041D041D();
            m619041D041D();
            return m6220400040004000400((Continuation) obj);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws InMobileFailedException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f2170427042704270427;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                int iM621041D = ((m621041D() + m620041D041D()) * m621041D()) % m618041D041D041D();
                m619041D041D();
                ψψψψψψξ r4 = MMEController.access$getApiCore(MMEController.this);
                String str = this.f21604270427042704270427;
                this.f2170427042704270427 = 1;
                obj = r4.j(str, this);
                int iM621041D2 = ((m621041D() + m620041D041D()) * m621041D()) % m618041D041D041D();
                m619041D041D();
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
        public final Object m6220400040004000400(@Nullable Continuation<? super String> continuation) {
            C0056 c0056Create = create(continuation);
            Unit unit = Unit.INSTANCE;
            int iM621041D = m621041D();
            int iM621041D2 = m621041D();
            int iM620041D041D = (iM621041D2 * (m620041D041D() + iM621041D2)) % m618041D041D041D();
            int iM620041D041D2 = ((iM621041D + m620041D041D()) * m621041D()) % m618041D041D041D();
            m619041D041D();
            return c0056Create.invokeSuspend(unit);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MMEController$θπθθπθπ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\u0010\u0000\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", "", "", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MMEController$doInitiate$1", f = "MMEController.kt", i = {}, l = {1275}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0057 extends SuspendLambda implements Function1<Continuation<? super Map<String, ?>>, Object> {

        /* JADX INFO: renamed from: Ч042704270427Ч0427Ч, reason: contains not printable characters */
        public final /* synthetic */ MMEController f2180427042704270427;

        /* JADX INFO: renamed from: Ч04270427Ч04270427Ч, reason: contains not printable characters */
        public final /* synthetic */ String f2190427042704270427;

        /* JADX INFO: renamed from: Ч0427Ч042704270427Ч, reason: contains not printable characters */
        public final /* synthetic */ String f2200427042704270427;

        /* JADX INFO: renamed from: Ч0427Ч0427Ч0427Ч, reason: contains not printable characters */
        public int f221042704270427;

        /* JADX INFO: renamed from: Ч0427ЧЧ04270427Ч, reason: contains not printable characters */
        public final /* synthetic */ byte[] f222042704270427;

        /* JADX INFO: renamed from: ЧЧ0427042704270427Ч, reason: contains not printable characters */
        public final /* synthetic */ String f2230427042704270427;

        /* JADX INFO: renamed from: ЧЧ04270427Ч0427Ч, reason: contains not printable characters */
        public final /* synthetic */ Application f224042704270427;

        /* JADX INFO: renamed from: ЧЧ0427Ч04270427Ч, reason: contains not printable characters */
        public final /* synthetic */ String f225042704270427;

        /* JADX INFO: renamed from: ЧЧЧ042704270427Ч, reason: contains not printable characters */
        public final /* synthetic */ Map<String, String> f226042704270427;

        /* JADX INFO: renamed from: ЧЧЧЧ04270427Ч, reason: contains not printable characters */
        public final /* synthetic */ String f22704270427;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0057(Application application, MMEController mMEController, String str, byte[] bArr, String str2, String str3, Map<String, String> map, String str4, String str5, Continuation<? super C0057> continuation) {
            super(1, continuation);
            this.f224042704270427 = application;
            this.f2180427042704270427 = mMEController;
            this.f22704270427 = str;
            this.f222042704270427 = bArr;
            this.f225042704270427 = str2;
            this.f2190427042704270427 = str3;
            this.f226042704270427 = map;
            this.f2200427042704270427 = str4;
            this.f2230427042704270427 = str5;
        }

        /* JADX INFO: renamed from: К041A041A041AКК041A, reason: contains not printable characters */
        public static int m623041A041A041A041A() {
            return 0;
        }

        /* JADX INFO: renamed from: К041AКК041AК041A, reason: contains not printable characters */
        public static int m624041A041A041A() {
            return 2;
        }

        /* JADX INFO: renamed from: КК041A041AКК041A, reason: contains not printable characters */
        public static int m625041A041A041A() {
            return 19;
        }

        /* JADX INFO: renamed from: КККК041AК041A, reason: contains not printable characters */
        public static int m626041A041A() {
            return 1;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            C0057 c0057 = new C0057(this.f224042704270427, this.f2180427042704270427, this.f22704270427, this.f222042704270427, this.f225042704270427, this.f2190427042704270427, this.f226042704270427, this.f2200427042704270427, this.f2230427042704270427, continuation);
            int iM625041A041A041A = ((m625041A041A041A() + m626041A041A()) * m625041A041A041A()) % m624041A041A041A();
            int iM625041A041A041A2 = ((m625041A041A041A() + m626041A041A()) * m625041A041A041A()) % m624041A041A041A();
            m623041A041A041A041A();
            m623041A041A041A041A();
            return c0057;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM625041A041A041A = m625041A041A041A();
            int iM625041A041A041A2 = ((m625041A041A041A() + m626041A041A()) * m625041A041A041A()) % m624041A041A041A();
            m623041A041A041A041A();
            int iM626041A041A = (iM625041A041A041A * (m626041A041A() + iM625041A041A041A)) % m624041A041A041A();
            return m627040004000400((Continuation) obj);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f221042704270427;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                int iM625041A041A041A = ((m625041A041A041A() + m626041A041A()) * m625041A041A041A()) % m624041A041A041A();
                m623041A041A041A041A();
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
            rrdmyaixwdidvtq.p0.h(this.f224042704270427);
            αίαίίίί r3 = MMEController.access$getDelegate(this.f2180427042704270427);
            String str = this.f22704270427;
            byte[] bArr = this.f222042704270427;
            String str2 = this.f225042704270427;
            String str3 = this.f2190427042704270427;
            Map<String, String> map = this.f226042704270427;
            String str4 = this.f2200427042704270427;
            String str5 = this.f2230427042704270427;
            this.f221042704270427 = 1;
            Object objK = r3.k(str, bArr, str2, str3, map, str4, str5, this);
            int iM625041A041A041A2 = m625041A041A041A();
            int iM626041A041A = (iM625041A041A041A2 * (m626041A041A() + iM625041A041A041A2)) % m624041A041A041A();
            return objK == coroutine_suspended ? coroutine_suspended : objK;
        }

        @Nullable
        /* JADX INFO: renamed from: ЀЀ0400ЀЀ04000400, reason: contains not printable characters */
        public final Object m627040004000400(@Nullable Continuation<? super Map<String, ?>> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MMEController$θπθπθθπ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MMEController$authenticate$1", f = "MMEController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0058 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: Ч0427Ч04270427ЧЧ, reason: contains not printable characters */
        public final /* synthetic */ f.d f229042704270427;

        /* JADX INFO: renamed from: ЧЧ042704270427ЧЧ, reason: contains not printable characters */
        public final /* synthetic */ f.a f230042704270427;

        /* JADX INFO: renamed from: ЧЧ0427Ч0427ЧЧ, reason: contains not printable characters */
        public int f23104270427;

        /* JADX INFO: renamed from: ЧЧЧ04270427ЧЧ, reason: contains not printable characters */
        public final /* synthetic */ r f23204270427;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0058(r rVar, f.d dVar, f.a aVar, Continuation<? super C0058> continuation) {
            super(1, continuation);
            this.f23204270427 = rVar;
            this.f229042704270427 = dVar;
            this.f230042704270427 = aVar;
        }

        /* JADX INFO: renamed from: К041A041A041AК041AК, reason: contains not printable characters */
        public static int m628041A041A041A041A() {
            return 0;
        }

        /* JADX INFO: renamed from: К041AКК041A041AК, reason: contains not printable characters */
        public static int m629041A041A041A() {
            return 2;
        }

        /* JADX INFO: renamed from: КК041A041AК041AК, reason: contains not printable characters */
        public static int m630041A041A041A() {
            return 36;
        }

        /* JADX INFO: renamed from: КККК041A041AК, reason: contains not printable characters */
        public static int m631041A041A() {
            return 1;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            C0058 c0058 = MMEController.this.new C0058(this.f23204270427, this.f229042704270427, this.f230042704270427, continuation);
            int iM630041A041A041A = ((m630041A041A041A() + m631041A041A()) * m630041A041A041A()) % m629041A041A041A();
            m628041A041A041A041A();
            return c0058;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM630041A041A041A = m630041A041A041A();
            if ((iM630041A041A041A * (m631041A041A() + iM630041A041A041A)) % m629041A041A041A() != 0) {
                int iM630041A041A041A2 = m630041A041A041A();
                int iM631041A041A = (iM630041A041A041A2 * (m631041A041A() + iM630041A041A041A2)) % m629041A041A041A();
            }
            return m6320400040004000400((Continuation) obj);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f23104270427 != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ψψψψψψξ r6 = MMEController.access$getApiCore(MMEController.this);
            r rVar = this.f23204270427;
            int iM630041A041A041A = (m630041A041A041A() + m631041A041A()) * m630041A041A041A();
            int iM629041A041A041A = m629041A041A041A();
            int iM630041A041A041A2 = ((m630041A041A041A() + m631041A041A()) * m630041A041A041A()) % m629041A041A041A();
            m628041A041A041A041A();
            int i = iM630041A041A041A % iM629041A041A041A;
            m628041A041A041A041A();
            r6.s(rVar, this.f229042704270427, this.f230042704270427);
            return Unit.INSTANCE;
        }

        @Nullable
        /* JADX INFO: renamed from: ЀЀ040004000400Ѐ0400, reason: contains not printable characters */
        public final Object m6320400040004000400(@Nullable Continuation<? super Unit> continuation) {
            C0058 c0058Create = create(continuation);
            Unit unit = Unit.INSTANCE;
            int iM630041A041A041A = ((m630041A041A041A() + m631041A041A()) * m630041A041A041A()) % m629041A041A041A();
            m628041A041A041A041A();
            return c0058Create.invokeSuspend(unit);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MMEController$θπθπθππ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MMEController$whiteBoxCreateItem$1", f = "MMEController.kt", i = {}, l = {862}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0059 extends SuspendLambda implements Function1<Continuation<? super String>, Object> {

        /* JADX INFO: renamed from: Ѵ0474047404740474ѴѴ, reason: contains not printable characters */
        public int f2330474047404740474;

        /* JADX INFO: renamed from: Ѵ04740474ѴѴ0474Ѵ, reason: contains not printable characters */
        public final /* synthetic */ WhiteboxPolicy[] f234047404740474;

        /* JADX INFO: renamed from: Ѵ0474ѴѴѴ0474Ѵ, reason: contains not printable characters */
        public final /* synthetic */ String f23504740474;

        /* JADX INFO: renamed from: ѴѴ0474ѴѴ0474Ѵ, reason: contains not printable characters */
        public final /* synthetic */ byte[] f23604740474;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0059(String str, byte[] bArr, WhiteboxPolicy[] whiteboxPolicyArr, Continuation<? super C0059> continuation) {
            super(1, continuation);
            this.f23504740474 = str;
            this.f23604740474 = bArr;
            this.f234047404740474 = whiteboxPolicyArr;
        }

        /* JADX INFO: renamed from: Н041D041DН041D041DН, reason: contains not printable characters */
        public static int m633041D041D041D041D() {
            return 2;
        }

        /* JADX INFO: renamed from: Н041DНН041D041DН, reason: contains not printable characters */
        public static int m634041D041D041D() {
            return 0;
        }

        /* JADX INFO: renamed from: НН041DН041D041DН, reason: contains not printable characters */
        public static int m635041D041D041D() {
            return 1;
        }

        /* JADX INFO: renamed from: НННН041D041DН, reason: contains not printable characters */
        public static int m636041D041D() {
            return 37;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            C0059 c0059 = MMEController.this.new C0059(this.f23504740474, this.f23604740474, this.f234047404740474, continuation);
            int iM636041D041D = m636041D041D();
            int iM635041D041D041D = (iM636041D041D * (m635041D041D041D() + iM636041D041D)) % m633041D041D041D041D();
            int iM636041D041D2 = ((m636041D041D() + m635041D041D041D()) * m636041D041D()) % m633041D041D041D041D();
            m634041D041D041D();
            return c0059;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM636041D041D = ((m636041D041D() + m635041D041D041D()) * m636041D041D()) % m633041D041D041D041D();
            m634041D041D041D();
            int iM636041D041D2 = ((m636041D041D() + m635041D041D041D()) * m636041D041D()) % m633041D041D041D041D();
            m634041D041D041D();
            return m63704000400040004000400((Continuation) obj);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f2330474047404740474;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return MMEConstants.STORAGE_TYPE_SSE;
            }
            ResultKt.throwOnFailure(obj);
            int iM636041D041D = ((m636041D041D() + m635041D041D041D()) * m636041D041D()) % m633041D041D041D041D();
            m634041D041D041D();
            ψψψψψψξ r7 = MMEController.access$getApiCore(MMEController.this);
            String str = this.f23504740474;
            byte[] bArr = this.f23604740474;
            WhiteboxPolicy[] whiteboxPolicyArr = this.f234047404740474;
            WhiteboxPolicy[] whiteboxPolicyArr2 = (WhiteboxPolicy[]) Arrays.copyOf(whiteboxPolicyArr, whiteboxPolicyArr.length);
            this.f2330474047404740474 = 1;
            return r7.M(str, bArr, whiteboxPolicyArr2, this) == coroutine_suspended ? coroutine_suspended : MMEConstants.STORAGE_TYPE_SSE;
        }

        @Nullable
        /* JADX INFO: renamed from: ЀЀ04000400040004000400, reason: contains not printable characters */
        public final Object m63704000400040004000400(@Nullable Continuation<? super String> continuation) {
            C0059 c0059Create = create(continuation);
            Unit unit = Unit.INSTANCE;
            if (((m636041D041D() + m635041D041D041D()) * m636041D041D()) % m633041D041D041D041D() != m634041D041D041D()) {
                int iM636041D041D = ((m636041D041D() + m635041D041D041D()) * m636041D041D()) % m633041D041D041D041D();
                m634041D041D041D();
            }
            return c0059Create.invokeSuspend(unit);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MMEController$θπθππθπ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", "Lcom/inmobile/MalwareLog;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MMEController$getMalwareDetectionState$1", f = "MMEController.kt", i = {}, l = {838}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0060 extends SuspendLambda implements Function1<Continuation<? super MalwareLog>, Object> {

        /* JADX INFO: renamed from: Ч0427ЧЧЧ04270427, reason: contains not printable characters */
        public int f238042704270427;

        public C0060(Continuation<? super C0060> continuation) {
            super(1, continuation);
        }

        /* JADX INFO: renamed from: К041A041A041AК041A041A, reason: contains not printable characters */
        public static int m638041A041A041A041A041A() {
            return 0;
        }

        /* JADX INFO: renamed from: К041AКК041A041A041A, reason: contains not printable characters */
        public static int m639041A041A041A041A() {
            return 2;
        }

        /* JADX INFO: renamed from: КК041A041AК041A041A, reason: contains not printable characters */
        public static int m640041A041A041A041A() {
            return 52;
        }

        /* JADX INFO: renamed from: КККК041A041A041A, reason: contains not printable characters */
        public static int m641041A041A041A() {
            return 1;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            C0060 c0060 = MMEController.this.new C0060(continuation);
            int iM640041A041A041A041A = ((m640041A041A041A041A() + m641041A041A041A()) * m640041A041A041A041A()) % m639041A041A041A041A();
            m638041A041A041A041A041A();
            return c0060;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM640041A041A041A041A = ((m640041A041A041A041A() + m641041A041A041A()) * m640041A041A041A041A()) % m639041A041A041A041A();
            m638041A041A041A041A041A();
            return m6420400040004000400((Continuation) obj);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f238042704270427;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                int iM640041A041A041A041A = ((m640041A041A041A041A() + m641041A041A041A()) * m640041A041A041A041A()) % m639041A041A041A041A();
                m638041A041A041A041A041A();
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            MMEController mMEController = MMEController.this;
            int iM640041A041A041A041A2 = ((m640041A041A041A041A() + m641041A041A041A()) * m640041A041A041A041A()) % m639041A041A041A041A();
            m638041A041A041A041A041A();
            ψψψψψψξ r5 = MMEController.access$getApiCore(mMEController);
            this.f238042704270427 = 1;
            Object objB = r5.b(this);
            return objB == coroutine_suspended ? coroutine_suspended : objB;
        }

        @Nullable
        /* JADX INFO: renamed from: ЀЀ04000400Ѐ04000400, reason: contains not printable characters */
        public final Object m6420400040004000400(@Nullable Continuation<? super MalwareLog> continuation) {
            int iM640041A041A041A041A = m640041A041A041A041A();
            int iM641041A041A041A = (iM640041A041A041A041A * (m641041A041A041A() + iM640041A041A041A041A)) % m639041A041A041A041A();
            int iM640041A041A041A041A2 = m640041A041A041A041A();
            int iM641041A041A041A2 = (iM640041A041A041A041A2 * (m641041A041A041A() + iM640041A041A041A041A2)) % m639041A041A041A041A();
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MMEController$θππθθππ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010$\u0010\u0000\u001aD\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00040\u0004\u0018\u0001 \u0003* \u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00050\u0001H\u008a@"}, d2 = {"<anonymous>", "", "", "kotlin.jvm.PlatformType", "", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MMEController$unregister$1", f = "MMEController.kt", i = {}, l = {243}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0061 extends SuspendLambda implements Function1<Continuation<? super Map<String, Object>>, Object> {

        /* JADX INFO: renamed from: ѴѴ0474Ѵ0474ѴѴ, reason: contains not printable characters */
        public final /* synthetic */ String f24104740474;

        /* JADX INFO: renamed from: ѴѴѴѴ0474ѴѴ, reason: contains not printable characters */
        public int f2420474;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0061(String str, Continuation<? super C0061> continuation) {
            super(1, continuation);
            this.f24104740474 = str;
        }

        /* JADX INFO: renamed from: Н041D041DНН041DН, reason: contains not printable characters */
        public static int m643041D041D041D() {
            return 0;
        }

        /* JADX INFO: renamed from: Н041DННН041DН, reason: contains not printable characters */
        public static int m644041D041D() {
            return 1;
        }

        /* JADX INFO: renamed from: НН041DНН041DН, reason: contains not printable characters */
        public static int m645041D041D() {
            return 2;
        }

        /* JADX INFO: renamed from: ННННН041DН, reason: contains not printable characters */
        public static int m646041D() {
            return 74;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            if (((m646041D() + m644041D041D()) * m646041D()) % m645041D041D() != m643041D041D041D()) {
                int iM646041D = m646041D();
                int iM644041D041D = (iM646041D * (m644041D041D() + iM646041D)) % m645041D041D();
            }
            return MMEController.this.new C0061(this.f24104740474, continuation);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            if (((m646041D() + m644041D041D()) * m646041D()) % m645041D041D() != m643041D041D041D()) {
                int iM646041D = m646041D();
                int iM644041D041D = (iM646041D * (m644041D041D() + iM646041D)) % m645041D041D();
            }
            return m6470400040004000400((Continuation) obj);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            int iM646041D = m646041D();
            int iM644041D041D = (iM646041D * (m644041D041D() + iM646041D)) % m645041D041D();
            int iM646041D2 = ((m646041D() + m644041D041D()) * m646041D()) % m645041D041D();
            m643041D041D041D();
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f2420474;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                αίαίίίί r4 = MMEController.access$getDelegate(MMEController.this);
                String str = this.f24104740474;
                this.f2420474 = 1;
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
        public final Object m6470400040004000400(@Nullable Continuation<? super Map<String, Object>> continuation) {
            C0061 c0061Create = create(continuation);
            Unit unit = Unit.INSTANCE;
            if (((m646041D() + m644041D041D()) * m646041D()) % m645041D041D() != m643041D041D041D()) {
                int iM646041D = ((m646041D() + m644041D041D()) * m646041D()) % m645041D041D();
                m643041D041D041D();
            }
            return c0061Create.invokeSuspend(unit);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MMEController$θππθπθπ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010$\u0010\u0000\u001aD\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00040\u0004\u0018\u0001 \u0003* \u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00050\u0001H\u008a@"}, d2 = {"<anonymous>", "", "", "kotlin.jvm.PlatformType", "", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MMEController$doSendLogs$1", f = "MMEController.kt", i = {}, l = {508}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0062 extends SuspendLambda implements Function1<Continuation<? super Map<String, Object>>, Object> {

        /* JADX INFO: renamed from: Ч042704270427ЧЧ0427, reason: contains not printable characters */
        public final /* synthetic */ String f2430427042704270427;

        /* JADX INFO: renamed from: Ч04270427Ч0427Ч0427, reason: contains not printable characters */
        public final /* synthetic */ String f2440427042704270427;

        /* JADX INFO: renamed from: Ч0427Ч04270427Ч0427, reason: contains not printable characters */
        public final /* synthetic */ MMEConstants.MLEventType f2450427042704270427;

        /* JADX INFO: renamed from: Ч0427ЧЧ0427Ч0427, reason: contains not printable characters */
        public final /* synthetic */ List<String> f246042704270427;

        /* JADX INFO: renamed from: ЧЧ04270427ЧЧ0427, reason: contains not printable characters */
        public int f247042704270427;

        /* JADX INFO: renamed from: ЧЧ0427Ч0427Ч0427, reason: contains not printable characters */
        public final /* synthetic */ Map<String, String> f248042704270427;

        /* JADX INFO: renamed from: ЧЧЧ04270427Ч0427, reason: contains not printable characters */
        public final /* synthetic */ Map<MMEConstants.DISCLOSURES, Boolean> f249042704270427;

        /* JADX INFO: renamed from: ЧЧЧЧ0427Ч0427, reason: contains not printable characters */
        public final /* synthetic */ MMEController f25004270427;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0062(String str, MMEController mMEController, List<String> list, Map<String, String> map, String str2, Map<MMEConstants.DISCLOSURES, Boolean> map2, MMEConstants.MLEventType mLEventType, Continuation<? super C0062> continuation) {
            super(1, continuation);
            this.f2430427042704270427 = str;
            this.f25004270427 = mMEController;
            this.f246042704270427 = list;
            this.f248042704270427 = map;
            this.f2440427042704270427 = str2;
            this.f249042704270427 = map2;
            this.f2450427042704270427 = mLEventType;
        }

        /* JADX INFO: renamed from: К041A041A041A041AК041A, reason: contains not printable characters */
        public static int m648041A041A041A041A041A() {
            return 1;
        }

        /* JADX INFO: renamed from: К041AККК041A041A, reason: contains not printable characters */
        public static int m649041A041A041A() {
            return 0;
        }

        /* JADX INFO: renamed from: КК041A041A041AК041A, reason: contains not printable characters */
        public static int m650041A041A041A041A() {
            return 76;
        }

        /* JADX INFO: renamed from: ККККК041A041A, reason: contains not printable characters */
        public static int m651041A041A() {
            return 2;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            C0062 c0062 = new C0062(this.f2430427042704270427, this.f25004270427, this.f246042704270427, this.f248042704270427, this.f2440427042704270427, this.f249042704270427, this.f2450427042704270427, continuation);
            int iM650041A041A041A041A = m650041A041A041A041A();
            if ((iM650041A041A041A041A * (m648041A041A041A041A041A() + iM650041A041A041A041A)) % m651041A041A() != 0) {
                int iM650041A041A041A041A2 = m650041A041A041A041A();
                int iM648041A041A041A041A041A = (iM650041A041A041A041A2 * (m648041A041A041A041A041A() + iM650041A041A041A041A2)) % m651041A041A();
            }
            return c0062;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            if (((m650041A041A041A041A() + m648041A041A041A041A041A()) * m650041A041A041A041A()) % m651041A041A() != m649041A041A041A()) {
                int iM650041A041A041A041A = ((m650041A041A041A041A() + m648041A041A041A041A041A()) * m650041A041A041A041A()) % m651041A041A();
                m649041A041A041A();
            }
            return m652040004000400((Continuation) obj);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws InvalidParameterException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f247042704270427;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            String str = this.f2430427042704270427;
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
            αίαίίίί r3 = MMEController.access$getDelegate(this.f25004270427);
            List<String> listEmptyList = this.f246042704270427;
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            Map<String, String> map = this.f248042704270427;
            String str2 = this.f2440427042704270427;
            String str3 = this.f2430427042704270427;
            Map<MMEConstants.DISCLOSURES, Boolean> map2 = this.f249042704270427;
            MMEConstants.MLEventType mLEventType = this.f2450427042704270427;
            this.f247042704270427 = 1;
            Object objM = r3.m(listEmptyList, map, str2, str3, map2, mLEventType, this);
            return objM == coroutine_suspended ? coroutine_suspended : objM;
        }

        @Nullable
        /* JADX INFO: renamed from: ЀЀЀ0400Ѐ04000400, reason: contains not printable characters */
        public final Object m652040004000400(@Nullable Continuation<? super Map<String, Object>> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MMEController$θπππθθπ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/inmobile/sse/MMECommon;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class C0063 extends Lambda implements Function0<αίαίίίί> {

        /* JADX INFO: renamed from: ЧЧЧЧЧ0427Ч, reason: contains not printable characters */
        public static final C0063 f2510427;

        static {
            if (((m655041A041A041A041A() + m656041A()) * m655041A041A041A041A()) % m654041A041A() != m653041A041A041A041A041A()) {
                int iM655041A041A041A041A = ((m655041A041A041A041A() + m656041A()) * m655041A041A041A041A()) % m654041A041A();
                m653041A041A041A041A041A();
            }
            f2510427 = new C0063();
        }

        public C0063() {
            super(0);
        }

        /* JADX INFO: renamed from: К041A041A041A041A041AК, reason: contains not printable characters */
        public static int m653041A041A041A041A041A() {
            return 0;
        }

        /* JADX INFO: renamed from: К041AКККК041A, reason: contains not printable characters */
        public static int m654041A041A() {
            return 2;
        }

        /* JADX INFO: renamed from: КК041A041A041A041AК, reason: contains not printable characters */
        public static int m655041A041A041A041A() {
            return 62;
        }

        /* JADX INFO: renamed from: КККККК041A, reason: contains not printable characters */
        public static int m656041A() {
            return 1;
        }

        @NotNull
        /* JADX INFO: renamed from: ЀЀЀЀЀ04000400, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public final αίαίίίί invoke() {
            n0.d dVar = n0.u;
            if (((m655041A041A041A041A() + m656041A()) * m655041A041A041A041A()) % m654041A041A() != m653041A041A041A041A041A()) {
                int iM655041A041A041A041A = ((m655041A041A041A041A() + m656041A()) * m655041A041A041A041A()) % m654041A041A();
                m653041A041A041A041A041A();
            }
            return dVar.a().m();
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MMEController$θπππθππ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MMEController$whiteBoxReadItem$1", f = "MMEController.kt", i = {}, l = {886}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0064 extends SuspendLambda implements Function1<Continuation<? super byte[]>, Object> {

        /* JADX INFO: renamed from: Ѵ04740474Ѵ04740474Ѵ, reason: contains not printable characters */
        public final /* synthetic */ WhiteboxPolicy[] f2520474047404740474;

        /* JADX INFO: renamed from: ѴѴ0474Ѵ04740474Ѵ, reason: contains not printable characters */
        public final /* synthetic */ String f254047404740474;

        /* JADX INFO: renamed from: ѴѴѴѴ04740474Ѵ, reason: contains not printable characters */
        public int f25504740474;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0064(String str, WhiteboxPolicy[] whiteboxPolicyArr, Continuation<? super C0064> continuation) {
            super(1, continuation);
            this.f254047404740474 = str;
            this.f2520474047404740474 = whiteboxPolicyArr;
        }

        /* JADX INFO: renamed from: Н041D041DННН041D, reason: contains not printable characters */
        public static int m658041D041D041D() {
            return 0;
        }

        /* JADX INFO: renamed from: Н041DНННН041D, reason: contains not printable characters */
        public static int m659041D041D() {
            return 1;
        }

        /* JADX INFO: renamed from: НН041DННН041D, reason: contains not printable characters */
        public static int m660041D041D() {
            return 2;
        }

        /* JADX INFO: renamed from: НННННН041D, reason: contains not printable characters */
        public static int m661041D() {
            return 73;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            C0064 c0064 = MMEController.this.new C0064(this.f254047404740474, this.f2520474047404740474, continuation);
            int iM661041D = m661041D();
            int iM659041D041D = (iM661041D * (m659041D041D() + iM661041D)) % m660041D041D();
            return c0064;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM661041D = m661041D();
            int iM659041D041D = (iM661041D * (m659041D041D() + iM661041D)) % m660041D041D();
            Object objM6620408 = m6620408((Continuation) obj);
            int iM661041D2 = m661041D();
            int iM659041D041D2 = (iM661041D2 * (m659041D041D() + iM661041D2)) % m660041D041D();
            return objM6620408;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f25504740474;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                int iM661041D = m661041D();
                int iM659041D041D = (iM661041D * (m659041D041D() + iM661041D)) % m660041D041D();
                int iM661041D2 = m661041D();
                int iM659041D041D2 = (iM661041D2 * (m659041D041D() + iM661041D2)) % m660041D041D();
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            ψψψψψψξ r6 = MMEController.access$getApiCore(MMEController.this);
            String str = this.f254047404740474;
            WhiteboxPolicy[] whiteboxPolicyArr = this.f2520474047404740474;
            WhiteboxPolicy[] whiteboxPolicyArr2 = (WhiteboxPolicy[]) Arrays.copyOf(whiteboxPolicyArr, whiteboxPolicyArr.length);
            this.f25504740474 = 1;
            Object objN = r6.N(str, whiteboxPolicyArr2, this);
            return objN == coroutine_suspended ? coroutine_suspended : objN;
        }

        @Nullable
        /* JADX INFO: renamed from: ЈЈ0408ЈЈЈЈ, reason: contains not printable characters */
        public final Object m6620408(@Nullable Continuation<? super byte[]> continuation) {
            C0064 c0064Create = create(continuation);
            int iM661041D = ((m661041D() + m659041D041D()) * m661041D()) % m660041D041D();
            int iM661041D2 = ((m661041D() + m659041D041D()) * m661041D()) % m660041D041D();
            m658041D041D041D();
            m658041D041D041D();
            return c0064Create.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MMEController$θππππθπ, reason: from Kotlin metadata */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.inmobile.MMEController$getUbaInstanceInternal$1$1", f = "MMEController.kt", i = {}, l = {InMobileRootLogCallback.f2904420442}, m = "invokeSuspend", n = {}, s = {})
    public static final class p0 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: ЧЧ04270427Ч04270427, reason: contains not printable characters */
        public int f2560427042704270427;

        public p0(Continuation<? super p0> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: КК041A041A041A041A041A, reason: contains not printable characters */
        public static int m663041A041A041A041A041A() {
            return 56;
        }

        /* JADX INFO: renamed from: Н041D041DНННН, reason: contains not printable characters */
        public static int m664041D041D() {
            return 2;
        }

        /* JADX INFO: renamed from: Н041DННННН, reason: contains not printable characters */
        public static int m665041D() {
            return 0;
        }

        /* JADX INFO: renamed from: НН041DНННН, reason: contains not printable characters */
        public static int m666041D() {
            return 1;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            int iM663041A041A041A041A041A = ((m663041A041A041A041A041A() + m666041D()) * m663041A041A041A041A041A()) % m664041D041D();
            m665041D();
            p0 p0Var = new p0(continuation);
            int iM663041A041A041A041A041A2 = m663041A041A041A041A041A();
            int iM666041D = (iM663041A041A041A041A041A2 * (m666041D() + iM663041A041A041A041A041A2)) % m664041D041D();
            return p0Var;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            Object objM667040004000400 = m667040004000400((kotlinx.coroutines.p0) obj, (Continuation) obj2);
            int iM663041A041A041A041A041A = m663041A041A041A041A041A();
            if ((iM663041A041A041A041A041A * (m666041D() + iM663041A041A041A041A041A)) % m664041D041D() != 0) {
                int iM663041A041A041A041A041A2 = m663041A041A041A041A041A();
                int iM666041D = (iM663041A041A041A041A041A2 * (m666041D() + iM663041A041A041A041A041A2)) % m664041D041D();
            }
            return objM667040004000400;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f2560427042704270427;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                q0 q0Var = q0.a;
                this.f2560427042704270427 = 1;
                if (q0Var.b("a_apiStatsMMEControllerGetUbaInstance", this) == coroutine_suspended) {
                    int iM663041A041A041A041A041A = m663041A041A041A041A041A();
                    int iM666041D = (iM663041A041A041A041A041A * (m666041D() + iM663041A041A041A041A041A)) % m664041D041D();
                    int iM663041A041A041A041A041A2 = ((m663041A041A041A041A041A() + m666041D()) * m663041A041A041A041A041A()) % m664041D041D();
                    m665041D();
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
        public final Object m667040004000400(@NotNull kotlinx.coroutines.p0 p0Var, @Nullable Continuation<? super Unit> continuation) {
            int iM663041A041A041A041A041A = ((m663041A041A041A041A041A() + m666041D()) * m663041A041A041A041A041A()) % m664041D041D();
            m665041D();
            int iM663041A041A041A041A041A2 = ((m663041A041A041A041A041A() + m666041D()) * m663041A041A041A041A041A()) % m664041D041D();
            m665041D();
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    static {
        int i = f1660476047604760476;
        if (((f16504760476047604760476 + i) * i) % f164041A != f163041A041A) {
            f1660476047604760476 = m551041A();
            f163041A041A = 16;
        }
        Object obj = new Object();
        int i2 = f1660476047604760476;
        if ((i2 * (f16504760476047604760476 + i2)) % f164041A != 0) {
            f1660476047604760476 = m551041A();
            f163041A041A = m551041A();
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
        int i = f1660476047604760476;
        int iM552041A = i * (m552041A() + i);
        int iM550041A041A = m550041A041A();
        int i2 = f1660476047604760476;
        if ((i2 * (f16504760476047604760476 + i2)) % f164041A != 0) {
            f1660476047604760476 = m551041A();
            f163041A041A = 97;
        }
        if (iM552041A % iM550041A041A != 0) {
            f1660476047604760476 = m551041A();
            f163041A041A = 40;
        }
        return apiCore;
    }

    public static final /* synthetic */ αίαίίίί access$getDelegate(MMEController mMEController) {
        if (((m551041A() + f16504760476047604760476) * m551041A()) % f164041A != m55304760476047604760476()) {
            int i = f1660476047604760476;
            if ((i * (f16504760476047604760476 + i)) % f164041A != 0) {
                f1660476047604760476 = m551041A();
                f163041A041A = m551041A();
            }
            f1660476047604760476 = m551041A();
            f163041A041A = 38;
        }
        return mMEController.getDelegate();
    }

    public static final /* synthetic */ Object access$getLockUba$cp() {
        int i = f1660476047604760476;
        if ((i * (f16504760476047604760476 + i)) % f164041A != 0) {
            f1660476047604760476 = m551041A();
            f163041A041A = m551041A();
        }
        Object obj = lockUba;
        int i2 = f1660476047604760476;
        if (((f16504760476047604760476 + i2) * i2) % m550041A041A() != f163041A041A) {
            f1660476047604760476 = m551041A();
            f163041A041A = m551041A();
        }
        return obj;
    }

    private final void doGetPendingMessagesFromServer(String uID, String serverURL, InMobileCallback<List<InAuthenticateMessage>> callback) {
        kotlinx.coroutines.p0 p0Var = this.scope;
        int i = f1660476047604760476;
        if ((i * (f16504760476047604760476 + i)) % f164041A != 0) {
            f1660476047604760476 = 70;
            f163041A041A = m551041A();
        }
        C0046 c0046 = new C0046(uID, serverURL, null);
        int i2 = f1660476047604760476;
        if ((i2 * (f16504760476047604760476 + i2)) % m550041A041A() != 0) {
            f1660476047604760476 = m551041A();
            f163041A041A = m551041A();
        }
        rrdmyaixwdidvtq.p0.i(p0Var, "3008", "MMEController:getPendingMessagesFromServer:", callback, c0046);
    }

    public static /* synthetic */ void doGetPendingMessagesFromServer$default(MMEController mMEController, String str, String str2, InMobileCallback inMobileCallback, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        int i2 = f1660476047604760476;
        if ((i2 * (f16504760476047604760476 + i2)) % f164041A != 0) {
            f1660476047604760476 = m551041A();
            f163041A041A = m551041A();
        }
        int i3 = f1660476047604760476;
        if (((f16504760476047604760476 + i3) * i3) % f164041A != f163041A041A) {
            f1660476047604760476 = m551041A();
            f163041A041A = m551041A();
        }
        mMEController.doGetPendingMessagesFromServer(str, str2, inMobileCallback);
    }

    private final void doInitiate(Application application, String accountGUID, String advertisingID, String applicationID, Map<String, String> customMap, String deviceToken, byte[] serverKeysMessage, String serverUrl, InMobileCallback<Map<String, Object>> callback) {
        String str;
        kotlinx.coroutines.p0 p0Var = this.scope;
        if (advertisingID == null || customMap == null || deviceToken == null) {
            if (((m551041A() + f16504760476047604760476) * m551041A()) % f164041A != f163041A041A) {
                f1660476047604760476 = 8;
                f163041A041A = 1;
            }
            str = "a_apiStatsInitiateOverloads";
        } else {
            str = "a_apiStatsInitiate";
        }
        C0057 c0057 = new C0057(application, this, accountGUID, serverKeysMessage, applicationID, advertisingID, customMap, serverUrl, deviceToken, null);
        int i = f1660476047604760476;
        if ((i * (m552041A() + i)) % f164041A != 0) {
            f1660476047604760476 = m551041A();
            f163041A041A = m551041A();
        }
        rrdmyaixwdidvtq.p0.i(p0Var, "7000", str, callback, c0057);
    }

    private final void doSendCustomLog(Map<String, String> customLogMap, String transactionId, String serverURL, Map<MMEConstants.DISCLOSURES, Boolean> disclosureMap, MMEConstants.MLEventType eventType, InMobileStringObjectMapCallback callback) {
        kotlinx.coroutines.p0 p0Var = this.scope;
        String str = transactionId == null ? "a_apiStatsSendLogsCustomOverloads" : "a_apiStatsMmeControllerSendCustomLogs";
        C0052 c0052 = new C0052(serverURL, customLogMap, this, transactionId, disclosureMap, eventType, null);
        int i = f1660476047604760476;
        if ((i * (f16504760476047604760476 + i)) % f164041A != 0) {
            f1660476047604760476 = m551041A();
            f163041A041A = 54;
        }
        rrdmyaixwdidvtq.p0.i(p0Var, "7003", str, callback, c0052);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void doSendCustomLog$default(MMEController mMEController, Map map, String str, String str2, Map map2, MMEConstants.MLEventType mLEventType, InMobileStringObjectMapCallback inMobileStringObjectMapCallback, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        int i2 = i & 8;
        int i3 = f1660476047604760476;
        if ((i3 * (m552041A() + i3)) % f164041A != 0) {
            f1660476047604760476 = m551041A();
            f163041A041A = m551041A();
        }
        if (i2 != 0) {
            map2 = null;
        }
        int i4 = i & 16;
        int i5 = f1660476047604760476;
        if (((f16504760476047604760476 + i5) * i5) % f164041A != m55304760476047604760476()) {
            f1660476047604760476 = m551041A();
            f163041A041A = 79;
        }
        if (i4 != 0) {
            mLEventType = null;
        }
        mMEController.doSendCustomLog(map, str, str2, map2, mLEventType, inMobileStringObjectMapCallback);
    }

    private final void doSendLogs(List<String> logSelectionList, Map<String, String> customMap, String transactionId, String serverURL, Map<MMEConstants.DISCLOSURES, Boolean> disclosureMap, MMEConstants.MLEventType eventType, InMobileStringObjectMapCallback callback) {
        kotlinx.coroutines.p0 p0Var = this.scope;
        String str = (logSelectionList == null || customMap == null || transactionId == null) ? "a_apiStatsSendLogsOverloads" : "a_apiStatsMmeControllerSendLogs";
        int i = f1660476047604760476;
        if (((f16504760476047604760476 + i) * i) % f164041A != f163041A041A) {
            f1660476047604760476 = 65;
            f163041A041A = 71;
        }
        C0062 c0062 = new C0062(serverURL, this, logSelectionList, customMap, transactionId, disclosureMap, eventType, null);
        int i2 = f1660476047604760476;
        if (((f16504760476047604760476 + i2) * i2) % m550041A041A() != f163041A041A) {
            f1660476047604760476 = 31;
            f163041A041A = 44;
        }
        rrdmyaixwdidvtq.p0.i(p0Var, "7002", str, callback, c0062);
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
        int i2 = f1660476047604760476;
        if (((f16504760476047604760476 + i2) * i2) % f164041A != m55304760476047604760476()) {
            f1660476047604760476 = 78;
            f163041A041A = m551041A();
            int i3 = f1660476047604760476;
            if ((i3 * (m552041A() + i3)) % f164041A != 0) {
                f1660476047604760476 = 0;
                f163041A041A = m551041A();
            }
        }
        mMEController.doSendLogs(list, map, str, str2, map2, mLEventType, inMobileStringObjectMapCallback);
    }

    private final ψψψψψψξ getApiCore() {
        int i = f1660476047604760476;
        if (((f16504760476047604760476 + i) * i) % f164041A != f163041A041A) {
            f1660476047604760476 = 4;
            f163041A041A = 20;
        }
        return (ψψψψψψξ) this.apiCore.getValue();
    }

    private final Context getContext() {
        int i = f1660476047604760476;
        if ((i * (f16504760476047604760476 + i)) % f164041A != 0) {
            f1660476047604760476 = m551041A();
            f16504760476047604760476 = 59;
        }
        int i2 = f1660476047604760476;
        if (((f16504760476047604760476 + i2) * i2) % f164041A != m55304760476047604760476()) {
            f1660476047604760476 = 56;
            f16504760476047604760476 = 30;
        }
        return (Context) this.context.getValue();
    }

    private final αίαίίίί getDelegate() {
        αίαίίίί r2 = (αίαίίίί) this.delegate.getValue();
        if (((m551041A() + f16504760476047604760476) * m551041A()) % f164041A != m55304760476047604760476()) {
            f1660476047604760476 = m551041A();
            f163041A041A = m551041A();
        }
        return r2;
    }

    @NotNull
    public static final MMEController getInstance() {
        MMEController companion = INSTANCE.getInstance();
        int i = f1660476047604760476;
        int i2 = f16504760476047604760476;
        int i3 = f164041A;
        int i4 = ((i + i2) * i) % i3;
        int i5 = f163041A041A;
        if (i4 != i5) {
            if (((i2 + i) * i) % i3 != i5) {
                f1660476047604760476 = 52;
                f163041A041A = 37;
            }
            f1660476047604760476 = m551041A();
            f163041A041A = 63;
        }
        return companion;
    }

    @JvmStatic
    @Nullable
    public static final Uba getUbaInstance() throws SDKLicenseException, SdkNotRegisteredException, PackageManager.NameNotFoundException, UbaUrlNotSetException {
        Uba ubaInstance = INSTANCE.getUbaInstance();
        int i = f1660476047604760476;
        if (((f16504760476047604760476 + i) * i) % f164041A != f163041A041A) {
            f1660476047604760476 = m551041A();
            f163041A041A = 89;
        }
        return ubaInstance;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void sendCustomLog$default(MMEController mMEController, Map map, String str, String str2, Map map2, InMobileStringObjectMapCallback inMobileStringObjectMapCallback, int i, Object obj) {
        int i2 = i & 1;
        int i3 = f1660476047604760476;
        if ((i3 * (f16504760476047604760476 + i3)) % f164041A != 0) {
            f1660476047604760476 = m551041A();
            f163041A041A = m551041A();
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
        int i4 = f1660476047604760476;
        if (((f16504760476047604760476 + i4) * i4) % f164041A != m55304760476047604760476()) {
            f1660476047604760476 = 52;
            f163041A041A = m551041A();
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
        int i2 = f1660476047604760476;
        int i3 = f16504760476047604760476;
        int i4 = f164041A;
        int i5 = ((i2 + i3) * i2) % i4;
        int i6 = f163041A041A;
        if (i5 != i6) {
            if (((i3 + i2) * i2) % i4 != i6) {
                f1660476047604760476 = m551041A();
                f163041A041A = m551041A();
            }
            f1660476047604760476 = 48;
            f163041A041A = 58;
        }
        mMEController.sendLogs(list, map, str, str2, map2, mLEventType, inMobileStringObjectMapCallback);
    }

    /* JADX INFO: renamed from: К041AК041AККК, reason: contains not printable characters */
    public static int m550041A041A() {
        return 2;
    }

    /* JADX INFO: renamed from: КК041AКККК, reason: contains not printable characters */
    public static int m551041A() {
        return 28;
    }

    /* JADX INFO: renamed from: ККК041AККК, reason: contains not printable characters */
    public static int m552041A() {
        return 1;
    }

    /* JADX INFO: renamed from: Ѷ0476Ѷ0476047604760476, reason: contains not printable characters */
    public static int m55304760476047604760476() {
        return 0;
    }

    public final void authenticate(@NotNull Application application, @NotNull r activity, @NotNull f.d promptInfo, @NotNull f.a callback) throws InMobileException {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(promptInfo, "promptInfo");
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i = f1660476047604760476;
        if ((i * (f16504760476047604760476 + i)) % f164041A != 0) {
            f1660476047604760476 = 29;
            f163041A041A = 87;
        }
        rrdmyaixwdidvtq.p0.g("7018", "a_apiStatsMMEControllerauthenticate", new C0058(activity, promptInfo, callback, null));
    }

    public final void getLocalModelState(@NotNull InMobileLocalModelLogCallback callback) {
        int i = f1660476047604760476;
        if (((f16504760476047604760476 + i) * i) % f164041A != f163041A041A) {
            f1660476047604760476 = 80;
            f163041A041A = 55;
        }
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (((m551041A() + f16504760476047604760476) * m551041A()) % f164041A != f163041A041A) {
            f1660476047604760476 = m551041A();
            f163041A041A = 63;
        }
        getLocalModelState(callback);
    }

    public final void getMalwareDetectionState(@NotNull InMobileMalwareLogCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i = f1660476047604760476;
        if ((i * (f16504760476047604760476 + i)) % f164041A != 0) {
            f1660476047604760476 = 91;
            f163041A041A = 1;
        }
        rrdmyaixwdidvtq.p0.i(this.scope, "7008", "a_apiStatsMmeControllerGetMalwareDetection", callback, new C0060(null));
    }

    public final void getPendingMessagesFromServer(@NotNull String serverURL, @NotNull InMobileCallback<List<InAuthenticateMessage>> callback) {
        Intrinsics.checkNotNullParameter(serverURL, "serverURL");
        int i = f1660476047604760476;
        int i2 = f16504760476047604760476;
        int i3 = (i + i2) * i;
        if ((i * (i2 + i)) % f164041A != 0) {
            f1660476047604760476 = m551041A();
            f163041A041A = m551041A();
        }
        if (i3 % f164041A != f163041A041A) {
            f1660476047604760476 = m551041A();
            f163041A041A = m551041A();
        }
        Intrinsics.checkNotNullParameter(callback, "callback");
        doGetPendingMessagesFromServer(null, serverURL, callback);
    }

    public final void getRootDetectionState(@NotNull InMobileRootLogCallback callback) {
        int i = f1660476047604760476;
        if ((i * (f16504760476047604760476 + i)) % f164041A != 0) {
            f1660476047604760476 = m551041A();
            int iM551041A = m551041A();
            f163041A041A = iM551041A;
            int i2 = f1660476047604760476;
            if (((f16504760476047604760476 + i2) * i2) % f164041A != iM551041A) {
                f1660476047604760476 = 36;
                f163041A041A = 3;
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
        if (((f1660476047604760476 + m552041A()) * f1660476047604760476) % m550041A041A() != f163041A041A) {
            f1660476047604760476 = 86;
            f163041A041A = m551041A();
        }
        doInitiate(application, accountGUID, null, applicationID, null, null, serverKeysMessage, serverURL, callback);
    }

    public final void requestListUpdate(@NotNull List<String> requestSelectionList, @NotNull String serverURL, @NotNull InMobileStringObjectMapCallback callback) {
        int i = f1660476047604760476;
        if ((i * (f16504760476047604760476 + i)) % f164041A != 0) {
            f1660476047604760476 = m551041A();
            f163041A041A = 68;
        }
        Intrinsics.checkNotNullParameter(requestSelectionList, "requestSelectionList");
        Intrinsics.checkNotNullParameter(serverURL, "serverURL");
        if (((m551041A() + f16504760476047604760476) * m551041A()) % f164041A != f163041A041A) {
            f1660476047604760476 = m551041A();
            f163041A041A = m551041A();
        }
        Intrinsics.checkNotNullParameter(callback, "callback");
        requestListUpdate(requestSelectionList, null, serverURL, callback);
    }

    @NotNull
    public final String requestListVersion(@NotNull String signatureFile) throws InMobileException {
        Intrinsics.checkNotNullParameter(signatureFile, "signatureFile");
        C0056 c0056 = new C0056(signatureFile, null);
        int i = f1660476047604760476;
        if (((f16504760476047604760476 + i) * i) % f164041A != f163041A041A) {
            f1660476047604760476 = m551041A();
            f163041A041A = 21;
        }
        return (String) rrdmyaixwdidvtq.p0.g("7004", "a_apiStatsMmeControllerRequestListVersion", c0056);
    }

    public final void sendCustomLog(@Nullable Map<String, String> customLogMap, @Nullable String serverURL, @NotNull InMobileStringObjectMapCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i = f1660476047604760476;
        if (((f16504760476047604760476 + i) * i) % f164041A != f163041A041A) {
            f1660476047604760476 = m551041A();
            f163041A041A = 34;
        }
        doSendCustomLog$default(this, customLogMap, null, serverURL, null, null, callback, 26, null);
    }

    public final void sendCustomerResponse(@NotNull String response, @NotNull InAuthenticateMessage inAuthenticateMessage, @NotNull String serverURL, @NotNull InMobileCallback<Map<String, Object>> callback) {
        if (((f1660476047604760476 + m552041A()) * f1660476047604760476) % f164041A != f163041A041A) {
            f1660476047604760476 = m551041A();
            f163041A041A = m551041A();
        }
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(inAuthenticateMessage, "inAuthenticateMessage");
        Intrinsics.checkNotNullParameter(serverURL, "serverURL");
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i = f1660476047604760476;
        if ((i * (f16504760476047604760476 + i)) % f164041A != 0) {
            f1660476047604760476 = m551041A();
            f163041A041A = m551041A();
        }
        sendCustomerResponse(response, inAuthenticateMessage, serverURL, null, null, callback);
    }

    public final void sendLogs(@Nullable String serverURL, @NotNull InMobileStringObjectMapCallback callback) {
        int i = f1660476047604760476;
        if ((i * (f16504760476047604760476 + i)) % m550041A041A() != 0) {
            f1660476047604760476 = 52;
            f163041A041A = m551041A();
        }
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i2 = f1660476047604760476;
        if (((f16504760476047604760476 + i2) * i2) % f164041A != f163041A041A) {
            f1660476047604760476 = m551041A();
            f163041A041A = m551041A();
        }
        doSendLogs$default(this, null, null, null, serverURL, null, null, callback, 55, null);
    }

    public final void unregister(@Nullable Context context, @NotNull String serverURL, @NotNull InMobileStringObjectMapCallback callback) {
        Intrinsics.checkNotNullParameter(serverURL, "serverURL");
        if (((f1660476047604760476 + m552041A()) * f1660476047604760476) % f164041A != f163041A041A) {
            f1660476047604760476 = m551041A();
            f163041A041A = 66;
        }
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i = f1660476047604760476;
        if (((f16504760476047604760476 + i) * i) % f164041A != f163041A041A) {
            f1660476047604760476 = 71;
            f163041A041A = m551041A();
        }
        rrdmyaixwdidvtq.p0.h(context);
        unregister(serverURL, callback);
    }

    public final void updateDeviceToken(@Nullable String deviceToken, @Nullable String serverURL, @NotNull InMobileCallback<Map<String, Object>> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        kotlinx.coroutines.p0 p0Var = this.scope;
        int i = f1660476047604760476;
        if (((f16504760476047604760476 + i) * i) % f164041A != f163041A041A) {
            f1660476047604760476 = 13;
            f163041A041A = m551041A();
        }
        rrdmyaixwdidvtq.p0.i(p0Var, "3008", "MMEController:updateDeviceToken:", callback, new C0049(deviceToken, serverURL, null));
    }

    @NotNull
    public final String whiteBoxCreateItem(@NotNull String filename, @NotNull byte[] data, @NotNull WhiteboxPolicy... policies) throws InMobileException {
        Intrinsics.checkNotNullParameter(filename, "filename");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(policies, "policies");
        C0059 c0059 = new C0059(filename, data, policies, null);
        int i = f1660476047604760476;
        if (((f16504760476047604760476 + i) * i) % f164041A != f163041A041A) {
            int iM551041A = m551041A();
            f1660476047604760476 = iM551041A;
            f163041A041A = 80;
            if ((iM551041A * (f16504760476047604760476 + iM551041A)) % f164041A != 0) {
                f1660476047604760476 = m551041A();
                f163041A041A = m551041A();
            }
        }
        return (String) rrdmyaixwdidvtq.p0.g("7011", "a_apiStatsMMEControllerwhiteBoxCreateItem", c0059);
    }

    @NotNull
    public final String whiteBoxDestroyItem(@NotNull String filename, @NotNull WhiteboxPolicy... policies) throws InMobileException {
        Intrinsics.checkNotNullParameter(filename, "filename");
        Intrinsics.checkNotNullParameter(policies, "policies");
        return (String) rrdmyaixwdidvtq.p0.g("7014", "a_apiStatsMMEControllerwhiteBoxDestroyItem", new C0054(filename, policies, null));
    }

    @NotNull
    public final byte[] whiteBoxReadItem(@NotNull String filename, @NotNull WhiteboxPolicy... policies) throws InMobileException {
        int i = f1660476047604760476;
        if ((i * (f16504760476047604760476 + i)) % f164041A != 0) {
            f1660476047604760476 = m551041A();
            f163041A041A = 18;
        }
        Intrinsics.checkNotNullParameter(filename, "filename");
        Intrinsics.checkNotNullParameter(policies, "policies");
        byte[] bArr = (byte[]) rrdmyaixwdidvtq.p0.g("7012", "a_apiStatsMMEControllerwhiteBoxReadItem", new C0064(filename, policies, null));
        int i2 = f1660476047604760476;
        if ((i2 * (f16504760476047604760476 + i2)) % f164041A != 0) {
            f1660476047604760476 = 6;
            f163041A041A = m551041A();
        }
        return bArr;
    }

    @NotNull
    public final String whiteBoxUpdateItem(@NotNull String filename, @NotNull byte[] data, @NotNull WhiteboxPolicy... policies) throws InMobileException {
        Intrinsics.checkNotNullParameter(filename, "filename");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(policies, "policies");
        int i = f1660476047604760476;
        if (((f16504760476047604760476 + i) * i) % m550041A041A() != f163041A041A) {
            f1660476047604760476 = 83;
            f163041A041A = 12;
        }
        return (String) rrdmyaixwdidvtq.p0.g("7013", "a_apiStatsMMEControllerwhiteBoxUpdateItem", new C0047(filename, data, policies, null));
    }

    public MMEController(@NotNull kotlinx.coroutines.p0 p0Var) {
        Intrinsics.checkNotNullParameter(p0Var, "scope");
        this.scope = p0Var;
        this.context = LazyKt.lazy(C0053.f2070427042704270427);
        this.apiCore = LazyKt.lazy(C0048.f18504270427);
        this.delegate = LazyKt.lazy(C0063.f2510427);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void sendCustomLog$default(MMEController mMEController, Map map, String str, String str2, Map map2, MMEConstants.MLEventType mLEventType, InMobileStringObjectMapCallback inMobileStringObjectMapCallback, int i, Object obj) {
        if ((i & 1) != 0) {
            map = null;
        }
        if ((i & 2) != 0) {
            str = null;
        }
        int i2 = f1660476047604760476;
        if ((i2 * (f16504760476047604760476 + i2)) % f164041A != 0) {
            f1660476047604760476 = m551041A();
            f163041A041A = m551041A();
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
        int i3 = f1660476047604760476;
        if (((f16504760476047604760476 + i3) * i3) % f164041A != f163041A041A) {
            f1660476047604760476 = 71;
            f163041A041A = m551041A();
        }
        mMEController.sendCustomLog(map, str, str2, map2, mLEventType, inMobileStringObjectMapCallback);
    }

    public final void getLocalModelState(@NotNull MMEConstants.MLEventType eventType, @NotNull InMobileLocalModelLogCallback callback) {
        Intrinsics.checkNotNullParameter(eventType, AnalyticsAttribute.EVENT_TYPE_ATTRIBUTE);
        int i = f1660476047604760476;
        if ((i * (f16504760476047604760476 + i)) % m550041A041A() != 0) {
            f1660476047604760476 = m551041A();
            f163041A041A = 89;
        }
        Intrinsics.checkNotNullParameter(callback, "callback");
        kotlinx.coroutines.p0 p0Var = this.scope;
        int i2 = f1660476047604760476;
        if ((i2 * (f16504760476047604760476 + i2)) % f164041A != 0) {
            f1660476047604760476 = m551041A();
            f163041A041A = m551041A();
        }
        rrdmyaixwdidvtq.p0.i(p0Var, "6027", "a_apiStatsGetLocalModelState", callback, new C0050(eventType, null));
    }

    public final void getPendingMessagesFromServer(@NotNull String uID, @NotNull String serverURL, @NotNull InMobileCallback<List<InAuthenticateMessage>> callback) {
        int i = f1660476047604760476;
        if (((f16504760476047604760476 + i) * i) % f164041A != f163041A041A) {
            f1660476047604760476 = m551041A();
            f163041A041A = 76;
        }
        Intrinsics.checkNotNullParameter(uID, "uID");
        Intrinsics.checkNotNullParameter(serverURL, "serverURL");
        Intrinsics.checkNotNullParameter(callback, "callback");
        doGetPendingMessagesFromServer(uID, serverURL, callback);
        int i2 = f1660476047604760476;
        if ((i2 * (f16504760476047604760476 + i2)) % f164041A != 0) {
            f1660476047604760476 = m551041A();
            f163041A041A = m551041A();
        }
    }

    public final void getRootDetectionState(boolean findHiddenBinaries, @NotNull InMobileRootLogCallback callback) {
        int i = f1660476047604760476;
        if (((f16504760476047604760476 + i) * i) % f164041A != m55304760476047604760476()) {
            f1660476047604760476 = 25;
            f163041A041A = m551041A();
        }
        Intrinsics.checkNotNullParameter(callback, "callback");
        rrdmyaixwdidvtq.p0.i(this.scope, "7007", "a_apiStatsgetRootDetectionState", callback, new C0055(findHiddenBinaries, null));
        int i2 = f1660476047604760476;
        if (((f16504760476047604760476 + i2) * i2) % f164041A != f163041A041A) {
            f1660476047604760476 = m551041A();
            f163041A041A = m551041A();
        }
    }

    public final void initiate(@NotNull Application application, @NotNull String accountGUID, @NotNull byte[] serverKeysMessage, @Nullable String applicationID, @Nullable String advertisingID, @NotNull String serverURL, @Nullable String deviceToken, @NotNull InMobileCallback<Map<String, Object>> callback) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(accountGUID, "accountGUID");
        Intrinsics.checkNotNullParameter(serverKeysMessage, "serverKeysMessage");
        Intrinsics.checkNotNullParameter(serverURL, "serverURL");
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i = f1660476047604760476;
        if (((f16504760476047604760476 + i) * i) % f164041A != f163041A041A) {
            int iM551041A = m551041A();
            f1660476047604760476 = iM551041A;
            if ((iM551041A * (f16504760476047604760476 + iM551041A)) % f164041A != 0) {
                f1660476047604760476 = 19;
                f163041A041A = 11;
            }
            f163041A041A = m551041A();
        }
        doInitiate(application, accountGUID, advertisingID, applicationID, null, deviceToken, serverKeysMessage, serverURL, callback);
    }

    public final void requestListUpdate(@NotNull List<String> requestSelectionList, @Nullable String deltaVersion, @NotNull String serverURL, @NotNull InMobileStringObjectMapCallback callback) {
        Intrinsics.checkNotNullParameter(requestSelectionList, "requestSelectionList");
        Intrinsics.checkNotNullParameter(serverURL, "serverURL");
        int i = f1660476047604760476;
        if ((i * (f16504760476047604760476 + i)) % m550041A041A() != 0) {
            f1660476047604760476 = 46;
            f163041A041A = 78;
        }
        Intrinsics.checkNotNullParameter(callback, "callback");
        kotlinx.coroutines.p0 p0Var = this.scope;
        String str = deltaVersion == null ? "a_apiStatsrequestListUpdateOverloads" : "a_apiStatsMmeControllerRequestListUpdate";
        C0045 c0045 = new C0045(requestSelectionList, deltaVersion, serverURL, null);
        int i2 = f1660476047604760476;
        if ((i2 * (f16504760476047604760476 + i2)) % m550041A041A() != 0) {
            f1660476047604760476 = 36;
            f163041A041A = m551041A();
        }
        rrdmyaixwdidvtq.p0.i(p0Var, "7005", str, callback, c0045);
    }

    public final void sendCustomLog(@Nullable Map<String, String> customLogMap, @Nullable String transactionId, @Nullable String serverURL, @NotNull InMobileStringObjectMapCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i = f1660476047604760476;
        int i2 = f16504760476047604760476;
        int i3 = (i + i2) * i;
        int i4 = f164041A;
        if (i3 % i4 != f163041A041A) {
            f1660476047604760476 = 25;
            f163041A041A = 81;
            if (((i2 + 25) * 25) % i4 != 81) {
                f1660476047604760476 = 41;
                f163041A041A = m551041A();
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
        C0051 c0051 = new C0051(response, inAuthenticateMessage, serverURL, eventId, priority, null);
        int iM552041A = f1660476047604760476 + m552041A();
        int i = f1660476047604760476;
        int i2 = f164041A;
        int i3 = (iM552041A * i) % i2;
        int i4 = f163041A041A;
        if (i3 != i4) {
            if (((f16504760476047604760476 + i) * i) % i2 != i4) {
                f1660476047604760476 = 35;
                f163041A041A = 9;
            }
            f1660476047604760476 = m551041A();
            f163041A041A = m551041A();
        }
        rrdmyaixwdidvtq.p0.i(p0Var, "3001", "MMEController:sendCustomerResponse:", callback, c0051);
    }

    public final void sendLogs(@Nullable String transactionId, @Nullable String serverURL, @NotNull InMobileStringObjectMapCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i = f1660476047604760476;
        if ((i * (f16504760476047604760476 + i)) % f164041A != 0) {
            f1660476047604760476 = 53;
            f163041A041A = m551041A();
        }
        doSendLogs$default(this, null, null, transactionId, serverURL, null, null, callback, 51, null);
        if (((m551041A() + f16504760476047604760476) * m551041A()) % f164041A != f163041A041A) {
            f1660476047604760476 = m551041A();
            f163041A041A = m551041A();
        }
    }

    @Deprecated(message = "Prefer the overload providing Context", replaceWith = @ReplaceWith(expression = "unregister(context, callback)", imports = {}))
    public final void unregister(@NotNull String serverURL, @NotNull InMobileStringObjectMapCallback callback) {
        Intrinsics.checkNotNullParameter(serverURL, "serverURL");
        Intrinsics.checkNotNullParameter(callback, "callback");
        kotlinx.coroutines.p0 p0Var = this.scope;
        if (((m551041A() + f16504760476047604760476) * m551041A()) % f164041A != m55304760476047604760476()) {
            f1660476047604760476 = m551041A();
            f163041A041A = m551041A();
        }
        C0061 c0061 = new C0061(serverURL, null);
        if (((m551041A() + m552041A()) * m551041A()) % f164041A != f163041A041A) {
            f1660476047604760476 = 90;
            f163041A041A = m551041A();
        }
        rrdmyaixwdidvtq.p0.i(p0Var, "7001", "a_apiStatsMMEControllerUnregister", callback, c0061);
    }

    public /* synthetic */ MMEController(kotlinx.coroutines.p0 p0Var, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? kotlinx.coroutines.q0.a(g1.a().plus(b3.b((f2) null, 1, (Object) null))) : p0Var);
    }

    public final void initiate(@NotNull Application application, @NotNull String accountGUID, @NotNull byte[] serverKeysMessage, @Nullable String applicationID, @Nullable String advertisingID, @Nullable Map<String, String> customMap, @NotNull String serverURL, @NotNull InMobileStringObjectMapCallback callback) {
        int i = f1660476047604760476;
        if (((f16504760476047604760476 + i) * i) % f164041A != f163041A041A) {
            f1660476047604760476 = m551041A();
            f163041A041A = 94;
        }
        if (((f1660476047604760476 + m552041A()) * f1660476047604760476) % f164041A != f163041A041A) {
            f1660476047604760476 = m551041A();
            f163041A041A = 91;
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
        int i = f1660476047604760476;
        if (((f16504760476047604760476 + i) * i) % f164041A != f163041A041A) {
            f1660476047604760476 = 11;
            f163041A041A = 40;
        }
        doSendCustomLog$default(this, customLogMap, transactionId, serverURL, disclosureMap, null, callback, 16, null);
    }

    public final void sendCustomerResponse(@NotNull String response, @NotNull InAuthenticateMessage inAuthenticateMessage, @NotNull String serverURL, @Nullable Map<String, String> customMap, @Nullable String eventId, @Nullable String priority, @NotNull InMobileCallback<Map<String, Object>> callback) {
        int i = f1660476047604760476;
        if (((f16504760476047604760476 + i) * i) % f164041A != f163041A041A) {
            f1660476047604760476 = m551041A();
            f163041A041A = m551041A();
        }
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(inAuthenticateMessage, "inAuthenticateMessage");
        Intrinsics.checkNotNullParameter(serverURL, "serverURL");
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i2 = f1660476047604760476;
        if (((f16504760476047604760476 + i2) * i2) % f164041A != f163041A041A) {
            f1660476047604760476 = m551041A();
            f163041A041A = 27;
        }
        sendCustomerResponse(response, inAuthenticateMessage, serverURL, eventId, priority, callback);
    }

    public final void sendLogs(@Nullable List<String> logSelectionList, @Nullable String serverURL, @NotNull InMobileStringObjectMapCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i = f1660476047604760476;
        if (((f16504760476047604760476 + i) * i) % m550041A041A() != f163041A041A) {
            f1660476047604760476 = m551041A();
            f163041A041A = 82;
        }
        int i2 = f1660476047604760476;
        if (((f16504760476047604760476 + i2) * i2) % f164041A != f163041A041A) {
            f1660476047604760476 = m551041A();
            f163041A041A = 92;
        }
        doSendLogs$default(this, logSelectionList, null, null, serverURL, null, null, callback, 54, null);
    }

    public final void initiate(@NotNull Application application, @NotNull String accountGUID, @NotNull byte[] serverKeysMessage, @Nullable String applicationID, @Nullable String advertisingID, @Nullable Map<String, String> customMap, @NotNull String serverURL, @Nullable String deviceToken, @NotNull InMobileCallback<Map<String, Object>> callback) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(accountGUID, "accountGUID");
        Intrinsics.checkNotNullParameter(serverKeysMessage, "serverKeysMessage");
        Intrinsics.checkNotNullParameter(serverURL, "serverURL");
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i = f1660476047604760476;
        if ((i * (f16504760476047604760476 + i)) % f164041A != 0) {
            f1660476047604760476 = 96;
            f163041A041A = m551041A();
        }
        doInitiate(application, accountGUID, advertisingID, applicationID, customMap, deviceToken, serverKeysMessage, serverURL, callback);
    }

    public final void sendCustomLog(@Nullable Map<String, String> customLogMap, @Nullable String transactionId, @Nullable String serverURL, @Nullable Map<MMEConstants.DISCLOSURES, Boolean> disclosureMap, @Nullable MMEConstants.MLEventType eventType, @NotNull InMobileStringObjectMapCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i = f1660476047604760476;
        if (((f16504760476047604760476 + i) * i) % f164041A != f163041A041A) {
            f1660476047604760476 = m551041A();
            f163041A041A = 68;
        }
        if (((f1660476047604760476 + m552041A()) * f1660476047604760476) % f164041A != f163041A041A) {
            f1660476047604760476 = 22;
            f163041A041A = m551041A();
        }
        doSendCustomLog(customLogMap, transactionId, serverURL, disclosureMap, eventType, callback);
    }

    public final void sendLogs(@Nullable List<String> logSelectionList, @Nullable String transactionId, @Nullable String serverURL, @NotNull InMobileStringObjectMapCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i = f1660476047604760476;
        if (((f16504760476047604760476 + i) * i) % f164041A != f163041A041A) {
            f1660476047604760476 = 62;
            f163041A041A = 92;
            if (((m551041A() + f16504760476047604760476) * m551041A()) % f164041A != f163041A041A) {
                f1660476047604760476 = m551041A();
                f163041A041A = m551041A();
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
        int i = f1660476047604760476;
        int i2 = f16504760476047604760476;
        int i3 = ((i + i2) * i) % f164041A;
        if (((i2 + i) * i) % m550041A041A() != m55304760476047604760476()) {
            f1660476047604760476 = m551041A();
            f163041A041A = m551041A();
        }
        if (i3 != f163041A041A) {
            f1660476047604760476 = 6;
            f163041A041A = m551041A();
        }
        doInitiate(application, accountGUID, null, applicationID, customMap, null, serverKeysMessage, serverURL, callback);
    }

    public final void sendLogs(@Nullable List<String> logSelectionList, @Nullable Map<String, String> customMap, @Nullable String transactionId, @Nullable String serverURL, @NotNull InMobileStringObjectMapCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        int iM551041A = m551041A();
        if ((iM551041A * (f16504760476047604760476 + iM551041A)) % f164041A != 0) {
            f1660476047604760476 = 31;
            f163041A041A = m551041A();
        }
        doSendLogs$default(this, logSelectionList, customMap, transactionId, serverURL, null, null, callback, 48, null);
    }

    public final void sendLogs(@Nullable List<String> logSelectionList, @Nullable Map<String, String> customMap, @Nullable String transactionId, @Nullable String serverURL, @Nullable Map<MMEConstants.DISCLOSURES, Boolean> disclosureMap, @NotNull InMobileStringObjectMapCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i = f1660476047604760476;
        if (((f16504760476047604760476 + i) * i) % f164041A != f163041A041A) {
            f1660476047604760476 = 99;
            f163041A041A = m551041A();
        }
        doSendLogs$default(this, logSelectionList, customMap, transactionId, serverURL, disclosureMap, null, callback, 32, null);
    }

    public final void sendLogs(@Nullable List<String> logSelectionList, @Nullable Map<String, String> customMap, @Nullable String transactionId, @Nullable String serverURL, @Nullable Map<MMEConstants.DISCLOSURES, Boolean> disclosureMap, @Nullable MMEConstants.MLEventType eventType, @NotNull InMobileStringObjectMapCallback callback) {
        int i = f1660476047604760476;
        if ((i * (f16504760476047604760476 + i)) % f164041A != 0) {
            f1660476047604760476 = m551041A();
            f163041A041A = m551041A();
        }
        Intrinsics.checkNotNullParameter(callback, "callback");
        doSendLogs(logSelectionList, customMap, transactionId, serverURL, disclosureMap, eventType, callback);
    }
}
