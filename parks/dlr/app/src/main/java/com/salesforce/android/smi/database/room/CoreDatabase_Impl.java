package com.salesforce.android.smi.database.room;

import androidx.room.m0;
import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import com.disney.wdpro.my_plans_ui.ui.activity.ItineraryHybridActivity;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.salesforce.android.smi.database.room.CoreDatabase_Impl;
import com.salesforce.android.smi.network.data.domain.auth.Auth;
import hh0.d;
import hh0.g;
import hh0.h;
import hh0.i;
import hh0.m;
import hh0.n;
import hh0.r;
import hh0.s;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import jh0.a5;
import jh0.b5;
import jh0.d7;
import jh0.e6;
import jh0.f5;
import jh0.f6;
import jh0.g5;
import jh0.j2;
import jh0.j4;
import jh0.j6;
import jh0.k2;
import jh0.k5;
import jh0.k6;
import jh0.l;
import jh0.l4;
import jh0.l5;
import jh0.o6;
import jh0.p4;
import jh0.p6;
import jh0.q;
import jh0.q4;
import jh0.t5;
import jh0.t6;
import jh0.u4;
import jh0.u5;
import jh0.u6;
import jh0.v;
import jh0.v4;
import jh0.x;
import jh0.y;
import jh0.y5;
import jh0.y6;
import jh0.z5;
import jh0.z6;
import kh0.f;
import kh0.k;
import kh0.p;
import kh0.u;
import kh0.z;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import m9.c;
import m9.t;
import m9.w;
import nh0.e;
import nh0.j;
import nh0.o;
import oh0.e0;
import oh0.j0;
import oh0.o0;
import oh0.s0;
import org.jetbrains.annotations.NotNull;
import ph0.d0;
import ph0.i0;
import ph0.n0;
import q9.b;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000æ\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b.\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\u0003J)\u0010\u000f\u001a\u001c\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r0\u000e0\fH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0013\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00120\r0\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J1\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u000e2\u001a\u0010\u0015\u001a\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00120\r\u0012\u0004\u0012\u00020\u00120\fH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b,\u0010-J\u000f\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b/\u00100J\u000f\u00102\u001a\u000201H\u0016¢\u0006\u0004\b2\u00103J\u000f\u00105\u001a\u000204H\u0016¢\u0006\u0004\b5\u00106J\u000f\u00108\u001a\u000207H\u0016¢\u0006\u0004\b8\u00109J\u000f\u0010;\u001a\u00020:H\u0016¢\u0006\u0004\b;\u0010<J\u000f\u0010>\u001a\u00020=H\u0016¢\u0006\u0004\b>\u0010?J\u000f\u0010A\u001a\u00020@H\u0016¢\u0006\u0004\bA\u0010BJ\u000f\u0010D\u001a\u00020CH\u0016¢\u0006\u0004\bD\u0010EJ\u000f\u0010G\u001a\u00020FH\u0016¢\u0006\u0004\bG\u0010HJ\u000f\u0010J\u001a\u00020IH\u0016¢\u0006\u0004\bJ\u0010KJ\u000f\u0010M\u001a\u00020LH\u0016¢\u0006\u0004\bM\u0010NJ\u000f\u0010P\u001a\u00020OH\u0016¢\u0006\u0004\bP\u0010QJ\u000f\u0010S\u001a\u00020RH\u0016¢\u0006\u0004\bS\u0010TJ\u000f\u0010V\u001a\u00020UH\u0016¢\u0006\u0004\bV\u0010WJ\u000f\u0010Y\u001a\u00020XH\u0016¢\u0006\u0004\bY\u0010ZJ\u000f\u0010\\\u001a\u00020[H\u0016¢\u0006\u0004\b\\\u0010]J\u000f\u0010_\u001a\u00020^H\u0016¢\u0006\u0004\b_\u0010`J\u000f\u0010b\u001a\u00020aH\u0016¢\u0006\u0004\bb\u0010cJ\u000f\u0010e\u001a\u00020dH\u0016¢\u0006\u0004\be\u0010fJ\u000f\u0010h\u001a\u00020gH\u0016¢\u0006\u0004\bh\u0010iJ\u000f\u0010k\u001a\u00020jH\u0016¢\u0006\u0004\bk\u0010lJ\u000f\u0010n\u001a\u00020mH\u0016¢\u0006\u0004\bn\u0010oJ\u000f\u0010q\u001a\u00020pH\u0016¢\u0006\u0004\bq\u0010rJ\u000f\u0010t\u001a\u00020sH\u0016¢\u0006\u0004\bt\u0010uJ\u000f\u0010w\u001a\u00020vH\u0016¢\u0006\u0004\bw\u0010xJ\u000f\u0010z\u001a\u00020yH\u0016¢\u0006\u0004\bz\u0010{J\u000f\u0010}\u001a\u00020|H\u0016¢\u0006\u0004\b}\u0010~J\u0012\u0010\u0080\u0001\u001a\u00020\u007fH\u0016¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J\u0013\u0010\u0083\u0001\u001a\u00030\u0082\u0001H\u0016¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J\u0013\u0010\u0086\u0001\u001a\u00030\u0085\u0001H\u0016¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J\u0013\u0010\u0089\u0001\u001a\u00030\u0088\u0001H\u0016¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J\u0013\u0010\u008c\u0001\u001a\u00030\u008b\u0001H\u0016¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001J\u0013\u0010\u008f\u0001\u001a\u00030\u008e\u0001H\u0016¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J\u0013\u0010\u0092\u0001\u001a\u00030\u0091\u0001H\u0016¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001J\u0013\u0010\u0095\u0001\u001a\u00030\u0094\u0001H\u0016¢\u0006\u0006\b\u0095\u0001\u0010\u0096\u0001J\u0013\u0010\u0098\u0001\u001a\u00030\u0097\u0001H\u0016¢\u0006\u0006\b\u0098\u0001\u0010\u0099\u0001J\u0013\u0010\u009b\u0001\u001a\u00030\u009a\u0001H\u0016¢\u0006\u0006\b\u009b\u0001\u0010\u009c\u0001J\u0013\u0010\u009e\u0001\u001a\u00030\u009d\u0001H\u0016¢\u0006\u0006\b\u009e\u0001\u0010\u009f\u0001J\u0013\u0010¡\u0001\u001a\u00030 \u0001H\u0016¢\u0006\u0006\b¡\u0001\u0010¢\u0001J\u0013\u0010¤\u0001\u001a\u00030£\u0001H\u0016¢\u0006\u0006\b¤\u0001\u0010¥\u0001J\u0013\u0010§\u0001\u001a\u00030¦\u0001H\u0016¢\u0006\u0006\b§\u0001\u0010¨\u0001J\u0013\u0010ª\u0001\u001a\u00030©\u0001H\u0016¢\u0006\u0006\bª\u0001\u0010«\u0001J\u0013\u0010\u00ad\u0001\u001a\u00030¬\u0001H\u0016¢\u0006\u0006\b\u00ad\u0001\u0010®\u0001R\u001e\u0010²\u0001\u001a\t\u0012\u0004\u0012\u00020\u00190¯\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b°\u0001\u0010±\u0001R\u001e\u0010´\u0001\u001a\t\u0012\u0004\u0012\u00020\u001c0¯\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b³\u0001\u0010±\u0001R\u001e\u0010¶\u0001\u001a\t\u0012\u0004\u0012\u00020\u001f0¯\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bµ\u0001\u0010±\u0001R\u001d\u0010·\u0001\u001a\t\u0012\u0004\u0012\u00020\"0¯\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bD\u0010±\u0001R\u001e\u0010¸\u0001\u001a\t\u0012\u0004\u0012\u00020%0¯\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0095\u0001\u0010±\u0001R\u001d\u0010¹\u0001\u001a\t\u0012\u0004\u0012\u00020(0¯\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bM\u0010±\u0001R\u001e\u0010º\u0001\u001a\t\u0012\u0004\u0012\u00020+0¯\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bª\u0001\u0010±\u0001R\u001e\u0010¼\u0001\u001a\n\u0012\u0005\u0012\u00030»\u00010¯\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b)\u0010±\u0001R\u001d\u0010½\u0001\u001a\t\u0012\u0004\u0012\u00020.0¯\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bz\u0010±\u0001R\u001e\u0010¾\u0001\u001a\t\u0012\u0004\u0012\u0002010¯\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0080\u0001\u0010±\u0001R\u001e\u0010¿\u0001\u001a\t\u0012\u0004\u0012\u0002040¯\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0083\u0001\u0010±\u0001R\u001d\u0010À\u0001\u001a\t\u0012\u0004\u0012\u0002070¯\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b}\u0010±\u0001R\u001e\u0010Â\u0001\u001a\t\u0012\u0004\u0012\u00020:0¯\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÁ\u0001\u0010±\u0001R\u001d\u0010Ã\u0001\u001a\t\u0012\u0004\u0012\u00020=0¯\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b#\u0010±\u0001R\u001d\u0010Ä\u0001\u001a\t\u0012\u0004\u0012\u00020@0¯\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b,\u0010±\u0001R\u001d\u0010Å\u0001\u001a\t\u0012\u0004\u0012\u00020C0¯\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b/\u0010±\u0001R\u001e\u0010Æ\u0001\u001a\t\u0012\u0004\u0012\u00020F0¯\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009b\u0001\u0010±\u0001R\u001e\u0010Ç\u0001\u001a\t\u0012\u0004\u0012\u00020I0¯\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0098\u0001\u0010±\u0001R\u001d\u0010È\u0001\u001a\t\u0012\u0004\u0012\u00020L0¯\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bV\u0010±\u0001R\u001d\u0010É\u0001\u001a\t\u0012\u0004\u0012\u00020O0¯\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bY\u0010±\u0001R\u001d\u0010Ê\u0001\u001a\t\u0012\u0004\u0012\u00020R0¯\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bh\u0010±\u0001R\u001d\u0010Ë\u0001\u001a\t\u0012\u0004\u0012\u00020U0¯\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001a\u0010±\u0001R\u001e\u0010Ì\u0001\u001a\t\u0012\u0004\u0012\u00020X0¯\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009e\u0001\u0010±\u0001R\u001d\u0010Í\u0001\u001a\t\u0012\u0004\u0012\u00020[0¯\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b5\u0010±\u0001R\u001e\u0010Î\u0001\u001a\t\u0012\u0004\u0012\u00020^0¯\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0092\u0001\u0010±\u0001R\u001e\u0010Ï\u0001\u001a\t\u0012\u0004\u0012\u00020a0¯\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008f\u0001\u0010±\u0001R\u001e\u0010Ð\u0001\u001a\t\u0012\u0004\u0012\u00020d0¯\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0089\u0001\u0010±\u0001R\u001e\u0010Ñ\u0001\u001a\t\u0012\u0004\u0012\u00020g0¯\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0086\u0001\u0010±\u0001R\u001e\u0010Ò\u0001\u001a\t\u0012\u0004\u0012\u00020j0¯\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008c\u0001\u0010±\u0001R\u001d\u0010Ó\u0001\u001a\t\u0012\u0004\u0012\u00020m0¯\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bq\u0010±\u0001R\u001d\u0010Ô\u0001\u001a\t\u0012\u0004\u0012\u00020p0¯\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bw\u0010±\u0001R\u001d\u0010Õ\u0001\u001a\t\u0012\u0004\u0012\u00020s0¯\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b_\u0010±\u0001R\u001e\u0010Ö\u0001\u001a\t\u0012\u0004\u0012\u00020v0¯\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¤\u0001\u0010±\u0001R\u001e\u0010×\u0001\u001a\t\u0012\u0004\u0012\u00020y0¯\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b§\u0001\u0010±\u0001R\u001d\u0010Ø\u0001\u001a\t\u0012\u0004\u0012\u00020|0¯\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bt\u0010±\u0001R\u001d\u0010Ù\u0001\u001a\t\u0012\u0004\u0012\u00020\u007f0¯\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bn\u0010±\u0001R\u001f\u0010Ú\u0001\u001a\n\u0012\u0005\u0012\u00030\u0082\u00010¯\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u00ad\u0001\u0010±\u0001R\u001e\u0010Û\u0001\u001a\n\u0012\u0005\u0012\u00030\u0085\u00010¯\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bP\u0010±\u0001R\u001e\u0010Ü\u0001\u001a\n\u0012\u0005\u0012\u00030\u0088\u00010¯\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b2\u0010±\u0001R\u001e\u0010Ý\u0001\u001a\n\u0012\u0005\u0012\u00030\u008b\u00010¯\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001d\u0010±\u0001R\u001f\u0010Þ\u0001\u001a\n\u0012\u0005\u0012\u00030\u008e\u00010¯\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¡\u0001\u0010±\u0001R\u001e\u0010ß\u0001\u001a\n\u0012\u0005\u0012\u00030\u0091\u00010¯\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bJ\u0010±\u0001R\u001e\u0010à\u0001\u001a\n\u0012\u0005\u0012\u00030\u0094\u00010¯\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b \u0010±\u0001R\u001e\u0010á\u0001\u001a\n\u0012\u0005\u0012\u00030\u0097\u00010¯\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b&\u0010±\u0001R\u001e\u0010â\u0001\u001a\n\u0012\u0005\u0012\u00030\u009a\u00010¯\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bG\u0010±\u0001R\u001e\u0010ã\u0001\u001a\n\u0012\u0005\u0012\u00030\u009d\u00010¯\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b8\u0010±\u0001R\u001e\u0010ä\u0001\u001a\n\u0012\u0005\u0012\u00030 \u00010¯\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b;\u0010±\u0001R\u001e\u0010å\u0001\u001a\n\u0012\u0005\u0012\u00030£\u00010¯\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\be\u0010±\u0001R\u001e\u0010æ\u0001\u001a\n\u0012\u0005\u0012\u00030¦\u00010¯\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b>\u0010±\u0001R\u001e\u0010ç\u0001\u001a\n\u0012\u0005\u0012\u00030©\u00010¯\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bb\u0010±\u0001R\u001e\u0010è\u0001\u001a\n\u0012\u0005\u0012\u00030¬\u00010¯\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bA\u0010±\u0001¨\u0006é\u0001"}, d2 = {"Lcom/salesforce/android/smi/database/room/CoreDatabase_Impl;", "Lcom/salesforce/android/smi/database/room/CoreDatabase;", "<init>", "()V", "Landroidx/room/m0;", "createOpenDelegate", "()Landroidx/room/m0;", "Landroidx/room/r;", "createInvalidationTracker", "()Landroidx/room/r;", "", "clearAllTables", "", "Lkotlin/reflect/KClass;", "", "getRequiredTypeConverterClasses", "()Ljava/util/Map;", "", "Li9/a;", "getRequiredAutoMigrationSpecClasses", "()Ljava/util/Set;", "autoMigrationSpecs", "Li9/b;", "createAutoMigrations", "(Ljava/util/Map;)Ljava/util/List;", "Ljh0/v4;", "w", "()Ljh0/v4;", "Ljh0/l5;", "O", "()Ljh0/l5;", "Ljh0/u5;", "R", "()Ljh0/u5;", "Ljh0/v;", "o", "()Ljh0/v;", "Ljh0/z5;", "S", "()Ljh0/z5;", "Ljh0/q;", "i", "()Ljh0/q;", "Ljh0/y;", "p", "()Ljh0/y;", "Ljh0/k2;", "q", "()Ljh0/k2;", "Ljh0/g5;", "N", "()Ljh0/g5;", "Ljh0/b5;", "y", "()Ljh0/b5;", "Ljh0/f6;", "U", "()Ljh0/f6;", "Ljh0/k6;", "V", "()Ljh0/k6;", "Ljh0/p6;", "X", "()Ljh0/p6;", "Ljh0/u6;", "Z", "()Ljh0/u6;", "Lkh0/a;", "e", "()Lkh0/a;", "Lkh0/u;", "T", "()Lkh0/u;", "Lkh0/p;", "Q", "()Lkh0/p;", "Lkh0/f;", "g", "()Lkh0/f;", "Lkh0/k;", "M", "()Lkh0/k;", "Lkh0/z;", "c0", "()Lkh0/z;", "Ljh0/l4;", "t", "()Ljh0/l4;", "Ljh0/q4;", "u", "()Ljh0/q4;", "Ljh0/z6;", "b0", "()Ljh0/z6;", "Loh0/p;", "G", "()Loh0/p;", "Loh0/j0;", "Y", "()Loh0/j0;", "Loh0/e0;", "W", "()Loh0/e0;", "Loh0/a;", "v", "()Loh0/a;", "Loh0/o0;", "a0", "()Loh0/o0;", "Loh0/z;", "K", "()Loh0/z;", "Loh0/f;", "E", "()Loh0/f;", "Loh0/u;", "J", "()Loh0/u;", "Loh0/k;", "F", "()Loh0/k;", "Llh0/a;", "j", "()Llh0/a;", "Llh0/p;", "m", "()Llh0/p;", "Llh0/f;", "k", "()Llh0/f;", "Llh0/k;", "l", "()Llh0/k;", "Lnh0/f;", "C", "()Lnh0/f;", "Lnh0/a;", "B", "()Lnh0/a;", "Lnh0/k;", "D", "()Lnh0/k;", "Lmh0/f;", "A", "()Lmh0/f;", "Lmh0/a;", "z", "()Lmh0/a;", "Ljh0/l;", "f", "()Ljh0/l;", "Lph0/k;", "s", "()Lph0/k;", "Lph0/f;", "r", "()Lph0/f;", "Lph0/p;", "x", "()Lph0/p;", "Lph0/j0;", "P", "()Lph0/j0;", "Lph0/u;", "H", "()Lph0/u;", "Lph0/z;", "I", "()Lph0/z;", "Lph0/a;", "h", "()Lph0/a;", "Lph0/e0;", "L", "()Lph0/e0;", "Lkotlin/Lazy;", "b", "Lkotlin/Lazy;", "_deploymentDao", "c", "_notificationTokenDao", "d", "_participantDao", "_clientMenuDao", "_preChatFieldDao", "_choiceListValueDao", "_conversationDao", "Ljh0/a;", "_activeParticipantDao", "_conversationEntryDao", "_messageDao", "_entriesDao", "_routingResultDao", "n", "_routingWorkResultDao", "_sessionStatusChangedDao", "_streamingTokenDao", "_attachmentDao", "_richLinkDao", "_optionItemDao", "_carouselDao", "_databaseItemWithInteractionsDao", "_webViewDao", "_conversationUpdatedDao", "_conversationUpdatedOperationDao", "_unknownEntryDao", "_formInputsDao", "_singleInputSectionDao", "_selectInputDao", "_datePickerInputDao", "_textInputDao", "_formResponseDao", "_formErrorDao", "_formRecordResultDao", "_formInputValueDao", "_citationDao", "_citedReferenceDao", "_citedDetailsDao", "_citedInlineMetadataDao", "_experienceTypeDao", "_experienceTypeChoicesDao", "_experienceTypeResponseDao", "_errorMessageDao", "_errorDetailDao", "_cancelActionDao", "_conversationParticipantCrossRefDao", "_conversationEntryParticipantCrossRefDao", "_entriesCrossRefDao", "_optionItemCrossRefDao", "_formOptionItemCrossRefDao", "_formOptionItemSelectionCrossRefDao", "_choiceListCrossRefDao", "_interactionOptionItemCrossRefDao", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CoreDatabase_Impl extends CoreDatabase {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final Lazy<v4> _deploymentDao = LazyKt.lazy(new Function0() { // from class: hh0.u
        public final Object invoke() {
            return CoreDatabase_Impl.v1(this.a);
        }
    });

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final Lazy<l5> _notificationTokenDao = LazyKt.lazy(new Function0() { // from class: hh0.w
        public final Object invoke() {
            return CoreDatabase_Impl.M1(this.a);
        }
    });

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final Lazy<u5> _participantDao = LazyKt.lazy(new Function0() { // from class: hh0.i0
        public final Object invoke() {
            return CoreDatabase_Impl.P1(this.a);
        }
    });

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final Lazy<v> _clientMenuDao = LazyKt.lazy(new Function0() { // from class: hh0.u0
        public final Object invoke() {
            return CoreDatabase_Impl.m1(this.a);
        }
    });

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private final Lazy<z5> _preChatFieldDao = LazyKt.lazy(new Function0() { // from class: hh0.g1
        public final Object invoke() {
            return CoreDatabase_Impl.Q1(this.a);
        }
    });

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    private final Lazy<q> _choiceListValueDao = LazyKt.lazy(new Function0() { // from class: hh0.i1
        public final Object invoke() {
            return CoreDatabase_Impl.h1(this.a);
        }
    });

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    private final Lazy<y> _conversationDao = LazyKt.lazy(new Function0() { // from class: hh0.j1
        public final Object invoke() {
            return CoreDatabase_Impl.n1(this.a);
        }
    });

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    private final Lazy<jh0.a> _activeParticipantDao = LazyKt.lazy(new Function0() { // from class: hh0.k1
        public final Object invoke() {
            return CoreDatabase_Impl.c1(this.a);
        }
    });

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    private final Lazy<k2> _conversationEntryDao = LazyKt.lazy(new Function0() { // from class: hh0.l1
        public final Object invoke() {
            return CoreDatabase_Impl.o1(this.a);
        }
    });

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    private final Lazy<g5> _messageDao = LazyKt.lazy(new Function0() { // from class: hh0.n1
        public final Object invoke() {
            return CoreDatabase_Impl.L1(this.a);
        }
    });

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @NotNull
    private final Lazy<b5> _entriesDao = LazyKt.lazy(new Function0() { // from class: hh0.f0
        public final Object invoke() {
            return CoreDatabase_Impl.x1(this.a);
        }
    });

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @NotNull
    private final Lazy<f6> _routingResultDao = LazyKt.lazy(new Function0() { // from class: hh0.q0
        public final Object invoke() {
            return CoreDatabase_Impl.S1(this.a);
        }
    });

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @NotNull
    private final Lazy<k6> _routingWorkResultDao = LazyKt.lazy(new Function0() { // from class: hh0.b1
        public final Object invoke() {
            return CoreDatabase_Impl.T1(this.a);
        }
    });

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @NotNull
    private final Lazy<p6> _sessionStatusChangedDao = LazyKt.lazy(new Function0() { // from class: hh0.m1
        public final Object invoke() {
            return CoreDatabase_Impl.V1(this.a);
        }
    });

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    @NotNull
    private final Lazy<u6> _streamingTokenDao = LazyKt.lazy(new Function0() { // from class: hh0.o1
        public final Object invoke() {
            return CoreDatabase_Impl.X1(this.a);
        }
    });

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    @NotNull
    private final Lazy<kh0.a> _attachmentDao = LazyKt.lazy(new Function0() { // from class: hh0.p1
        public final Object invoke() {
            return CoreDatabase_Impl.d1(this.a);
        }
    });

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    @NotNull
    private final Lazy<u> _richLinkDao = LazyKt.lazy(new Function0() { // from class: hh0.q1
        public final Object invoke() {
            return CoreDatabase_Impl.R1(this.a);
        }
    });

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    @NotNull
    private final Lazy<p> _optionItemDao = LazyKt.lazy(new Function0() { // from class: hh0.r1
        public final Object invoke() {
            return CoreDatabase_Impl.O1(this.a);
        }
    });

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    @NotNull
    private final Lazy<f> _carouselDao = LazyKt.lazy(new Function0() { // from class: hh0.s1
        public final Object invoke() {
            return CoreDatabase_Impl.f1(this.a);
        }
    });

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    @NotNull
    private final Lazy<k> _databaseItemWithInteractionsDao = LazyKt.lazy(new Function0() { // from class: hh0.v
        public final Object invoke() {
            return CoreDatabase_Impl.t1(this.a);
        }
    });

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    @NotNull
    private final Lazy<z> _webViewDao = LazyKt.lazy(new Function0() { // from class: hh0.x
        public final Object invoke() {
            return CoreDatabase_Impl.a2(this.a);
        }
    });

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    @NotNull
    private final Lazy<l4> _conversationUpdatedDao = LazyKt.lazy(new Function0() { // from class: hh0.y
        public final Object invoke() {
            return CoreDatabase_Impl.r1(this.a);
        }
    });

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    @NotNull
    private final Lazy<q4> _conversationUpdatedOperationDao = LazyKt.lazy(new Function0() { // from class: hh0.z
        public final Object invoke() {
            return CoreDatabase_Impl.s1(this.a);
        }
    });

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    @NotNull
    private final Lazy<z6> _unknownEntryDao = LazyKt.lazy(new Function0() { // from class: hh0.a0
        public final Object invoke() {
            return CoreDatabase_Impl.Z1(this.a);
        }
    });

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    @NotNull
    private final Lazy<oh0.p> _formInputsDao = LazyKt.lazy(new Function0() { // from class: hh0.b0
        public final Object invoke() {
            return CoreDatabase_Impl.F1(this.a);
        }
    });

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    @NotNull
    private final Lazy<j0> _singleInputSectionDao = LazyKt.lazy(new Function0() { // from class: hh0.c0
        public final Object invoke() {
            return CoreDatabase_Impl.W1(this.a);
        }
    });

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    @NotNull
    private final Lazy<e0> _selectInputDao = LazyKt.lazy(new Function0() { // from class: hh0.d0
        public final Object invoke() {
            return CoreDatabase_Impl.U1(this.a);
        }
    });

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    @NotNull
    private final Lazy<oh0.a> _datePickerInputDao = LazyKt.lazy(new Function0() { // from class: hh0.e0
        public final Object invoke() {
            return CoreDatabase_Impl.u1(this.a);
        }
    });

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    @NotNull
    private final Lazy<o0> _textInputDao = LazyKt.lazy(new Function0() { // from class: hh0.g0
        public final Object invoke() {
            return CoreDatabase_Impl.Y1(this.a);
        }
    });

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    @NotNull
    private final Lazy<oh0.z> _formResponseDao = LazyKt.lazy(new Function0() { // from class: hh0.h0
        public final Object invoke() {
            return CoreDatabase_Impl.J1(this.a);
        }
    });

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    @NotNull
    private final Lazy<oh0.f> _formErrorDao = LazyKt.lazy(new Function0() { // from class: hh0.j0
        public final Object invoke() {
            return CoreDatabase_Impl.D1(this.a);
        }
    });

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    @NotNull
    private final Lazy<oh0.u> _formRecordResultDao = LazyKt.lazy(new Function0() { // from class: hh0.k0
        public final Object invoke() {
            return CoreDatabase_Impl.I1(this.a);
        }
    });

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    @NotNull
    private final Lazy<oh0.k> _formInputValueDao = LazyKt.lazy(new Function0() { // from class: hh0.l0
        public final Object invoke() {
            return CoreDatabase_Impl.E1(this.a);
        }
    });

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    @NotNull
    private final Lazy<lh0.a> _citationDao = LazyKt.lazy(new Function0() { // from class: hh0.m0
        public final Object invoke() {
            return CoreDatabase_Impl.i1(this.a);
        }
    });

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    @NotNull
    private final Lazy<lh0.p> _citedReferenceDao = LazyKt.lazy(new Function0() { // from class: hh0.n0
        public final Object invoke() {
            return CoreDatabase_Impl.l1(this.a);
        }
    });

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    @NotNull
    private final Lazy<lh0.f> _citedDetailsDao = LazyKt.lazy(new Function0() { // from class: hh0.o0
        public final Object invoke() {
            return CoreDatabase_Impl.j1(this.a);
        }
    });

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    @NotNull
    private final Lazy<lh0.k> _citedInlineMetadataDao = LazyKt.lazy(new Function0() { // from class: hh0.p0
        public final Object invoke() {
            return CoreDatabase_Impl.k1(this.a);
        }
    });

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    @NotNull
    private final Lazy<nh0.f> _experienceTypeDao = LazyKt.lazy(new Function0() { // from class: hh0.r0
        public final Object invoke() {
            return CoreDatabase_Impl.B1(this.a);
        }
    });

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    @NotNull
    private final Lazy<nh0.a> _experienceTypeChoicesDao = LazyKt.lazy(new Function0() { // from class: hh0.s0
        public final Object invoke() {
            return CoreDatabase_Impl.A1(this.a);
        }
    });

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    @NotNull
    private final Lazy<nh0.k> _experienceTypeResponseDao = LazyKt.lazy(new Function0() { // from class: hh0.t0
        public final Object invoke() {
            return CoreDatabase_Impl.C1(this.a);
        }
    });

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    @NotNull
    private final Lazy<mh0.f> _errorMessageDao = LazyKt.lazy(new Function0() { // from class: hh0.v0
        public final Object invoke() {
            return CoreDatabase_Impl.z1(this.a);
        }
    });

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    @NotNull
    private final Lazy<mh0.a> _errorDetailDao = LazyKt.lazy(new Function0() { // from class: hh0.w0
        public final Object invoke() {
            return CoreDatabase_Impl.y1(this.a);
        }
    });

    /* JADX INFO: renamed from: R, reason: from kotlin metadata */
    @NotNull
    private final Lazy<l> _cancelActionDao = LazyKt.lazy(new Function0() { // from class: hh0.x0
        public final Object invoke() {
            return CoreDatabase_Impl.e1(this.a);
        }
    });

    /* JADX INFO: renamed from: S, reason: from kotlin metadata */
    @NotNull
    private final Lazy<ph0.k> _conversationParticipantCrossRefDao = LazyKt.lazy(new Function0() { // from class: hh0.y0
        public final Object invoke() {
            return CoreDatabase_Impl.q1(this.a);
        }
    });

    /* JADX INFO: renamed from: T, reason: from kotlin metadata */
    @NotNull
    private final Lazy<ph0.f> _conversationEntryParticipantCrossRefDao = LazyKt.lazy(new Function0() { // from class: hh0.z0
        public final Object invoke() {
            return CoreDatabase_Impl.p1(this.a);
        }
    });

    /* JADX INFO: renamed from: U, reason: from kotlin metadata */
    @NotNull
    private final Lazy<ph0.p> _entriesCrossRefDao = LazyKt.lazy(new Function0() { // from class: hh0.a1
        public final Object invoke() {
            return CoreDatabase_Impl.w1(this.a);
        }
    });

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    @NotNull
    private final Lazy<ph0.j0> _optionItemCrossRefDao = LazyKt.lazy(new Function0() { // from class: hh0.c1
        public final Object invoke() {
            return CoreDatabase_Impl.N1(this.a);
        }
    });

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    @NotNull
    private final Lazy<ph0.u> _formOptionItemCrossRefDao = LazyKt.lazy(new Function0() { // from class: hh0.d1
        public final Object invoke() {
            return CoreDatabase_Impl.G1(this.a);
        }
    });

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    @NotNull
    private final Lazy<ph0.z> _formOptionItemSelectionCrossRefDao = LazyKt.lazy(new Function0() { // from class: hh0.e1
        public final Object invoke() {
            return CoreDatabase_Impl.H1(this.a);
        }
    });

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    @NotNull
    private final Lazy<ph0.a> _choiceListCrossRefDao = LazyKt.lazy(new Function0() { // from class: hh0.f1
        public final Object invoke() {
            return CoreDatabase_Impl.g1(this.a);
        }
    });

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    @NotNull
    private final Lazy<ph0.e0> _interactionOptionItemCrossRefDao = LazyKt.lazy(new Function0() { // from class: hh0.h1
        public final Object invoke() {
            return CoreDatabase_Impl.K1(this.a);
        }
    });

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006J\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u0006J\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\u0006J\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"com/salesforce/android/smi/database/room/CoreDatabase_Impl$a", "Landroidx/room/m0;", "Lq9/b;", "connection", "", "createAllTables", "(Lq9/b;)V", "dropAllTables", "onCreate", "onOpen", "onPreMigrate", "onPostMigrate", "Landroidx/room/m0$a;", "onValidateSchema", "(Lq9/b;)Landroidx/room/m0$a;", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a extends m0 {
        a() {
            super(22, "09c8bd8dd592ac13834265912949a878", "2b943ed374e61a571244088f69d63e18");
        }

        public void createAllTables(b connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `DatabaseDeployment` (`developerName` TEXT NOT NULL, `organizationId` TEXT NOT NULL, PRIMARY KEY(`developerName`))");
            q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `DatabaseParticipant` (`subject` TEXT NOT NULL, `isLocal` INTEGER NOT NULL, `app` TEXT, `role` TEXT, `context` TEXT, `displayName` TEXT NOT NULL DEFAULT 'User', PRIMARY KEY(`subject`))");
            q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `DatabaseParticipantMenu` (`entryId` TEXT NOT NULL, PRIMARY KEY(`entryId`), FOREIGN KEY(`entryId`) REFERENCES `DatabaseConversationEntry`(`entryId`) ON UPDATE CASCADE ON DELETE CASCADE )");
            q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `DatabaseConversation` (`identifier` BLOB NOT NULL, `developerName` TEXT NOT NULL, `createdAt` INTEGER, `endedAt` INTEGER DEFAULT NULL, `inboundHighWatermarkEntryId` TEXT, `outboundHighWatermarkEntryId` TEXT, `lastActivityTimestamp` INTEGER NOT NULL DEFAULT 0, `preChatSubmissionTimestamp` INTEGER, `activeModalities` TEXT DEFAULT NULL, `modalityTransitionType` TEXT DEFAULT NULL, `isTermsAndConditionsEnabled` INTEGER, `isTermsAndConditionsRequired` INTEGER, `label` TEXT, `isChecked` INTEGER, `errorType` TEXT, PRIMARY KEY(`identifier`), FOREIGN KEY(`developerName`) REFERENCES `DatabaseDeployment`(`developerName`) ON UPDATE CASCADE ON DELETE CASCADE )");
            q9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_DatabaseConversation_developerName` ON `DatabaseConversation` (`developerName`)");
            q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `DatabaseConversationParticipantCrossRef` (`identifier` BLOB NOT NULL, `subject` TEXT NOT NULL, PRIMARY KEY(`identifier`, `subject`))");
            q9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_DatabaseConversationParticipantCrossRef_subject` ON `DatabaseConversationParticipantCrossRef` (`subject`)");
            q9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_DatabaseConversationParticipantCrossRef_identifier` ON `DatabaseConversationParticipantCrossRef` (`identifier`)");
            q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `DatabaseConversationEntryParticipantCrossRef` (`entryId` TEXT NOT NULL, `subject` TEXT NOT NULL, PRIMARY KEY(`entryId`, `subject`))");
            q9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_DatabaseConversationEntryParticipantCrossRef_subject` ON `DatabaseConversationEntryParticipantCrossRef` (`subject`)");
            q9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_DatabaseConversationEntryParticipantCrossRef_entryId` ON `DatabaseConversationEntryParticipantCrossRef` (`entryId`)");
            q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `DatabaseEntriesParticipantCrossRef` (`unitId` INTEGER NOT NULL, `subject` TEXT NOT NULL, PRIMARY KEY(`unitId`, `subject`))");
            q9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_DatabaseEntriesParticipantCrossRef_subject` ON `DatabaseEntriesParticipantCrossRef` (`subject`)");
            q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `DatabaseNotificationToken` (`deviceId` TEXT NOT NULL, `deviceToken` TEXT NOT NULL, `appVersion` TEXT, `status` TEXT NOT NULL, `capabilitiesVersion` TEXT NOT NULL DEFAULT '', `id` INTEGER NOT NULL, PRIMARY KEY(`id`))");
            q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `DatabaseConversationEntry` (`senderDisplayName` TEXT NOT NULL, `conversationId` BLOB NOT NULL, `identifier` TEXT NOT NULL, `entryType` TEXT NOT NULL, `transcriptedTimestamp` INTEGER, `timestamp` INTEGER NOT NULL, `status` INTEGER NOT NULL, `modality` TEXT DEFAULT NULL, `entryId` TEXT NOT NULL, `isDirty` INTEGER NOT NULL DEFAULT true, `errorMessage` TEXT, `errorCode` INTEGER, PRIMARY KEY(`entryId`), FOREIGN KEY(`conversationId`) REFERENCES `DatabaseConversation`(`identifier`) ON UPDATE CASCADE ON DELETE CASCADE )");
            q9.a.a(connection, "CREATE UNIQUE INDEX IF NOT EXISTS `index_DatabaseConversationEntry_conversationId_transcriptedTimestamp` ON `DatabaseConversationEntry` (`conversationId`, `transcriptedTimestamp`)");
            q9.a.a(connection, "CREATE UNIQUE INDEX IF NOT EXISTS `index_DatabaseConversationEntry_conversationId_identifier` ON `DatabaseConversationEntry` (`conversationId`, `identifier`)");
            q9.a.a(connection, "CREATE UNIQUE INDEX IF NOT EXISTS `index_DatabaseConversationEntry_identifier` ON `DatabaseConversationEntry` (`identifier`)");
            q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `DatabaseMessage` (`entryId` TEXT NOT NULL, `messageType` TEXT NOT NULL, `formatType` TEXT NOT NULL, `text` TEXT, `inReplyToMessageId` TEXT, `messageReason` TEXT, `identifier` TEXT NOT NULL DEFAULT '-1', `wasRevised` INTEGER DEFAULT NULL, PRIMARY KEY(`entryId`), FOREIGN KEY(`entryId`) REFERENCES `DatabaseConversationEntry`(`entryId`) ON UPDATE CASCADE ON DELETE CASCADE )");
            q9.a.a(connection, "CREATE UNIQUE INDEX IF NOT EXISTS `index_DatabaseMessage_entryId_inReplyToMessageId` ON `DatabaseMessage` (`entryId`, `inReplyToMessageId`)");
            q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `DatabaseEntries` (`entryId` TEXT NOT NULL, `operation` TEXT NOT NULL, `displayName` TEXT NOT NULL, `supportedModalities` TEXT DEFAULT NULL, `unitId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, FOREIGN KEY(`entryId`) REFERENCES `DatabaseConversationEntry`(`entryId`) ON UPDATE CASCADE ON DELETE CASCADE )");
            q9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_DatabaseEntries_entryId` ON `DatabaseEntries` (`entryId`)");
            q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `DatabaseRoutingResult` (`id` TEXT NOT NULL, `recordId` TEXT NOT NULL, `failureType` TEXT NOT NULL, `routingType` TEXT NOT NULL, `failureReason` TEXT NOT NULL DEFAULT '', `parentEntryId` TEXT NOT NULL, `isEWTRequested` INTEGER, `estimatedWaitTimeInSeconds` INTEGER, PRIMARY KEY(`id`), FOREIGN KEY(`parentEntryId`) REFERENCES `DatabaseConversationEntry`(`entryId`) ON UPDATE CASCADE ON DELETE CASCADE )");
            q9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_DatabaseRoutingResult_parentEntryId` ON `DatabaseRoutingResult` (`parentEntryId`)");
            q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `DatabaseRoutingWorkResult` (`id` TEXT NOT NULL, `workType` TEXT NOT NULL, `parentEntryId` TEXT NOT NULL, PRIMARY KEY(`id`), FOREIGN KEY(`parentEntryId`) REFERENCES `DatabaseConversationEntry`(`entryId`) ON UPDATE CASCADE ON DELETE CASCADE )");
            q9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_DatabaseRoutingWorkResult_parentEntryId` ON `DatabaseRoutingWorkResult` (`parentEntryId`)");
            q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `DatabaseSessionStatusChanged` (`id` TEXT NOT NULL, `sessionId` TEXT NOT NULL, `channelAddressIdentifier` TEXT NOT NULL, `conversationId` BLOB NOT NULL, `sessionStatus` TEXT NOT NULL, `sessionStartTime` INTEGER NOT NULL, `sessionStatusPrev` TEXT, `sessionEndTime` INTEGER, `sessionEndedByRole` TEXT, `parentEntryId` TEXT NOT NULL, PRIMARY KEY(`id`), FOREIGN KEY(`parentEntryId`) REFERENCES `DatabaseConversationEntry`(`entryId`) ON UPDATE CASCADE ON DELETE CASCADE )");
            q9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_DatabaseSessionStatusChanged_parentEntryId` ON `DatabaseSessionStatusChanged` (`parentEntryId`)");
            q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `DatabaseOptionItem` (`optionId` TEXT NOT NULL, `title` TEXT, `type` TEXT NOT NULL, `sortId` INTEGER NOT NULL, `optionValue` TEXT DEFAULT NULL, `experienceTypeValue` TEXT, `parentId` TEXT NOT NULL, PRIMARY KEY(`optionId`, `parentId`))");
            q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `DatabaseOptionItemCrossRef` (`entryId` TEXT NOT NULL, `optionId` TEXT NOT NULL, PRIMARY KEY(`entryId`, `optionId`))");
            q9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_DatabaseOptionItemCrossRef_optionId` ON `DatabaseOptionItemCrossRef` (`optionId`)");
            q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `DatabaseAttachment` (`id` TEXT NOT NULL, `name` TEXT NOT NULL, `mimeType` TEXT NOT NULL, `url` TEXT, `parentEntryId` TEXT NOT NULL, `resultType` TEXT, `referenceId` TEXT, `errorMessage` TEXT, `errorType` TEXT, PRIMARY KEY(`id`, `parentEntryId`), FOREIGN KEY(`parentEntryId`) REFERENCES `DatabaseMessage`(`entryId`) ON UPDATE CASCADE ON DELETE CASCADE )");
            q9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_DatabaseAttachment_parentEntryId` ON `DatabaseAttachment` (`parentEntryId`)");
            q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `DatabaseRichLink` (`imageId` TEXT NOT NULL, `title` TEXT NOT NULL, `url` TEXT NOT NULL, `assetUrl` TEXT NOT NULL, `mimeType` TEXT NOT NULL, `description` TEXT, `name` TEXT NOT NULL, `parentEntryId` TEXT NOT NULL, PRIMARY KEY(`imageId`), FOREIGN KEY(`parentEntryId`) REFERENCES `DatabaseMessage`(`entryId`) ON UPDATE CASCADE ON DELETE CASCADE )");
            q9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_DatabaseRichLink_parentEntryId` ON `DatabaseRichLink` (`parentEntryId`)");
            q9.a.a(connection, "CREATE UNIQUE INDEX IF NOT EXISTS `index_DatabaseRichLink_parentEntryId_imageId` ON `DatabaseRichLink` (`parentEntryId`, `imageId`)");
            q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `DatabaseWebView` (`id` TEXT NOT NULL, `title` TEXT NOT NULL, `url` TEXT, `queryParams` TEXT NOT NULL, `pathParams` TEXT NOT NULL, `parentEntryId` TEXT NOT NULL, `formattedUrl` TEXT, PRIMARY KEY(`id`), FOREIGN KEY(`parentEntryId`) REFERENCES `DatabaseMessage`(`entryId`) ON UPDATE CASCADE ON DELETE CASCADE )");
            q9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_DatabaseWebView_parentEntryId` ON `DatabaseWebView` (`parentEntryId`)");
            q9.a.a(connection, "CREATE UNIQUE INDEX IF NOT EXISTS `index_DatabaseWebView_parentEntryId_id` ON `DatabaseWebView` (`parentEntryId`, `id`)");
            q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `DatabasePreChatField` (`name` TEXT NOT NULL, `order` INTEGER NOT NULL, `type` TEXT NOT NULL, `required` INTEGER NOT NULL, `maxLength` INTEGER NOT NULL, `userInput` TEXT NOT NULL, `errorType` TEXT NOT NULL, `isHidden` INTEGER NOT NULL DEFAULT false, `conversationId` BLOB NOT NULL, `choiceListId` TEXT, `display` TEXT NOT NULL, PRIMARY KEY(`name`, `conversationId`))");
            q9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_DatabasePreChatField_conversationId` ON `DatabasePreChatField` (`conversationId`)");
            q9.a.a(connection, "CREATE UNIQUE INDEX IF NOT EXISTS `index_DatabasePreChatField_name_conversationId_choiceListId` ON `DatabasePreChatField` (`name`, `conversationId`, `choiceListId`)");
            q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `DatabaseChoiceListValue` (`order` INTEGER NOT NULL, `choiceListValueName` TEXT NOT NULL, `choiceListValueId` TEXT NOT NULL, `isDefaultValue` INTEGER NOT NULL, `label` TEXT NOT NULL, `choiceListId` TEXT NOT NULL, `conversationId` BLOB NOT NULL, PRIMARY KEY(`conversationId`, `choiceListValueId`), FOREIGN KEY(`choiceListId`, `conversationId`) REFERENCES `DatabaseChoiceListCrossRef`(`choiceListId`, `conversationId`) ON UPDATE CASCADE ON DELETE CASCADE )");
            q9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_DatabaseChoiceListValue_choiceListId_conversationId` ON `DatabaseChoiceListValue` (`choiceListId`, `conversationId`)");
            q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `DatabaseChoiceListCrossRef` (`name` TEXT NOT NULL, `choiceListId` TEXT NOT NULL, `conversationId` BLOB NOT NULL, PRIMARY KEY(`choiceListId`, `conversationId`), FOREIGN KEY(`name`, `conversationId`, `choiceListId`) REFERENCES `DatabasePreChatField`(`name`, `conversationId`, `choiceListId`) ON UPDATE CASCADE ON DELETE CASCADE )");
            q9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_DatabaseChoiceListCrossRef_conversationId` ON `DatabaseChoiceListCrossRef` (`conversationId`)");
            q9.a.a(connection, "CREATE UNIQUE INDEX IF NOT EXISTS `index_DatabaseChoiceListCrossRef_name_conversationId_choiceListId` ON `DatabaseChoiceListCrossRef` (`name`, `conversationId`, `choiceListId`)");
            q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `DatabaseExperienceType` (`parentEntryId` TEXT NOT NULL, `message` TEXT NOT NULL, `values` TEXT NOT NULL, PRIMARY KEY(`parentEntryId`), FOREIGN KEY(`parentEntryId`) REFERENCES `DatabaseMessage`(`entryId`) ON UPDATE CASCADE ON DELETE CASCADE )");
            q9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_DatabaseExperienceType_parentEntryId` ON `DatabaseExperienceType` (`parentEntryId`)");
            q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `DatabaseExperienceTypeChoices` (`id` TEXT NOT NULL, `parentEntryId` TEXT NOT NULL, `message` TEXT, `targetType` TEXT NOT NULL, `targetProperty` TEXT, `sourceType` TEXT NOT NULL DEFAULT '', `sourceProperty` TEXT, `optionType` TEXT, PRIMARY KEY(`id`), FOREIGN KEY(`parentEntryId`) REFERENCES `DatabaseMessage`(`entryId`) ON UPDATE CASCADE ON DELETE CASCADE )");
            q9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_DatabaseExperienceTypeChoices_parentEntryId` ON `DatabaseExperienceTypeChoices` (`parentEntryId`)");
            q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `DatabaseExperienceTypeResponse` (`id` TEXT NOT NULL, `parentEntryId` TEXT NOT NULL, `responseType` TEXT NOT NULL, `selectedValues` TEXT NOT NULL, PRIMARY KEY(`id`), FOREIGN KEY(`parentEntryId`) REFERENCES `DatabaseMessage`(`entryId`) ON UPDATE NO ACTION ON DELETE CASCADE )");
            q9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_DatabaseExperienceTypeResponse_parentEntryId` ON `DatabaseExperienceTypeResponse` (`parentEntryId`)");
            q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `DatabaseUnknownEntry` (`id` TEXT NOT NULL, `parentEntryId` TEXT NOT NULL, PRIMARY KEY(`id`), FOREIGN KEY(`parentEntryId`) REFERENCES `DatabaseConversationEntry`(`entryId`) ON UPDATE CASCADE ON DELETE CASCADE )");
            q9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_DatabaseUnknownEntry_parentEntryId` ON `DatabaseUnknownEntry` (`parentEntryId`)");
            q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `DatabaseFormInputs` (`parentEntryId` TEXT NOT NULL, `formTitle` TEXT NOT NULL, `message` TEXT NOT NULL, `inputs` TEXT, `confirmMessage` TEXT, `type` TEXT, PRIMARY KEY(`parentEntryId`), FOREIGN KEY(`parentEntryId`) REFERENCES `DatabaseMessage`(`entryId`) ON UPDATE CASCADE ON DELETE CASCADE )");
            q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `DatabaseSingleInputSection` (`parentEntryId` TEXT NOT NULL, `nextSectionInputId` TEXT, `submitForm` INTEGER, `sectionType` TEXT NOT NULL, `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, FOREIGN KEY(`parentEntryId`) REFERENCES `DatabaseMessage`(`entryId`) ON UPDATE CASCADE ON DELETE CASCADE )");
            q9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_DatabaseSingleInputSection_parentEntryId` ON `DatabaseSingleInputSection` (`parentEntryId`)");
            q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `DatabaseSelectInput` (`parentSectionId` INTEGER NOT NULL, `id` TEXT NOT NULL, `label` TEXT NOT NULL, `hintText` TEXT, `required` INTEGER, `multipleSelection` INTEGER NOT NULL, `selectedOptionIndex` INTEGER, `inputType` TEXT NOT NULL, PRIMARY KEY(`id`, `parentSectionId`), FOREIGN KEY(`parentSectionId`) REFERENCES `DatabaseSingleInputSection`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            q9.a.a(connection, "CREATE UNIQUE INDEX IF NOT EXISTS `index_DatabaseSelectInput_parentSectionId` ON `DatabaseSelectInput` (`parentSectionId`)");
            q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `DatabaseDatePickerInput` (`parentSectionId` INTEGER NOT NULL, `id` TEXT NOT NULL, `label` TEXT NOT NULL, `hintText` TEXT, `required` INTEGER, `dateFormat` TEXT, `startDate` TEXT, `minimumDate` TEXT, `maximumDate` TEXT, `inputType` TEXT NOT NULL, PRIMARY KEY(`id`, `parentSectionId`), FOREIGN KEY(`parentSectionId`) REFERENCES `DatabaseSingleInputSection`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            q9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_DatabaseDatePickerInput_parentSectionId` ON `DatabaseDatePickerInput` (`parentSectionId`)");
            q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `DatabaseTextInput` (`parentSectionId` INTEGER NOT NULL, `id` TEXT NOT NULL, `label` TEXT NOT NULL, `hintText` TEXT, `required` INTEGER, `textInputType` TEXT, `placeholder` TEXT, `prefixText` TEXT, `maximumCharacterCount` INTEGER, `textContentType` TEXT, `keyboardType` TEXT, `inputType` TEXT NOT NULL, PRIMARY KEY(`id`, `parentSectionId`), FOREIGN KEY(`parentSectionId`) REFERENCES `DatabaseSingleInputSection`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            q9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_DatabaseTextInput_parentSectionId` ON `DatabaseTextInput` (`parentSectionId`)");
            q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `DatabaseFormOptionItemCrossRef` (`parentSectionId` INTEGER NOT NULL, `parentId` TEXT NOT NULL, PRIMARY KEY(`parentSectionId`, `parentId`), FOREIGN KEY(`parentSectionId`) REFERENCES `DatabaseSelectInput`(`parentSectionId`) ON UPDATE CASCADE ON DELETE CASCADE )");
            q9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_DatabaseFormOptionItemCrossRef_parentId` ON `DatabaseFormOptionItemCrossRef` (`parentId`)");
            q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `DatabaseFormOptionItemSelectionCrossRef` (`id` INTEGER NOT NULL, `optionId` TEXT NOT NULL, PRIMARY KEY(`id`, `optionId`), FOREIGN KEY(`id`) REFERENCES `DatabaseInputValue`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            q9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_DatabaseFormOptionItemSelectionCrossRef_optionId` ON `DatabaseFormOptionItemSelectionCrossRef` (`optionId`)");
            q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `DatabaseFormResponse` (`parentEntryId` TEXT NOT NULL, `resultType` TEXT, `formTitle` TEXT, `inputValues` TEXT, PRIMARY KEY(`parentEntryId`), FOREIGN KEY(`parentEntryId`) REFERENCES `DatabaseMessage`(`entryId`) ON UPDATE CASCADE ON DELETE CASCADE )");
            q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `DatabaseFormError` (`parentEntryId` TEXT NOT NULL, `errorType` TEXT NOT NULL, `errorMessage` TEXT NOT NULL, `errorCode` TEXT, PRIMARY KEY(`parentEntryId`), FOREIGN KEY(`parentEntryId`) REFERENCES `DatabaseFormResponse`(`parentEntryId`) ON UPDATE CASCADE ON DELETE CASCADE )");
            q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `DatabaseRecordResult` (`parentEntryId` TEXT NOT NULL, `recordReferenceId` TEXT NOT NULL, `isCreated` INTEGER NOT NULL, `resultMessage` TEXT, PRIMARY KEY(`parentEntryId`), FOREIGN KEY(`parentEntryId`) REFERENCES `DatabaseFormResponse`(`parentEntryId`) ON UPDATE CASCADE ON DELETE CASCADE )");
            q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `DatabaseInputValue` (`parentEntryId` TEXT NOT NULL, `inputValueType` TEXT NOT NULL, `inputValueId` TEXT NOT NULL, `inputValueLabel` TEXT, `valueType` TEXT, `value` TEXT, `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, FOREIGN KEY(`parentEntryId`) REFERENCES `DatabaseFormResponse`(`parentEntryId`) ON UPDATE CASCADE ON DELETE CASCADE )");
            q9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_DatabaseInputValue_parentEntryId` ON `DatabaseInputValue` (`parentEntryId`)");
            q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `DatabaseCarousel` (`parentEntryId` TEXT NOT NULL, PRIMARY KEY(`parentEntryId`), FOREIGN KEY(`parentEntryId`) REFERENCES `DatabaseMessage`(`entryId`) ON UPDATE CASCADE ON DELETE CASCADE )");
            q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `DatabaseItemWithInteractions` (`parentEntryId` TEXT NOT NULL, `title` TEXT NOT NULL, `subTitle` TEXT, `imageId` TEXT NOT NULL, `itemId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, FOREIGN KEY(`parentEntryId`) REFERENCES `DatabaseCarousel`(`parentEntryId`) ON UPDATE CASCADE ON DELETE CASCADE )");
            q9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_DatabaseItemWithInteractions_parentEntryId` ON `DatabaseItemWithInteractions` (`parentEntryId`)");
            q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `DatabaseItemWithInteractionsCrossRef` (`itemId` INTEGER NOT NULL, `parentId` TEXT NOT NULL, PRIMARY KEY(`itemId`, `parentId`), FOREIGN KEY(`itemId`) REFERENCES `DatabaseItemWithInteractions`(`itemId`) ON UPDATE CASCADE ON DELETE CASCADE )");
            q9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_DatabaseItemWithInteractionsCrossRef_parentId` ON `DatabaseItemWithInteractionsCrossRef` (`parentId`)");
            q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `DatabaseStreamingToken` (`tokenType` TEXT NOT NULL, `sequenceNumber` INTEGER NOT NULL, `timestamp` INTEGER NOT NULL, `targetMessageIdentifier` TEXT NOT NULL, `batchNumber` INTEGER NOT NULL DEFAULT -1, `turnId` TEXT NOT NULL DEFAULT '-1', `text` TEXT, `valid` INTEGER, `reason` TEXT, PRIMARY KEY(`targetMessageIdentifier`, `sequenceNumber`), FOREIGN KEY(`targetMessageIdentifier`) REFERENCES `DatabaseConversationEntry`(`identifier`) ON UPDATE CASCADE ON DELETE CASCADE )");
            q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `DatabaseCitation` (`parentEntryId` TEXT NOT NULL, `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, FOREIGN KEY(`parentEntryId`) REFERENCES `DatabaseMessage`(`entryId`) ON UPDATE CASCADE ON DELETE CASCADE )");
            q9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_DatabaseCitation_parentEntryId` ON `DatabaseCitation` (`parentEntryId`)");
            q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `DatabaseCitedReference` (`parentId` INTEGER NOT NULL, `citedReferenceType` TEXT NOT NULL, `url` TEXT NOT NULL, `recordId` TEXT, `label` TEXT, PRIMARY KEY(`parentId`), FOREIGN KEY(`parentId`) REFERENCES `DatabaseCitation`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `DatabaseCitedDetails` (`parentId` INTEGER NOT NULL, `citedDetailsType` TEXT NOT NULL, PRIMARY KEY(`parentId`), FOREIGN KEY(`parentId`) REFERENCES `DatabaseCitation`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `DatabaseCitedInlineMetadata` (`parentId` INTEGER NOT NULL, `citedLocationOffset` INTEGER NOT NULL, `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `claimStartOffset` INTEGER, `claimEndOffset` INTEGER, FOREIGN KEY(`parentId`) REFERENCES `DatabaseCitedDetails`(`parentId`) ON UPDATE CASCADE ON DELETE CASCADE )");
            q9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_DatabaseCitedInlineMetadata_parentId` ON `DatabaseCitedInlineMetadata` (`parentId`)");
            q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `DatabaseErrorMessage` (`parentEntryId` TEXT NOT NULL, `title` TEXT NOT NULL, `errorCode` TEXT NOT NULL, PRIMARY KEY(`parentEntryId`), FOREIGN KEY(`parentEntryId`) REFERENCES `DatabaseMessage`(`entryId`) ON UPDATE CASCADE ON DELETE CASCADE )");
            q9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_DatabaseErrorMessage_parentEntryId` ON `DatabaseErrorMessage` (`parentEntryId`)");
            q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `DatabaseErrorDetail` (`parentErrorMessageId` TEXT NOT NULL, `errorMessage` TEXT NOT NULL, `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, FOREIGN KEY(`parentErrorMessageId`) REFERENCES `DatabaseErrorMessage`(`parentEntryId`) ON UPDATE NO ACTION ON DELETE CASCADE )");
            q9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_DatabaseErrorDetail_parentErrorMessageId` ON `DatabaseErrorDetail` (`parentErrorMessageId`)");
            q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `DatabaseCancelAction` (`messageId` TEXT NOT NULL, `inReplyToMessageId` TEXT NOT NULL, `sequenceId` INTEGER NOT NULL, `timestamp` INTEGER NOT NULL, PRIMARY KEY(`messageId`), FOREIGN KEY(`messageId`) REFERENCES `DatabaseMessage`(`entryId`) ON UPDATE NO ACTION ON DELETE CASCADE )");
            q9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_DatabaseCancelAction_messageId` ON `DatabaseCancelAction` (`messageId`)");
            q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `DatabaseConversationUpdated` (`entryId` TEXT NOT NULL, `updatedBy` TEXT NOT NULL, PRIMARY KEY(`entryId`), FOREIGN KEY(`entryId`) REFERENCES `DatabaseConversationEntry`(`entryId`) ON UPDATE CASCADE ON DELETE CASCADE )");
            q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `DatabaseConversationUpdateOperation` (`activeModalities` TEXT NOT NULL, `transitionType` TEXT NOT NULL, `updateType` TEXT NOT NULL, `parentEntryId` TEXT NOT NULL, `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, FOREIGN KEY(`parentEntryId`) REFERENCES `DatabaseConversationUpdated`(`entryId`) ON UPDATE CASCADE ON DELETE CASCADE )");
            q9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_DatabaseConversationUpdateOperation_parentEntryId` ON `DatabaseConversationUpdateOperation` (`parentEntryId`)");
            q9.a.a(connection, "CREATE VIEW `DatabaseActiveParticipant` AS SELECT conversationId, subject, operation, entryId, supportedModalities, MAX(transcriptedTimestamp) as transcriptedTimestamp FROM DatabaseEntriesParticipantCrossRef\n\n        INNER JOIN(SELECT unitId as parentUnitId, operation, entryId, supportedModalities FROM DatabaseEntries)\n            ON unitId = parentUnitId\n\n            INNER JOIN(SELECT conversationId, entryId as parentEntryId, transcriptedTimestamp, entryType FROM DatabaseConversationEntry)\n            ON entryId = parentEntryId AND entryType = 'ParticipantChanged'\n\n        GROUP BY conversationId, subject\n        HAVING operation = 'Add'\n        ORDER BY transcriptedTimestamp ASC");
            q9.a.a(connection, "CREATE VIEW `DatabaseChoicesResponse` AS SELECT DatabaseOptionItemCrossRef.entryId as entryId, DatabaseOptionItemCrossRef.optionId as optionId, originalEntryId FROM DatabaseOptionItemCrossRef\n        INNER JOIN(SELECT entryId as parentEntryId FROM DatabaseConversationEntry) ON entryId = parentEntryId\n            INNER JOIN(SELECT entryId as messageEntryId, inReplyToMessageId FROM DatabaseMessage) ON parentEntryId = messageEntryId\n\n                INNER JOIN(SELECT entryId as originalEntryId, identifier FROM DatabaseConversationEntry) ON inReplyToMessageId = identifier");
            q9.a.a(connection, "CREATE VIEW `DatabaseUnreadMessageConversationEntries` AS SELECT ce.conversationId, ce.entryId FROM DatabaseConversationEntry as ce\n            INNER JOIN DatabaseConversationEntryParticipantCrossRef as cep ON cep.entryId = ce.entryId\n            INNER JOIN DatabaseParticipant as p ON p.subject = cep.subject AND p.isLocal = 0 AND p.role != \"System\"\n            INNER JOIN DatabaseConversation as c ON c.identifier =  ce.conversationId\n\n        WHERE ce.entryType = \"Message\" AND ce.transcriptedTimestamp > COALESCE(\n            (SELECT transcriptedTimestamp FROM DatabaseConversationEntry as cew WHERE cew.identifier = c.inboundHighWatermarkEntryId),-1)");
            q9.a.a(connection, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            q9.a.a(connection, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '09c8bd8dd592ac13834265912949a878')");
        }

        public void dropAllTables(b connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            q9.a.a(connection, "DROP TABLE IF EXISTS `DatabaseDeployment`");
            q9.a.a(connection, "DROP TABLE IF EXISTS `DatabaseParticipant`");
            q9.a.a(connection, "DROP TABLE IF EXISTS `DatabaseParticipantMenu`");
            q9.a.a(connection, "DROP TABLE IF EXISTS `DatabaseConversation`");
            q9.a.a(connection, "DROP TABLE IF EXISTS `DatabaseConversationParticipantCrossRef`");
            q9.a.a(connection, "DROP TABLE IF EXISTS `DatabaseConversationEntryParticipantCrossRef`");
            q9.a.a(connection, "DROP TABLE IF EXISTS `DatabaseEntriesParticipantCrossRef`");
            q9.a.a(connection, "DROP TABLE IF EXISTS `DatabaseNotificationToken`");
            q9.a.a(connection, "DROP TABLE IF EXISTS `DatabaseConversationEntry`");
            q9.a.a(connection, "DROP TABLE IF EXISTS `DatabaseMessage`");
            q9.a.a(connection, "DROP TABLE IF EXISTS `DatabaseEntries`");
            q9.a.a(connection, "DROP TABLE IF EXISTS `DatabaseRoutingResult`");
            q9.a.a(connection, "DROP TABLE IF EXISTS `DatabaseRoutingWorkResult`");
            q9.a.a(connection, "DROP TABLE IF EXISTS `DatabaseSessionStatusChanged`");
            q9.a.a(connection, "DROP TABLE IF EXISTS `DatabaseOptionItem`");
            q9.a.a(connection, "DROP TABLE IF EXISTS `DatabaseOptionItemCrossRef`");
            q9.a.a(connection, "DROP TABLE IF EXISTS `DatabaseAttachment`");
            q9.a.a(connection, "DROP TABLE IF EXISTS `DatabaseRichLink`");
            q9.a.a(connection, "DROP TABLE IF EXISTS `DatabaseWebView`");
            q9.a.a(connection, "DROP TABLE IF EXISTS `DatabasePreChatField`");
            q9.a.a(connection, "DROP TABLE IF EXISTS `DatabaseChoiceListValue`");
            q9.a.a(connection, "DROP TABLE IF EXISTS `DatabaseChoiceListCrossRef`");
            q9.a.a(connection, "DROP TABLE IF EXISTS `DatabaseExperienceType`");
            q9.a.a(connection, "DROP TABLE IF EXISTS `DatabaseExperienceTypeChoices`");
            q9.a.a(connection, "DROP TABLE IF EXISTS `DatabaseExperienceTypeResponse`");
            q9.a.a(connection, "DROP TABLE IF EXISTS `DatabaseUnknownEntry`");
            q9.a.a(connection, "DROP TABLE IF EXISTS `DatabaseFormInputs`");
            q9.a.a(connection, "DROP TABLE IF EXISTS `DatabaseSingleInputSection`");
            q9.a.a(connection, "DROP TABLE IF EXISTS `DatabaseSelectInput`");
            q9.a.a(connection, "DROP TABLE IF EXISTS `DatabaseDatePickerInput`");
            q9.a.a(connection, "DROP TABLE IF EXISTS `DatabaseTextInput`");
            q9.a.a(connection, "DROP TABLE IF EXISTS `DatabaseFormOptionItemCrossRef`");
            q9.a.a(connection, "DROP TABLE IF EXISTS `DatabaseFormOptionItemSelectionCrossRef`");
            q9.a.a(connection, "DROP TABLE IF EXISTS `DatabaseFormResponse`");
            q9.a.a(connection, "DROP TABLE IF EXISTS `DatabaseFormError`");
            q9.a.a(connection, "DROP TABLE IF EXISTS `DatabaseRecordResult`");
            q9.a.a(connection, "DROP TABLE IF EXISTS `DatabaseInputValue`");
            q9.a.a(connection, "DROP TABLE IF EXISTS `DatabaseCarousel`");
            q9.a.a(connection, "DROP TABLE IF EXISTS `DatabaseItemWithInteractions`");
            q9.a.a(connection, "DROP TABLE IF EXISTS `DatabaseItemWithInteractionsCrossRef`");
            q9.a.a(connection, "DROP TABLE IF EXISTS `DatabaseStreamingToken`");
            q9.a.a(connection, "DROP TABLE IF EXISTS `DatabaseCitation`");
            q9.a.a(connection, "DROP TABLE IF EXISTS `DatabaseCitedReference`");
            q9.a.a(connection, "DROP TABLE IF EXISTS `DatabaseCitedDetails`");
            q9.a.a(connection, "DROP TABLE IF EXISTS `DatabaseCitedInlineMetadata`");
            q9.a.a(connection, "DROP TABLE IF EXISTS `DatabaseErrorMessage`");
            q9.a.a(connection, "DROP TABLE IF EXISTS `DatabaseErrorDetail`");
            q9.a.a(connection, "DROP TABLE IF EXISTS `DatabaseCancelAction`");
            q9.a.a(connection, "DROP TABLE IF EXISTS `DatabaseConversationUpdated`");
            q9.a.a(connection, "DROP TABLE IF EXISTS `DatabaseConversationUpdateOperation`");
            q9.a.a(connection, "DROP VIEW IF EXISTS `DatabaseActiveParticipant`");
            q9.a.a(connection, "DROP VIEW IF EXISTS `DatabaseChoicesResponse`");
            q9.a.a(connection, "DROP VIEW IF EXISTS `DatabaseUnreadMessageConversationEntries`");
        }

        public void onCreate(b connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
        }

        public void onOpen(b connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            q9.a.a(connection, "PRAGMA foreign_keys = ON");
            CoreDatabase_Impl.this.internalInitInvalidationTracker(connection);
        }

        public void onPostMigrate(b connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
        }

        public void onPreMigrate(b connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            c.a(connection);
        }

        public m0.a onValidateSchema(b connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("developerName", new t.a("developerName", "TEXT", true, 1, (String) null, 1));
            linkedHashMap.put("organizationId", new t.a("organizationId", "TEXT", true, 0, (String) null, 1));
            t tVar = new t("DatabaseDeployment", linkedHashMap, new LinkedHashSet(), new LinkedHashSet());
            t.b bVar = t.e;
            t tVarA = bVar.a(connection, "DatabaseDeployment");
            if (!tVar.equals(tVarA)) {
                return new m0.a(false, "DatabaseDeployment(com.salesforce.android.smi.database.room.model.DatabaseDeployment).\n Expected:\n" + tVar + "\n Found:\n" + tVarA);
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.put("subject", new t.a("subject", "TEXT", true, 1, (String) null, 1));
            linkedHashMap2.put("isLocal", new t.a("isLocal", "INTEGER", true, 0, (String) null, 1));
            linkedHashMap2.put("app", new t.a("app", "TEXT", false, 0, (String) null, 1));
            linkedHashMap2.put("role", new t.a("role", "TEXT", false, 0, (String) null, 1));
            linkedHashMap2.put("context", new t.a("context", "TEXT", false, 0, (String) null, 1));
            linkedHashMap2.put("displayName", new t.a("displayName", "TEXT", true, 0, "'User'", 1));
            t tVar2 = new t("DatabaseParticipant", linkedHashMap2, new LinkedHashSet(), new LinkedHashSet());
            t tVarA2 = bVar.a(connection, "DatabaseParticipant");
            if (!tVar2.equals(tVarA2)) {
                return new m0.a(false, "DatabaseParticipant(com.salesforce.android.smi.database.room.model.DatabaseParticipant).\n Expected:\n" + tVar2 + "\n Found:\n" + tVarA2);
            }
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            linkedHashMap3.put("entryId", new t.a("entryId", "TEXT", true, 1, (String) null, 1));
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            linkedHashSet.add(new t.c("DatabaseConversationEntry", "CASCADE", "CASCADE", CollectionsKt.listOf("entryId"), CollectionsKt.listOf("entryId")));
            t tVar3 = new t("DatabaseParticipantMenu", linkedHashMap3, linkedHashSet, new LinkedHashSet());
            t tVarA3 = bVar.a(connection, "DatabaseParticipantMenu");
            if (!tVar3.equals(tVarA3)) {
                return new m0.a(false, "DatabaseParticipantMenu(com.salesforce.android.smi.database.room.model.entryPayload.event.DatabaseParticipantMenu).\n Expected:\n" + tVar3 + "\n Found:\n" + tVarA3);
            }
            LinkedHashMap linkedHashMap4 = new LinkedHashMap();
            linkedHashMap4.put("identifier", new t.a("identifier", "BLOB", true, 1, (String) null, 1));
            linkedHashMap4.put("developerName", new t.a("developerName", "TEXT", true, 0, (String) null, 1));
            linkedHashMap4.put("createdAt", new t.a("createdAt", "INTEGER", false, 0, (String) null, 1));
            linkedHashMap4.put("endedAt", new t.a("endedAt", "INTEGER", false, 0, "NULL", 1));
            linkedHashMap4.put("inboundHighWatermarkEntryId", new t.a("inboundHighWatermarkEntryId", "TEXT", false, 0, (String) null, 1));
            linkedHashMap4.put("outboundHighWatermarkEntryId", new t.a("outboundHighWatermarkEntryId", "TEXT", false, 0, (String) null, 1));
            linkedHashMap4.put("lastActivityTimestamp", new t.a("lastActivityTimestamp", "INTEGER", true, 0, "0", 1));
            linkedHashMap4.put("preChatSubmissionTimestamp", new t.a("preChatSubmissionTimestamp", "INTEGER", false, 0, (String) null, 1));
            linkedHashMap4.put("activeModalities", new t.a("activeModalities", "TEXT", false, 0, "NULL", 1));
            linkedHashMap4.put("modalityTransitionType", new t.a("modalityTransitionType", "TEXT", false, 0, "NULL", 1));
            linkedHashMap4.put("isTermsAndConditionsEnabled", new t.a("isTermsAndConditionsEnabled", "INTEGER", false, 0, (String) null, 1));
            linkedHashMap4.put("isTermsAndConditionsRequired", new t.a("isTermsAndConditionsRequired", "INTEGER", false, 0, (String) null, 1));
            linkedHashMap4.put("label", new t.a("label", "TEXT", false, 0, (String) null, 1));
            linkedHashMap4.put("isChecked", new t.a("isChecked", "INTEGER", false, 0, (String) null, 1));
            linkedHashMap4.put("errorType", new t.a("errorType", "TEXT", false, 0, (String) null, 1));
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            linkedHashSet2.add(new t.c("DatabaseDeployment", "CASCADE", "CASCADE", CollectionsKt.listOf("developerName"), CollectionsKt.listOf("developerName")));
            LinkedHashSet linkedHashSet3 = new LinkedHashSet();
            linkedHashSet3.add(new t.d("index_DatabaseConversation_developerName", false, CollectionsKt.listOf("developerName"), CollectionsKt.listOf("ASC")));
            t tVar4 = new t("DatabaseConversation", linkedHashMap4, linkedHashSet2, linkedHashSet3);
            t tVarA4 = bVar.a(connection, "DatabaseConversation");
            if (!tVar4.equals(tVarA4)) {
                return new m0.a(false, "DatabaseConversation(com.salesforce.android.smi.database.room.model.DatabaseConversation).\n Expected:\n" + tVar4 + "\n Found:\n" + tVarA4);
            }
            LinkedHashMap linkedHashMap5 = new LinkedHashMap();
            linkedHashMap5.put("identifier", new t.a("identifier", "BLOB", true, 1, (String) null, 1));
            linkedHashMap5.put("subject", new t.a("subject", "TEXT", true, 2, (String) null, 1));
            LinkedHashSet linkedHashSet4 = new LinkedHashSet();
            LinkedHashSet linkedHashSet5 = new LinkedHashSet();
            linkedHashSet5.add(new t.d("index_DatabaseConversationParticipantCrossRef_subject", false, CollectionsKt.listOf("subject"), CollectionsKt.listOf("ASC")));
            linkedHashSet5.add(new t.d("index_DatabaseConversationParticipantCrossRef_identifier", false, CollectionsKt.listOf("identifier"), CollectionsKt.listOf("ASC")));
            t tVar5 = new t("DatabaseConversationParticipantCrossRef", linkedHashMap5, linkedHashSet4, linkedHashSet5);
            t tVarA5 = bVar.a(connection, "DatabaseConversationParticipantCrossRef");
            if (!tVar5.equals(tVarA5)) {
                return new m0.a(false, "DatabaseConversationParticipantCrossRef(com.salesforce.android.smi.database.room.model.crossReference.DatabaseConversationParticipantCrossRef).\n Expected:\n" + tVar5 + "\n Found:\n" + tVarA5);
            }
            LinkedHashMap linkedHashMap6 = new LinkedHashMap();
            linkedHashMap6.put("entryId", new t.a("entryId", "TEXT", true, 1, (String) null, 1));
            linkedHashMap6.put("subject", new t.a("subject", "TEXT", true, 2, (String) null, 1));
            LinkedHashSet linkedHashSet6 = new LinkedHashSet();
            LinkedHashSet linkedHashSet7 = new LinkedHashSet();
            linkedHashSet7.add(new t.d("index_DatabaseConversationEntryParticipantCrossRef_subject", false, CollectionsKt.listOf("subject"), CollectionsKt.listOf("ASC")));
            linkedHashSet7.add(new t.d("index_DatabaseConversationEntryParticipantCrossRef_entryId", false, CollectionsKt.listOf("entryId"), CollectionsKt.listOf("ASC")));
            t tVar6 = new t("DatabaseConversationEntryParticipantCrossRef", linkedHashMap6, linkedHashSet6, linkedHashSet7);
            t tVarA6 = bVar.a(connection, "DatabaseConversationEntryParticipantCrossRef");
            if (!tVar6.equals(tVarA6)) {
                return new m0.a(false, "DatabaseConversationEntryParticipantCrossRef(com.salesforce.android.smi.database.room.model.crossReference.DatabaseConversationEntryParticipantCrossRef).\n Expected:\n" + tVar6 + "\n Found:\n" + tVarA6);
            }
            LinkedHashMap linkedHashMap7 = new LinkedHashMap();
            linkedHashMap7.put("unitId", new t.a("unitId", "INTEGER", true, 1, (String) null, 1));
            linkedHashMap7.put("subject", new t.a("subject", "TEXT", true, 2, (String) null, 1));
            LinkedHashSet linkedHashSet8 = new LinkedHashSet();
            LinkedHashSet linkedHashSet9 = new LinkedHashSet();
            linkedHashSet9.add(new t.d("index_DatabaseEntriesParticipantCrossRef_subject", false, CollectionsKt.listOf("subject"), CollectionsKt.listOf("ASC")));
            t tVar7 = new t("DatabaseEntriesParticipantCrossRef", linkedHashMap7, linkedHashSet8, linkedHashSet9);
            t tVarA7 = bVar.a(connection, "DatabaseEntriesParticipantCrossRef");
            if (!tVar7.equals(tVarA7)) {
                return new m0.a(false, "DatabaseEntriesParticipantCrossRef(com.salesforce.android.smi.database.room.model.crossReference.DatabaseEntriesParticipantCrossRef).\n Expected:\n" + tVar7 + "\n Found:\n" + tVarA7);
            }
            LinkedHashMap linkedHashMap8 = new LinkedHashMap();
            linkedHashMap8.put("deviceId", new t.a("deviceId", "TEXT", true, 0, (String) null, 1));
            linkedHashMap8.put("deviceToken", new t.a("deviceToken", "TEXT", true, 0, (String) null, 1));
            linkedHashMap8.put("appVersion", new t.a("appVersion", "TEXT", false, 0, (String) null, 1));
            linkedHashMap8.put("status", new t.a("status", "TEXT", true, 0, (String) null, 1));
            linkedHashMap8.put(Auth.CAPABILITIES_KEY, new t.a(Auth.CAPABILITIES_KEY, "TEXT", true, 0, "''", 1));
            linkedHashMap8.put("id", new t.a("id", "INTEGER", true, 1, (String) null, 1));
            t tVar8 = new t("DatabaseNotificationToken", linkedHashMap8, new LinkedHashSet(), new LinkedHashSet());
            t tVarA8 = bVar.a(connection, "DatabaseNotificationToken");
            if (!tVar8.equals(tVarA8)) {
                return new m0.a(false, "DatabaseNotificationToken(com.salesforce.android.smi.database.room.model.DatabaseNotificationToken).\n Expected:\n" + tVar8 + "\n Found:\n" + tVarA8);
            }
            LinkedHashMap linkedHashMap9 = new LinkedHashMap();
            linkedHashMap9.put("senderDisplayName", new t.a("senderDisplayName", "TEXT", true, 0, (String) null, 1));
            linkedHashMap9.put("conversationId", new t.a("conversationId", "BLOB", true, 0, (String) null, 1));
            linkedHashMap9.put("identifier", new t.a("identifier", "TEXT", true, 0, (String) null, 1));
            linkedHashMap9.put("entryType", new t.a("entryType", "TEXT", true, 0, (String) null, 1));
            linkedHashMap9.put("transcriptedTimestamp", new t.a("transcriptedTimestamp", "INTEGER", false, 0, (String) null, 1));
            linkedHashMap9.put("timestamp", new t.a("timestamp", "INTEGER", true, 0, (String) null, 1));
            linkedHashMap9.put("status", new t.a("status", "INTEGER", true, 0, (String) null, 1));
            linkedHashMap9.put("modality", new t.a("modality", "TEXT", false, 0, "NULL", 1));
            linkedHashMap9.put("entryId", new t.a("entryId", "TEXT", true, 1, (String) null, 1));
            linkedHashMap9.put("isDirty", new t.a("isDirty", "INTEGER", true, 0, "true", 1));
            linkedHashMap9.put("errorMessage", new t.a("errorMessage", "TEXT", false, 0, (String) null, 1));
            linkedHashMap9.put("errorCode", new t.a("errorCode", "INTEGER", false, 0, (String) null, 1));
            LinkedHashSet linkedHashSet10 = new LinkedHashSet();
            linkedHashSet10.add(new t.c("DatabaseConversation", "CASCADE", "CASCADE", CollectionsKt.listOf("conversationId"), CollectionsKt.listOf("identifier")));
            LinkedHashSet linkedHashSet11 = new LinkedHashSet();
            linkedHashSet11.add(new t.d("index_DatabaseConversationEntry_conversationId_transcriptedTimestamp", true, CollectionsKt.listOf(new String[]{"conversationId", "transcriptedTimestamp"}), CollectionsKt.listOf(new String[]{"ASC", "ASC"})));
            linkedHashSet11.add(new t.d("index_DatabaseConversationEntry_conversationId_identifier", true, CollectionsKt.listOf(new String[]{"conversationId", "identifier"}), CollectionsKt.listOf(new String[]{"ASC", "ASC"})));
            linkedHashSet11.add(new t.d("index_DatabaseConversationEntry_identifier", true, CollectionsKt.listOf("identifier"), CollectionsKt.listOf("ASC")));
            t tVar9 = new t("DatabaseConversationEntry", linkedHashMap9, linkedHashSet10, linkedHashSet11);
            t tVarA9 = bVar.a(connection, "DatabaseConversationEntry");
            if (!tVar9.equals(tVarA9)) {
                return new m0.a(false, "DatabaseConversationEntry(com.salesforce.android.smi.database.room.model.DatabaseConversationEntry).\n Expected:\n" + tVar9 + "\n Found:\n" + tVarA9);
            }
            LinkedHashMap linkedHashMap10 = new LinkedHashMap();
            linkedHashMap10.put("entryId", new t.a("entryId", "TEXT", true, 1, (String) null, 1));
            linkedHashMap10.put("messageType", new t.a("messageType", "TEXT", true, 0, (String) null, 1));
            linkedHashMap10.put("formatType", new t.a("formatType", "TEXT", true, 0, (String) null, 1));
            linkedHashMap10.put("text", new t.a("text", "TEXT", false, 0, (String) null, 1));
            linkedHashMap10.put("inReplyToMessageId", new t.a("inReplyToMessageId", "TEXT", false, 0, (String) null, 1));
            linkedHashMap10.put("messageReason", new t.a("messageReason", "TEXT", false, 0, (String) null, 1));
            linkedHashMap10.put("identifier", new t.a("identifier", "TEXT", true, 0, "'-1'", 1));
            linkedHashMap10.put("wasRevised", new t.a("wasRevised", "INTEGER", false, 0, "NULL", 1));
            LinkedHashSet linkedHashSet12 = new LinkedHashSet();
            linkedHashSet12.add(new t.c("DatabaseConversationEntry", "CASCADE", "CASCADE", CollectionsKt.listOf("entryId"), CollectionsKt.listOf("entryId")));
            LinkedHashSet linkedHashSet13 = new LinkedHashSet();
            linkedHashSet13.add(new t.d("index_DatabaseMessage_entryId_inReplyToMessageId", true, CollectionsKt.listOf(new String[]{"entryId", "inReplyToMessageId"}), CollectionsKt.listOf(new String[]{"ASC", "ASC"})));
            t tVar10 = new t("DatabaseMessage", linkedHashMap10, linkedHashSet12, linkedHashSet13);
            t tVarA10 = bVar.a(connection, "DatabaseMessage");
            if (!tVar10.equals(tVarA10)) {
                return new m0.a(false, "DatabaseMessage(com.salesforce.android.smi.database.room.model.entryPayload.message.DatabaseMessage).\n Expected:\n" + tVar10 + "\n Found:\n" + tVarA10);
            }
            LinkedHashMap linkedHashMap11 = new LinkedHashMap();
            linkedHashMap11.put("entryId", new t.a("entryId", "TEXT", true, 0, (String) null, 1));
            linkedHashMap11.put("operation", new t.a("operation", "TEXT", true, 0, (String) null, 1));
            linkedHashMap11.put("displayName", new t.a("displayName", "TEXT", true, 0, (String) null, 1));
            linkedHashMap11.put("supportedModalities", new t.a("supportedModalities", "TEXT", false, 0, "NULL", 1));
            linkedHashMap11.put("unitId", new t.a("unitId", "INTEGER", true, 1, (String) null, 1));
            LinkedHashSet linkedHashSet14 = new LinkedHashSet();
            linkedHashSet14.add(new t.c("DatabaseConversationEntry", "CASCADE", "CASCADE", CollectionsKt.listOf("entryId"), CollectionsKt.listOf("entryId")));
            LinkedHashSet linkedHashSet15 = new LinkedHashSet();
            linkedHashSet15.add(new t.d("index_DatabaseEntries_entryId", false, CollectionsKt.listOf("entryId"), CollectionsKt.listOf("ASC")));
            t tVar11 = new t("DatabaseEntries", linkedHashMap11, linkedHashSet14, linkedHashSet15);
            t tVarA11 = bVar.a(connection, "DatabaseEntries");
            if (!tVar11.equals(tVarA11)) {
                return new m0.a(false, "DatabaseEntries(com.salesforce.android.smi.database.room.model.entryPayload.event.DatabaseEntries).\n Expected:\n" + tVar11 + "\n Found:\n" + tVarA11);
            }
            LinkedHashMap linkedHashMap12 = new LinkedHashMap();
            linkedHashMap12.put("id", new t.a("id", "TEXT", true, 1, (String) null, 1));
            linkedHashMap12.put("recordId", new t.a("recordId", "TEXT", true, 0, (String) null, 1));
            linkedHashMap12.put("failureType", new t.a("failureType", "TEXT", true, 0, (String) null, 1));
            linkedHashMap12.put("routingType", new t.a("routingType", "TEXT", true, 0, (String) null, 1));
            linkedHashMap12.put("failureReason", new t.a("failureReason", "TEXT", true, 0, "''", 1));
            linkedHashMap12.put("parentEntryId", new t.a("parentEntryId", "TEXT", true, 0, (String) null, 1));
            linkedHashMap12.put("isEWTRequested", new t.a("isEWTRequested", "INTEGER", false, 0, (String) null, 1));
            linkedHashMap12.put("estimatedWaitTimeInSeconds", new t.a("estimatedWaitTimeInSeconds", "INTEGER", false, 0, (String) null, 1));
            LinkedHashSet linkedHashSet16 = new LinkedHashSet();
            linkedHashSet16.add(new t.c("DatabaseConversationEntry", "CASCADE", "CASCADE", CollectionsKt.listOf("parentEntryId"), CollectionsKt.listOf("entryId")));
            LinkedHashSet linkedHashSet17 = new LinkedHashSet();
            linkedHashSet17.add(new t.d("index_DatabaseRoutingResult_parentEntryId", false, CollectionsKt.listOf("parentEntryId"), CollectionsKt.listOf("ASC")));
            t tVar12 = new t("DatabaseRoutingResult", linkedHashMap12, linkedHashSet16, linkedHashSet17);
            t tVarA12 = bVar.a(connection, "DatabaseRoutingResult");
            if (!tVar12.equals(tVarA12)) {
                return new m0.a(false, "DatabaseRoutingResult(com.salesforce.android.smi.database.room.model.entryPayload.event.DatabaseRoutingResult).\n Expected:\n" + tVar12 + "\n Found:\n" + tVarA12);
            }
            LinkedHashMap linkedHashMap13 = new LinkedHashMap();
            linkedHashMap13.put("id", new t.a("id", "TEXT", true, 1, (String) null, 1));
            linkedHashMap13.put("workType", new t.a("workType", "TEXT", true, 0, (String) null, 1));
            linkedHashMap13.put("parentEntryId", new t.a("parentEntryId", "TEXT", true, 0, (String) null, 1));
            LinkedHashSet linkedHashSet18 = new LinkedHashSet();
            linkedHashSet18.add(new t.c("DatabaseConversationEntry", "CASCADE", "CASCADE", CollectionsKt.listOf("parentEntryId"), CollectionsKt.listOf("entryId")));
            LinkedHashSet linkedHashSet19 = new LinkedHashSet();
            linkedHashSet19.add(new t.d("index_DatabaseRoutingWorkResult_parentEntryId", false, CollectionsKt.listOf("parentEntryId"), CollectionsKt.listOf("ASC")));
            t tVar13 = new t("DatabaseRoutingWorkResult", linkedHashMap13, linkedHashSet18, linkedHashSet19);
            t tVarA13 = bVar.a(connection, "DatabaseRoutingWorkResult");
            if (!tVar13.equals(tVarA13)) {
                return new m0.a(false, "DatabaseRoutingWorkResult(com.salesforce.android.smi.database.room.model.entryPayload.event.DatabaseRoutingWorkResult).\n Expected:\n" + tVar13 + "\n Found:\n" + tVarA13);
            }
            LinkedHashMap linkedHashMap14 = new LinkedHashMap();
            linkedHashMap14.put("id", new t.a("id", "TEXT", true, 1, (String) null, 1));
            linkedHashMap14.put("sessionId", new t.a("sessionId", "TEXT", true, 0, (String) null, 1));
            linkedHashMap14.put("channelAddressIdentifier", new t.a("channelAddressIdentifier", "TEXT", true, 0, (String) null, 1));
            linkedHashMap14.put("conversationId", new t.a("conversationId", "BLOB", true, 0, (String) null, 1));
            linkedHashMap14.put("sessionStatus", new t.a("sessionStatus", "TEXT", true, 0, (String) null, 1));
            linkedHashMap14.put("sessionStartTime", new t.a("sessionStartTime", "INTEGER", true, 0, (String) null, 1));
            linkedHashMap14.put("sessionStatusPrev", new t.a("sessionStatusPrev", "TEXT", false, 0, (String) null, 1));
            linkedHashMap14.put("sessionEndTime", new t.a("sessionEndTime", "INTEGER", false, 0, (String) null, 1));
            linkedHashMap14.put("sessionEndedByRole", new t.a("sessionEndedByRole", "TEXT", false, 0, (String) null, 1));
            linkedHashMap14.put("parentEntryId", new t.a("parentEntryId", "TEXT", true, 0, (String) null, 1));
            LinkedHashSet linkedHashSet20 = new LinkedHashSet();
            linkedHashSet20.add(new t.c("DatabaseConversationEntry", "CASCADE", "CASCADE", CollectionsKt.listOf("parentEntryId"), CollectionsKt.listOf("entryId")));
            LinkedHashSet linkedHashSet21 = new LinkedHashSet();
            linkedHashSet21.add(new t.d("index_DatabaseSessionStatusChanged_parentEntryId", false, CollectionsKt.listOf("parentEntryId"), CollectionsKt.listOf("ASC")));
            t tVar14 = new t("DatabaseSessionStatusChanged", linkedHashMap14, linkedHashSet20, linkedHashSet21);
            t tVarA14 = bVar.a(connection, "DatabaseSessionStatusChanged");
            if (!tVar14.equals(tVarA14)) {
                return new m0.a(false, "DatabaseSessionStatusChanged(com.salesforce.android.smi.database.room.model.entryPayload.event.DatabaseSessionStatusChanged).\n Expected:\n" + tVar14 + "\n Found:\n" + tVarA14);
            }
            LinkedHashMap linkedHashMap15 = new LinkedHashMap();
            linkedHashMap15.put("optionId", new t.a("optionId", "TEXT", true, 1, (String) null, 1));
            linkedHashMap15.put("title", new t.a("title", "TEXT", false, 0, (String) null, 1));
            linkedHashMap15.put(EADetailsManagerImpl.TYPE, new t.a(EADetailsManagerImpl.TYPE, "TEXT", true, 0, (String) null, 1));
            linkedHashMap15.put("sortId", new t.a("sortId", "INTEGER", true, 0, (String) null, 1));
            linkedHashMap15.put("optionValue", new t.a("optionValue", "TEXT", false, 0, "NULL", 1));
            linkedHashMap15.put("experienceTypeValue", new t.a("experienceTypeValue", "TEXT", false, 0, (String) null, 1));
            linkedHashMap15.put("parentId", new t.a("parentId", "TEXT", true, 2, (String) null, 1));
            t tVar15 = new t("DatabaseOptionItem", linkedHashMap15, new LinkedHashSet(), new LinkedHashSet());
            t tVarA15 = bVar.a(connection, "DatabaseOptionItem");
            if (!tVar15.equals(tVarA15)) {
                return new m0.a(false, "DatabaseOptionItem(com.salesforce.android.smi.database.room.model.entryPayload.message.component.DatabaseOptionItem).\n Expected:\n" + tVar15 + "\n Found:\n" + tVarA15);
            }
            LinkedHashMap linkedHashMap16 = new LinkedHashMap();
            linkedHashMap16.put("entryId", new t.a("entryId", "TEXT", true, 1, (String) null, 1));
            linkedHashMap16.put("optionId", new t.a("optionId", "TEXT", true, 2, (String) null, 1));
            LinkedHashSet linkedHashSet22 = new LinkedHashSet();
            LinkedHashSet linkedHashSet23 = new LinkedHashSet();
            linkedHashSet23.add(new t.d("index_DatabaseOptionItemCrossRef_optionId", false, CollectionsKt.listOf("optionId"), CollectionsKt.listOf("ASC")));
            t tVar16 = new t("DatabaseOptionItemCrossRef", linkedHashMap16, linkedHashSet22, linkedHashSet23);
            t tVarA16 = bVar.a(connection, "DatabaseOptionItemCrossRef");
            if (!tVar16.equals(tVarA16)) {
                return new m0.a(false, "DatabaseOptionItemCrossRef(com.salesforce.android.smi.database.room.model.crossReference.DatabaseOptionItemCrossRef).\n Expected:\n" + tVar16 + "\n Found:\n" + tVarA16);
            }
            LinkedHashMap linkedHashMap17 = new LinkedHashMap();
            linkedHashMap17.put("id", new t.a("id", "TEXT", true, 1, (String) null, 1));
            linkedHashMap17.put("name", new t.a("name", "TEXT", true, 0, (String) null, 1));
            linkedHashMap17.put("mimeType", new t.a("mimeType", "TEXT", true, 0, (String) null, 1));
            linkedHashMap17.put(ItineraryHybridActivity.URL_PARAM, new t.a(ItineraryHybridActivity.URL_PARAM, "TEXT", false, 0, (String) null, 1));
            linkedHashMap17.put("parentEntryId", new t.a("parentEntryId", "TEXT", true, 2, (String) null, 1));
            linkedHashMap17.put("resultType", new t.a("resultType", "TEXT", false, 0, (String) null, 1));
            linkedHashMap17.put("referenceId", new t.a("referenceId", "TEXT", false, 0, (String) null, 1));
            linkedHashMap17.put("errorMessage", new t.a("errorMessage", "TEXT", false, 0, (String) null, 1));
            linkedHashMap17.put("errorType", new t.a("errorType", "TEXT", false, 0, (String) null, 1));
            LinkedHashSet linkedHashSet24 = new LinkedHashSet();
            linkedHashSet24.add(new t.c("DatabaseMessage", "CASCADE", "CASCADE", CollectionsKt.listOf("parentEntryId"), CollectionsKt.listOf("entryId")));
            LinkedHashSet linkedHashSet25 = new LinkedHashSet();
            linkedHashSet25.add(new t.d("index_DatabaseAttachment_parentEntryId", false, CollectionsKt.listOf("parentEntryId"), CollectionsKt.listOf("ASC")));
            t tVar17 = new t("DatabaseAttachment", linkedHashMap17, linkedHashSet24, linkedHashSet25);
            t tVarA17 = bVar.a(connection, "DatabaseAttachment");
            if (!tVar17.equals(tVarA17)) {
                return new m0.a(false, "DatabaseAttachment(com.salesforce.android.smi.database.room.model.entryPayload.message.component.DatabaseAttachment).\n Expected:\n" + tVar17 + "\n Found:\n" + tVarA17);
            }
            LinkedHashMap linkedHashMap18 = new LinkedHashMap();
            linkedHashMap18.put("imageId", new t.a("imageId", "TEXT", true, 1, (String) null, 1));
            linkedHashMap18.put("title", new t.a("title", "TEXT", true, 0, (String) null, 1));
            linkedHashMap18.put(ItineraryHybridActivity.URL_PARAM, new t.a(ItineraryHybridActivity.URL_PARAM, "TEXT", true, 0, (String) null, 1));
            linkedHashMap18.put("assetUrl", new t.a("assetUrl", "TEXT", true, 0, (String) null, 1));
            linkedHashMap18.put("mimeType", new t.a("mimeType", "TEXT", true, 0, (String) null, 1));
            linkedHashMap18.put(OTUXParamsKeys.OT_UX_DESCRIPTION, new t.a(OTUXParamsKeys.OT_UX_DESCRIPTION, "TEXT", false, 0, (String) null, 1));
            linkedHashMap18.put("name", new t.a("name", "TEXT", true, 0, (String) null, 1));
            linkedHashMap18.put("parentEntryId", new t.a("parentEntryId", "TEXT", true, 0, (String) null, 1));
            LinkedHashSet linkedHashSet26 = new LinkedHashSet();
            linkedHashSet26.add(new t.c("DatabaseMessage", "CASCADE", "CASCADE", CollectionsKt.listOf("parentEntryId"), CollectionsKt.listOf("entryId")));
            LinkedHashSet linkedHashSet27 = new LinkedHashSet();
            linkedHashSet27.add(new t.d("index_DatabaseRichLink_parentEntryId", false, CollectionsKt.listOf("parentEntryId"), CollectionsKt.listOf("ASC")));
            linkedHashSet27.add(new t.d("index_DatabaseRichLink_parentEntryId_imageId", true, CollectionsKt.listOf(new String[]{"parentEntryId", "imageId"}), CollectionsKt.listOf(new String[]{"ASC", "ASC"})));
            t tVar18 = new t("DatabaseRichLink", linkedHashMap18, linkedHashSet26, linkedHashSet27);
            t tVarA18 = bVar.a(connection, "DatabaseRichLink");
            if (!tVar18.equals(tVarA18)) {
                return new m0.a(false, "DatabaseRichLink(com.salesforce.android.smi.database.room.model.entryPayload.message.component.DatabaseRichLink).\n Expected:\n" + tVar18 + "\n Found:\n" + tVarA18);
            }
            LinkedHashMap linkedHashMap19 = new LinkedHashMap();
            linkedHashMap19.put("id", new t.a("id", "TEXT", true, 1, (String) null, 1));
            linkedHashMap19.put("title", new t.a("title", "TEXT", true, 0, (String) null, 1));
            linkedHashMap19.put(ItineraryHybridActivity.URL_PARAM, new t.a(ItineraryHybridActivity.URL_PARAM, "TEXT", false, 0, (String) null, 1));
            linkedHashMap19.put("queryParams", new t.a("queryParams", "TEXT", true, 0, (String) null, 1));
            linkedHashMap19.put("pathParams", new t.a("pathParams", "TEXT", true, 0, (String) null, 1));
            linkedHashMap19.put("parentEntryId", new t.a("parentEntryId", "TEXT", true, 0, (String) null, 1));
            linkedHashMap19.put("formattedUrl", new t.a("formattedUrl", "TEXT", false, 0, (String) null, 1));
            LinkedHashSet linkedHashSet28 = new LinkedHashSet();
            linkedHashSet28.add(new t.c("DatabaseMessage", "CASCADE", "CASCADE", CollectionsKt.listOf("parentEntryId"), CollectionsKt.listOf("entryId")));
            LinkedHashSet linkedHashSet29 = new LinkedHashSet();
            linkedHashSet29.add(new t.d("index_DatabaseWebView_parentEntryId", false, CollectionsKt.listOf("parentEntryId"), CollectionsKt.listOf("ASC")));
            linkedHashSet29.add(new t.d("index_DatabaseWebView_parentEntryId_id", true, CollectionsKt.listOf(new String[]{"parentEntryId", "id"}), CollectionsKt.listOf(new String[]{"ASC", "ASC"})));
            t tVar19 = new t("DatabaseWebView", linkedHashMap19, linkedHashSet28, linkedHashSet29);
            t tVarA19 = bVar.a(connection, "DatabaseWebView");
            if (!tVar19.equals(tVarA19)) {
                return new m0.a(false, "DatabaseWebView(com.salesforce.android.smi.database.room.model.entryPayload.message.component.DatabaseWebView).\n Expected:\n" + tVar19 + "\n Found:\n" + tVarA19);
            }
            LinkedHashMap linkedHashMap20 = new LinkedHashMap();
            linkedHashMap20.put("name", new t.a("name", "TEXT", true, 1, (String) null, 1));
            linkedHashMap20.put("order", new t.a("order", "INTEGER", true, 0, (String) null, 1));
            linkedHashMap20.put(EADetailsManagerImpl.TYPE, new t.a(EADetailsManagerImpl.TYPE, "TEXT", true, 0, (String) null, 1));
            linkedHashMap20.put("required", new t.a("required", "INTEGER", true, 0, (String) null, 1));
            linkedHashMap20.put("maxLength", new t.a("maxLength", "INTEGER", true, 0, (String) null, 1));
            linkedHashMap20.put("userInput", new t.a("userInput", "TEXT", true, 0, (String) null, 1));
            linkedHashMap20.put("errorType", new t.a("errorType", "TEXT", true, 0, (String) null, 1));
            linkedHashMap20.put("isHidden", new t.a("isHidden", "INTEGER", true, 0, "false", 1));
            linkedHashMap20.put("conversationId", new t.a("conversationId", "BLOB", true, 2, (String) null, 1));
            linkedHashMap20.put("choiceListId", new t.a("choiceListId", "TEXT", false, 0, (String) null, 1));
            linkedHashMap20.put("display", new t.a("display", "TEXT", true, 0, (String) null, 1));
            LinkedHashSet linkedHashSet30 = new LinkedHashSet();
            LinkedHashSet linkedHashSet31 = new LinkedHashSet();
            linkedHashSet31.add(new t.d("index_DatabasePreChatField_conversationId", false, CollectionsKt.listOf("conversationId"), CollectionsKt.listOf("ASC")));
            linkedHashSet31.add(new t.d("index_DatabasePreChatField_name_conversationId_choiceListId", true, CollectionsKt.listOf(new String[]{"name", "conversationId", "choiceListId"}), CollectionsKt.listOf(new String[]{"ASC", "ASC", "ASC"})));
            t tVar20 = new t("DatabasePreChatField", linkedHashMap20, linkedHashSet30, linkedHashSet31);
            t tVarA20 = bVar.a(connection, "DatabasePreChatField");
            if (!tVar20.equals(tVarA20)) {
                return new m0.a(false, "DatabasePreChatField(com.salesforce.android.smi.database.room.model.prechat.DatabasePreChatField).\n Expected:\n" + tVar20 + "\n Found:\n" + tVarA20);
            }
            LinkedHashMap linkedHashMap21 = new LinkedHashMap();
            linkedHashMap21.put("order", new t.a("order", "INTEGER", true, 0, (String) null, 1));
            linkedHashMap21.put("choiceListValueName", new t.a("choiceListValueName", "TEXT", true, 0, (String) null, 1));
            linkedHashMap21.put("choiceListValueId", new t.a("choiceListValueId", "TEXT", true, 2, (String) null, 1));
            linkedHashMap21.put("isDefaultValue", new t.a("isDefaultValue", "INTEGER", true, 0, (String) null, 1));
            linkedHashMap21.put("label", new t.a("label", "TEXT", true, 0, (String) null, 1));
            linkedHashMap21.put("choiceListId", new t.a("choiceListId", "TEXT", true, 0, (String) null, 1));
            linkedHashMap21.put("conversationId", new t.a("conversationId", "BLOB", true, 1, (String) null, 1));
            LinkedHashSet linkedHashSet32 = new LinkedHashSet();
            linkedHashSet32.add(new t.c("DatabaseChoiceListCrossRef", "CASCADE", "CASCADE", CollectionsKt.listOf(new String[]{"choiceListId", "conversationId"}), CollectionsKt.listOf(new String[]{"choiceListId", "conversationId"})));
            LinkedHashSet linkedHashSet33 = new LinkedHashSet();
            linkedHashSet33.add(new t.d("index_DatabaseChoiceListValue_choiceListId_conversationId", false, CollectionsKt.listOf(new String[]{"choiceListId", "conversationId"}), CollectionsKt.listOf(new String[]{"ASC", "ASC"})));
            t tVar21 = new t("DatabaseChoiceListValue", linkedHashMap21, linkedHashSet32, linkedHashSet33);
            t tVarA21 = bVar.a(connection, "DatabaseChoiceListValue");
            if (!tVar21.equals(tVarA21)) {
                return new m0.a(false, "DatabaseChoiceListValue(com.salesforce.android.smi.database.room.model.prechat.choicelist.DatabaseChoiceListValue).\n Expected:\n" + tVar21 + "\n Found:\n" + tVarA21);
            }
            LinkedHashMap linkedHashMap22 = new LinkedHashMap();
            linkedHashMap22.put("name", new t.a("name", "TEXT", true, 0, (String) null, 1));
            linkedHashMap22.put("choiceListId", new t.a("choiceListId", "TEXT", true, 1, (String) null, 1));
            linkedHashMap22.put("conversationId", new t.a("conversationId", "BLOB", true, 2, (String) null, 1));
            LinkedHashSet linkedHashSet34 = new LinkedHashSet();
            linkedHashSet34.add(new t.c("DatabasePreChatField", "CASCADE", "CASCADE", CollectionsKt.listOf(new String[]{"name", "conversationId", "choiceListId"}), CollectionsKt.listOf(new String[]{"name", "conversationId", "choiceListId"})));
            LinkedHashSet linkedHashSet35 = new LinkedHashSet();
            linkedHashSet35.add(new t.d("index_DatabaseChoiceListCrossRef_conversationId", false, CollectionsKt.listOf("conversationId"), CollectionsKt.listOf("ASC")));
            linkedHashSet35.add(new t.d("index_DatabaseChoiceListCrossRef_name_conversationId_choiceListId", true, CollectionsKt.listOf(new String[]{"name", "conversationId", "choiceListId"}), CollectionsKt.listOf(new String[]{"ASC", "ASC", "ASC"})));
            t tVar22 = new t("DatabaseChoiceListCrossRef", linkedHashMap22, linkedHashSet34, linkedHashSet35);
            t tVarA22 = bVar.a(connection, "DatabaseChoiceListCrossRef");
            if (!tVar22.equals(tVarA22)) {
                return new m0.a(false, "DatabaseChoiceListCrossRef(com.salesforce.android.smi.database.room.model.crossReference.DatabaseChoiceListCrossRef).\n Expected:\n" + tVar22 + "\n Found:\n" + tVarA22);
            }
            LinkedHashMap linkedHashMap23 = new LinkedHashMap();
            linkedHashMap23.put("parentEntryId", new t.a("parentEntryId", "TEXT", true, 1, (String) null, 1));
            linkedHashMap23.put("message", new t.a("message", "TEXT", true, 0, (String) null, 1));
            linkedHashMap23.put("values", new t.a("values", "TEXT", true, 0, (String) null, 1));
            LinkedHashSet linkedHashSet36 = new LinkedHashSet();
            linkedHashSet36.add(new t.c("DatabaseMessage", "CASCADE", "CASCADE", CollectionsKt.listOf("parentEntryId"), CollectionsKt.listOf("entryId")));
            LinkedHashSet linkedHashSet37 = new LinkedHashSet();
            linkedHashSet37.add(new t.d("index_DatabaseExperienceType_parentEntryId", false, CollectionsKt.listOf("parentEntryId"), CollectionsKt.listOf("ASC")));
            t tVar23 = new t("DatabaseExperienceType", linkedHashMap23, linkedHashSet36, linkedHashSet37);
            t tVarA23 = bVar.a(connection, "DatabaseExperienceType");
            if (!tVar23.equals(tVarA23)) {
                return new m0.a(false, "DatabaseExperienceType(com.salesforce.android.smi.database.room.model.entryPayload.message.component.experienceType.DatabaseExperienceType).\n Expected:\n" + tVar23 + "\n Found:\n" + tVarA23);
            }
            LinkedHashMap linkedHashMap24 = new LinkedHashMap();
            linkedHashMap24.put("id", new t.a("id", "TEXT", true, 1, (String) null, 1));
            linkedHashMap24.put("parentEntryId", new t.a("parentEntryId", "TEXT", true, 0, (String) null, 1));
            linkedHashMap24.put("message", new t.a("message", "TEXT", false, 0, (String) null, 1));
            linkedHashMap24.put("targetType", new t.a("targetType", "TEXT", true, 0, (String) null, 1));
            linkedHashMap24.put("targetProperty", new t.a("targetProperty", "TEXT", false, 0, (String) null, 1));
            linkedHashMap24.put("sourceType", new t.a("sourceType", "TEXT", true, 0, "''", 1));
            linkedHashMap24.put("sourceProperty", new t.a("sourceProperty", "TEXT", false, 0, (String) null, 1));
            linkedHashMap24.put("optionType", new t.a("optionType", "TEXT", false, 0, (String) null, 1));
            LinkedHashSet linkedHashSet38 = new LinkedHashSet();
            linkedHashSet38.add(new t.c("DatabaseMessage", "CASCADE", "CASCADE", CollectionsKt.listOf("parentEntryId"), CollectionsKt.listOf("entryId")));
            LinkedHashSet linkedHashSet39 = new LinkedHashSet();
            linkedHashSet39.add(new t.d("index_DatabaseExperienceTypeChoices_parentEntryId", false, CollectionsKt.listOf("parentEntryId"), CollectionsKt.listOf("ASC")));
            t tVar24 = new t("DatabaseExperienceTypeChoices", linkedHashMap24, linkedHashSet38, linkedHashSet39);
            t tVarA24 = bVar.a(connection, "DatabaseExperienceTypeChoices");
            if (!tVar24.equals(tVarA24)) {
                return new m0.a(false, "DatabaseExperienceTypeChoices(com.salesforce.android.smi.database.room.model.entryPayload.message.component.experienceType.DatabaseExperienceTypeChoices).\n Expected:\n" + tVar24 + "\n Found:\n" + tVarA24);
            }
            LinkedHashMap linkedHashMap25 = new LinkedHashMap();
            linkedHashMap25.put("id", new t.a("id", "TEXT", true, 1, (String) null, 1));
            linkedHashMap25.put("parentEntryId", new t.a("parentEntryId", "TEXT", true, 0, (String) null, 1));
            linkedHashMap25.put("responseType", new t.a("responseType", "TEXT", true, 0, (String) null, 1));
            linkedHashMap25.put("selectedValues", new t.a("selectedValues", "TEXT", true, 0, (String) null, 1));
            LinkedHashSet linkedHashSet40 = new LinkedHashSet();
            linkedHashSet40.add(new t.c("DatabaseMessage", "CASCADE", "NO ACTION", CollectionsKt.listOf("parentEntryId"), CollectionsKt.listOf("entryId")));
            LinkedHashSet linkedHashSet41 = new LinkedHashSet();
            linkedHashSet41.add(new t.d("index_DatabaseExperienceTypeResponse_parentEntryId", false, CollectionsKt.listOf("parentEntryId"), CollectionsKt.listOf("ASC")));
            t tVar25 = new t("DatabaseExperienceTypeResponse", linkedHashMap25, linkedHashSet40, linkedHashSet41);
            t tVarA25 = bVar.a(connection, "DatabaseExperienceTypeResponse");
            if (!tVar25.equals(tVarA25)) {
                return new m0.a(false, "DatabaseExperienceTypeResponse(com.salesforce.android.smi.database.room.model.entryPayload.message.component.experienceType.DatabaseExperienceTypeResponse).\n Expected:\n" + tVar25 + "\n Found:\n" + tVarA25);
            }
            LinkedHashMap linkedHashMap26 = new LinkedHashMap();
            linkedHashMap26.put("id", new t.a("id", "TEXT", true, 1, (String) null, 1));
            linkedHashMap26.put("parentEntryId", new t.a("parentEntryId", "TEXT", true, 0, (String) null, 1));
            LinkedHashSet linkedHashSet42 = new LinkedHashSet();
            linkedHashSet42.add(new t.c("DatabaseConversationEntry", "CASCADE", "CASCADE", CollectionsKt.listOf("parentEntryId"), CollectionsKt.listOf("entryId")));
            LinkedHashSet linkedHashSet43 = new LinkedHashSet();
            linkedHashSet43.add(new t.d("index_DatabaseUnknownEntry_parentEntryId", false, CollectionsKt.listOf("parentEntryId"), CollectionsKt.listOf("ASC")));
            t tVar26 = new t("DatabaseUnknownEntry", linkedHashMap26, linkedHashSet42, linkedHashSet43);
            t tVarA26 = bVar.a(connection, "DatabaseUnknownEntry");
            if (!tVar26.equals(tVarA26)) {
                return new m0.a(false, "DatabaseUnknownEntry(com.salesforce.android.smi.database.room.model.entryPayload.event.DatabaseUnknownEntry).\n Expected:\n" + tVar26 + "\n Found:\n" + tVarA26);
            }
            LinkedHashMap linkedHashMap27 = new LinkedHashMap();
            linkedHashMap27.put("parentEntryId", new t.a("parentEntryId", "TEXT", true, 1, (String) null, 1));
            linkedHashMap27.put("formTitle", new t.a("formTitle", "TEXT", true, 0, (String) null, 1));
            linkedHashMap27.put("message", new t.a("message", "TEXT", true, 0, (String) null, 1));
            linkedHashMap27.put("inputs", new t.a("inputs", "TEXT", false, 0, (String) null, 1));
            linkedHashMap27.put("confirmMessage", new t.a("confirmMessage", "TEXT", false, 0, (String) null, 1));
            linkedHashMap27.put(EADetailsManagerImpl.TYPE, new t.a(EADetailsManagerImpl.TYPE, "TEXT", false, 0, (String) null, 1));
            LinkedHashSet linkedHashSet44 = new LinkedHashSet();
            linkedHashSet44.add(new t.c("DatabaseMessage", "CASCADE", "CASCADE", CollectionsKt.listOf("parentEntryId"), CollectionsKt.listOf("entryId")));
            t tVar27 = new t("DatabaseFormInputs", linkedHashMap27, linkedHashSet44, new LinkedHashSet());
            t tVarA27 = bVar.a(connection, "DatabaseFormInputs");
            if (!tVar27.equals(tVarA27)) {
                return new m0.a(false, "DatabaseFormInputs(com.salesforce.android.smi.database.room.model.entryPayload.message.component.form.input.DatabaseFormInputs).\n Expected:\n" + tVar27 + "\n Found:\n" + tVarA27);
            }
            LinkedHashMap linkedHashMap28 = new LinkedHashMap();
            linkedHashMap28.put("parentEntryId", new t.a("parentEntryId", "TEXT", true, 0, (String) null, 1));
            linkedHashMap28.put("nextSectionInputId", new t.a("nextSectionInputId", "TEXT", false, 0, (String) null, 1));
            linkedHashMap28.put("submitForm", new t.a("submitForm", "INTEGER", false, 0, (String) null, 1));
            linkedHashMap28.put("sectionType", new t.a("sectionType", "TEXT", true, 0, (String) null, 1));
            linkedHashMap28.put("id", new t.a("id", "INTEGER", true, 1, (String) null, 1));
            LinkedHashSet linkedHashSet45 = new LinkedHashSet();
            linkedHashSet45.add(new t.c("DatabaseMessage", "CASCADE", "CASCADE", CollectionsKt.listOf("parentEntryId"), CollectionsKt.listOf("entryId")));
            LinkedHashSet linkedHashSet46 = new LinkedHashSet();
            linkedHashSet46.add(new t.d("index_DatabaseSingleInputSection_parentEntryId", false, CollectionsKt.listOf("parentEntryId"), CollectionsKt.listOf("ASC")));
            t tVar28 = new t("DatabaseSingleInputSection", linkedHashMap28, linkedHashSet45, linkedHashSet46);
            t tVarA28 = bVar.a(connection, "DatabaseSingleInputSection");
            if (!tVar28.equals(tVarA28)) {
                return new m0.a(false, "DatabaseSingleInputSection(com.salesforce.android.smi.database.room.model.entryPayload.message.component.form.input.DatabaseSingleInputSection).\n Expected:\n" + tVar28 + "\n Found:\n" + tVarA28);
            }
            LinkedHashMap linkedHashMap29 = new LinkedHashMap();
            linkedHashMap29.put("parentSectionId", new t.a("parentSectionId", "INTEGER", true, 2, (String) null, 1));
            linkedHashMap29.put("id", new t.a("id", "TEXT", true, 1, (String) null, 1));
            linkedHashMap29.put("label", new t.a("label", "TEXT", true, 0, (String) null, 1));
            linkedHashMap29.put("hintText", new t.a("hintText", "TEXT", false, 0, (String) null, 1));
            linkedHashMap29.put("required", new t.a("required", "INTEGER", false, 0, (String) null, 1));
            linkedHashMap29.put("multipleSelection", new t.a("multipleSelection", "INTEGER", true, 0, (String) null, 1));
            linkedHashMap29.put("selectedOptionIndex", new t.a("selectedOptionIndex", "INTEGER", false, 0, (String) null, 1));
            linkedHashMap29.put("inputType", new t.a("inputType", "TEXT", true, 0, (String) null, 1));
            LinkedHashSet linkedHashSet47 = new LinkedHashSet();
            linkedHashSet47.add(new t.c("DatabaseSingleInputSection", "CASCADE", "CASCADE", CollectionsKt.listOf("parentSectionId"), CollectionsKt.listOf("id")));
            LinkedHashSet linkedHashSet48 = new LinkedHashSet();
            linkedHashSet48.add(new t.d("index_DatabaseSelectInput_parentSectionId", true, CollectionsKt.listOf("parentSectionId"), CollectionsKt.listOf("ASC")));
            t tVar29 = new t("DatabaseSelectInput", linkedHashMap29, linkedHashSet47, linkedHashSet48);
            t tVarA29 = bVar.a(connection, "DatabaseSelectInput");
            if (!tVar29.equals(tVarA29)) {
                return new m0.a(false, "DatabaseSelectInput(com.salesforce.android.smi.database.room.model.entryPayload.message.component.form.input.DatabaseInput.DatabaseSelectInput).\n Expected:\n" + tVar29 + "\n Found:\n" + tVarA29);
            }
            LinkedHashMap linkedHashMap30 = new LinkedHashMap();
            linkedHashMap30.put("parentSectionId", new t.a("parentSectionId", "INTEGER", true, 2, (String) null, 1));
            linkedHashMap30.put("id", new t.a("id", "TEXT", true, 1, (String) null, 1));
            linkedHashMap30.put("label", new t.a("label", "TEXT", true, 0, (String) null, 1));
            linkedHashMap30.put("hintText", new t.a("hintText", "TEXT", false, 0, (String) null, 1));
            linkedHashMap30.put("required", new t.a("required", "INTEGER", false, 0, (String) null, 1));
            linkedHashMap30.put("dateFormat", new t.a("dateFormat", "TEXT", false, 0, (String) null, 1));
            linkedHashMap30.put("startDate", new t.a("startDate", "TEXT", false, 0, (String) null, 1));
            linkedHashMap30.put("minimumDate", new t.a("minimumDate", "TEXT", false, 0, (String) null, 1));
            linkedHashMap30.put("maximumDate", new t.a("maximumDate", "TEXT", false, 0, (String) null, 1));
            linkedHashMap30.put("inputType", new t.a("inputType", "TEXT", true, 0, (String) null, 1));
            LinkedHashSet linkedHashSet49 = new LinkedHashSet();
            linkedHashSet49.add(new t.c("DatabaseSingleInputSection", "CASCADE", "CASCADE", CollectionsKt.listOf("parentSectionId"), CollectionsKt.listOf("id")));
            LinkedHashSet linkedHashSet50 = new LinkedHashSet();
            linkedHashSet50.add(new t.d("index_DatabaseDatePickerInput_parentSectionId", false, CollectionsKt.listOf("parentSectionId"), CollectionsKt.listOf("ASC")));
            t tVar30 = new t("DatabaseDatePickerInput", linkedHashMap30, linkedHashSet49, linkedHashSet50);
            t tVarA30 = bVar.a(connection, "DatabaseDatePickerInput");
            if (!tVar30.equals(tVarA30)) {
                return new m0.a(false, "DatabaseDatePickerInput(com.salesforce.android.smi.database.room.model.entryPayload.message.component.form.input.DatabaseInput.DatabaseDatePickerInput).\n Expected:\n" + tVar30 + "\n Found:\n" + tVarA30);
            }
            LinkedHashMap linkedHashMap31 = new LinkedHashMap();
            linkedHashMap31.put("parentSectionId", new t.a("parentSectionId", "INTEGER", true, 2, (String) null, 1));
            linkedHashMap31.put("id", new t.a("id", "TEXT", true, 1, (String) null, 1));
            linkedHashMap31.put("label", new t.a("label", "TEXT", true, 0, (String) null, 1));
            linkedHashMap31.put("hintText", new t.a("hintText", "TEXT", false, 0, (String) null, 1));
            linkedHashMap31.put("required", new t.a("required", "INTEGER", false, 0, (String) null, 1));
            linkedHashMap31.put("textInputType", new t.a("textInputType", "TEXT", false, 0, (String) null, 1));
            linkedHashMap31.put("placeholder", new t.a("placeholder", "TEXT", false, 0, (String) null, 1));
            linkedHashMap31.put("prefixText", new t.a("prefixText", "TEXT", false, 0, (String) null, 1));
            linkedHashMap31.put("maximumCharacterCount", new t.a("maximumCharacterCount", "INTEGER", false, 0, (String) null, 1));
            linkedHashMap31.put("textContentType", new t.a("textContentType", "TEXT", false, 0, (String) null, 1));
            linkedHashMap31.put("keyboardType", new t.a("keyboardType", "TEXT", false, 0, (String) null, 1));
            linkedHashMap31.put("inputType", new t.a("inputType", "TEXT", true, 0, (String) null, 1));
            LinkedHashSet linkedHashSet51 = new LinkedHashSet();
            linkedHashSet51.add(new t.c("DatabaseSingleInputSection", "CASCADE", "CASCADE", CollectionsKt.listOf("parentSectionId"), CollectionsKt.listOf("id")));
            LinkedHashSet linkedHashSet52 = new LinkedHashSet();
            linkedHashSet52.add(new t.d("index_DatabaseTextInput_parentSectionId", false, CollectionsKt.listOf("parentSectionId"), CollectionsKt.listOf("ASC")));
            t tVar31 = new t("DatabaseTextInput", linkedHashMap31, linkedHashSet51, linkedHashSet52);
            t tVarA31 = bVar.a(connection, "DatabaseTextInput");
            if (!tVar31.equals(tVarA31)) {
                return new m0.a(false, "DatabaseTextInput(com.salesforce.android.smi.database.room.model.entryPayload.message.component.form.input.DatabaseInput.DatabaseTextInput).\n Expected:\n" + tVar31 + "\n Found:\n" + tVarA31);
            }
            LinkedHashMap linkedHashMap32 = new LinkedHashMap();
            linkedHashMap32.put("parentSectionId", new t.a("parentSectionId", "INTEGER", true, 1, (String) null, 1));
            linkedHashMap32.put("parentId", new t.a("parentId", "TEXT", true, 2, (String) null, 1));
            LinkedHashSet linkedHashSet53 = new LinkedHashSet();
            linkedHashSet53.add(new t.c("DatabaseSelectInput", "CASCADE", "CASCADE", CollectionsKt.listOf("parentSectionId"), CollectionsKt.listOf("parentSectionId")));
            LinkedHashSet linkedHashSet54 = new LinkedHashSet();
            linkedHashSet54.add(new t.d("index_DatabaseFormOptionItemCrossRef_parentId", false, CollectionsKt.listOf("parentId"), CollectionsKt.listOf("ASC")));
            t tVar32 = new t("DatabaseFormOptionItemCrossRef", linkedHashMap32, linkedHashSet53, linkedHashSet54);
            t tVarA32 = bVar.a(connection, "DatabaseFormOptionItemCrossRef");
            if (!tVar32.equals(tVarA32)) {
                return new m0.a(false, "DatabaseFormOptionItemCrossRef(com.salesforce.android.smi.database.room.model.crossReference.DatabaseFormOptionItemCrossRef).\n Expected:\n" + tVar32 + "\n Found:\n" + tVarA32);
            }
            LinkedHashMap linkedHashMap33 = new LinkedHashMap();
            linkedHashMap33.put("id", new t.a("id", "INTEGER", true, 1, (String) null, 1));
            linkedHashMap33.put("optionId", new t.a("optionId", "TEXT", true, 2, (String) null, 1));
            LinkedHashSet linkedHashSet55 = new LinkedHashSet();
            linkedHashSet55.add(new t.c("DatabaseInputValue", "CASCADE", "CASCADE", CollectionsKt.listOf("id"), CollectionsKt.listOf("id")));
            LinkedHashSet linkedHashSet56 = new LinkedHashSet();
            linkedHashSet56.add(new t.d("index_DatabaseFormOptionItemSelectionCrossRef_optionId", false, CollectionsKt.listOf("optionId"), CollectionsKt.listOf("ASC")));
            t tVar33 = new t("DatabaseFormOptionItemSelectionCrossRef", linkedHashMap33, linkedHashSet55, linkedHashSet56);
            t tVarA33 = bVar.a(connection, "DatabaseFormOptionItemSelectionCrossRef");
            if (!tVar33.equals(tVarA33)) {
                return new m0.a(false, "DatabaseFormOptionItemSelectionCrossRef(com.salesforce.android.smi.database.room.model.crossReference.DatabaseFormOptionItemSelectionCrossRef).\n Expected:\n" + tVar33 + "\n Found:\n" + tVarA33);
            }
            LinkedHashMap linkedHashMap34 = new LinkedHashMap();
            linkedHashMap34.put("parentEntryId", new t.a("parentEntryId", "TEXT", true, 1, (String) null, 1));
            linkedHashMap34.put("resultType", new t.a("resultType", "TEXT", false, 0, (String) null, 1));
            linkedHashMap34.put("formTitle", new t.a("formTitle", "TEXT", false, 0, (String) null, 1));
            linkedHashMap34.put("inputValues", new t.a("inputValues", "TEXT", false, 0, (String) null, 1));
            LinkedHashSet linkedHashSet57 = new LinkedHashSet();
            linkedHashSet57.add(new t.c("DatabaseMessage", "CASCADE", "CASCADE", CollectionsKt.listOf("parentEntryId"), CollectionsKt.listOf("entryId")));
            t tVar34 = new t("DatabaseFormResponse", linkedHashMap34, linkedHashSet57, new LinkedHashSet());
            t tVarA34 = bVar.a(connection, "DatabaseFormResponse");
            if (!tVar34.equals(tVarA34)) {
                return new m0.a(false, "DatabaseFormResponse(com.salesforce.android.smi.database.room.model.entryPayload.message.component.form.response.DatabaseFormResponse).\n Expected:\n" + tVar34 + "\n Found:\n" + tVarA34);
            }
            LinkedHashMap linkedHashMap35 = new LinkedHashMap();
            linkedHashMap35.put("parentEntryId", new t.a("parentEntryId", "TEXT", true, 1, (String) null, 1));
            linkedHashMap35.put("errorType", new t.a("errorType", "TEXT", true, 0, (String) null, 1));
            linkedHashMap35.put("errorMessage", new t.a("errorMessage", "TEXT", true, 0, (String) null, 1));
            linkedHashMap35.put("errorCode", new t.a("errorCode", "TEXT", false, 0, (String) null, 1));
            LinkedHashSet linkedHashSet58 = new LinkedHashSet();
            linkedHashSet58.add(new t.c("DatabaseFormResponse", "CASCADE", "CASCADE", CollectionsKt.listOf("parentEntryId"), CollectionsKt.listOf("parentEntryId")));
            t tVar35 = new t("DatabaseFormError", linkedHashMap35, linkedHashSet58, new LinkedHashSet());
            t tVarA35 = bVar.a(connection, "DatabaseFormError");
            if (!tVar35.equals(tVarA35)) {
                return new m0.a(false, "DatabaseFormError(com.salesforce.android.smi.database.room.model.entryPayload.message.component.form.response.DatabaseFormError).\n Expected:\n" + tVar35 + "\n Found:\n" + tVarA35);
            }
            LinkedHashMap linkedHashMap36 = new LinkedHashMap();
            linkedHashMap36.put("parentEntryId", new t.a("parentEntryId", "TEXT", true, 1, (String) null, 1));
            linkedHashMap36.put("recordReferenceId", new t.a("recordReferenceId", "TEXT", true, 0, (String) null, 1));
            linkedHashMap36.put("isCreated", new t.a("isCreated", "INTEGER", true, 0, (String) null, 1));
            linkedHashMap36.put("resultMessage", new t.a("resultMessage", "TEXT", false, 0, (String) null, 1));
            LinkedHashSet linkedHashSet59 = new LinkedHashSet();
            linkedHashSet59.add(new t.c("DatabaseFormResponse", "CASCADE", "CASCADE", CollectionsKt.listOf("parentEntryId"), CollectionsKt.listOf("parentEntryId")));
            t tVar36 = new t("DatabaseRecordResult", linkedHashMap36, linkedHashSet59, new LinkedHashSet());
            t tVarA36 = bVar.a(connection, "DatabaseRecordResult");
            if (!tVar36.equals(tVarA36)) {
                return new m0.a(false, "DatabaseRecordResult(com.salesforce.android.smi.database.room.model.entryPayload.message.component.form.response.DatabaseRecordResult).\n Expected:\n" + tVar36 + "\n Found:\n" + tVarA36);
            }
            LinkedHashMap linkedHashMap37 = new LinkedHashMap();
            linkedHashMap37.put("parentEntryId", new t.a("parentEntryId", "TEXT", true, 0, (String) null, 1));
            linkedHashMap37.put("inputValueType", new t.a("inputValueType", "TEXT", true, 0, (String) null, 1));
            linkedHashMap37.put("inputValueId", new t.a("inputValueId", "TEXT", true, 0, (String) null, 1));
            linkedHashMap37.put("inputValueLabel", new t.a("inputValueLabel", "TEXT", false, 0, (String) null, 1));
            linkedHashMap37.put("valueType", new t.a("valueType", "TEXT", false, 0, (String) null, 1));
            linkedHashMap37.put("value", new t.a("value", "TEXT", false, 0, (String) null, 1));
            linkedHashMap37.put("id", new t.a("id", "INTEGER", true, 1, (String) null, 1));
            LinkedHashSet linkedHashSet60 = new LinkedHashSet();
            linkedHashSet60.add(new t.c("DatabaseFormResponse", "CASCADE", "CASCADE", CollectionsKt.listOf("parentEntryId"), CollectionsKt.listOf("parentEntryId")));
            LinkedHashSet linkedHashSet61 = new LinkedHashSet();
            linkedHashSet61.add(new t.d("index_DatabaseInputValue_parentEntryId", false, CollectionsKt.listOf("parentEntryId"), CollectionsKt.listOf("ASC")));
            t tVar37 = new t("DatabaseInputValue", linkedHashMap37, linkedHashSet60, linkedHashSet61);
            t tVarA37 = bVar.a(connection, "DatabaseInputValue");
            if (!tVar37.equals(tVarA37)) {
                return new m0.a(false, "DatabaseInputValue(com.salesforce.android.smi.database.room.model.entryPayload.message.component.form.input.DatabaseInputValue).\n Expected:\n" + tVar37 + "\n Found:\n" + tVarA37);
            }
            LinkedHashMap linkedHashMap38 = new LinkedHashMap();
            linkedHashMap38.put("parentEntryId", new t.a("parentEntryId", "TEXT", true, 1, (String) null, 1));
            LinkedHashSet linkedHashSet62 = new LinkedHashSet();
            linkedHashSet62.add(new t.c("DatabaseMessage", "CASCADE", "CASCADE", CollectionsKt.listOf("parentEntryId"), CollectionsKt.listOf("entryId")));
            t tVar38 = new t("DatabaseCarousel", linkedHashMap38, linkedHashSet62, new LinkedHashSet());
            t tVarA38 = bVar.a(connection, "DatabaseCarousel");
            if (!tVar38.equals(tVarA38)) {
                return new m0.a(false, "DatabaseCarousel(com.salesforce.android.smi.database.room.model.entryPayload.message.component.DatabaseCarousel).\n Expected:\n" + tVar38 + "\n Found:\n" + tVarA38);
            }
            LinkedHashMap linkedHashMap39 = new LinkedHashMap();
            linkedHashMap39.put("parentEntryId", new t.a("parentEntryId", "TEXT", true, 0, (String) null, 1));
            linkedHashMap39.put("title", new t.a("title", "TEXT", true, 0, (String) null, 1));
            linkedHashMap39.put("subTitle", new t.a("subTitle", "TEXT", false, 0, (String) null, 1));
            linkedHashMap39.put("imageId", new t.a("imageId", "TEXT", true, 0, (String) null, 1));
            linkedHashMap39.put("itemId", new t.a("itemId", "INTEGER", true, 1, (String) null, 1));
            LinkedHashSet linkedHashSet63 = new LinkedHashSet();
            linkedHashSet63.add(new t.c("DatabaseCarousel", "CASCADE", "CASCADE", CollectionsKt.listOf("parentEntryId"), CollectionsKt.listOf("parentEntryId")));
            LinkedHashSet linkedHashSet64 = new LinkedHashSet();
            linkedHashSet64.add(new t.d("index_DatabaseItemWithInteractions_parentEntryId", false, CollectionsKt.listOf("parentEntryId"), CollectionsKt.listOf("ASC")));
            t tVar39 = new t("DatabaseItemWithInteractions", linkedHashMap39, linkedHashSet63, linkedHashSet64);
            t tVarA39 = bVar.a(connection, "DatabaseItemWithInteractions");
            if (!tVar39.equals(tVarA39)) {
                return new m0.a(false, "DatabaseItemWithInteractions(com.salesforce.android.smi.database.room.model.entryPayload.message.component.DatabaseItemWithInteractions).\n Expected:\n" + tVar39 + "\n Found:\n" + tVarA39);
            }
            LinkedHashMap linkedHashMap40 = new LinkedHashMap();
            linkedHashMap40.put("itemId", new t.a("itemId", "INTEGER", true, 1, (String) null, 1));
            linkedHashMap40.put("parentId", new t.a("parentId", "TEXT", true, 2, (String) null, 1));
            LinkedHashSet linkedHashSet65 = new LinkedHashSet();
            linkedHashSet65.add(new t.c("DatabaseItemWithInteractions", "CASCADE", "CASCADE", CollectionsKt.listOf("itemId"), CollectionsKt.listOf("itemId")));
            LinkedHashSet linkedHashSet66 = new LinkedHashSet();
            linkedHashSet66.add(new t.d("index_DatabaseItemWithInteractionsCrossRef_parentId", false, CollectionsKt.listOf("parentId"), CollectionsKt.listOf("ASC")));
            t tVar40 = new t("DatabaseItemWithInteractionsCrossRef", linkedHashMap40, linkedHashSet65, linkedHashSet66);
            t tVarA40 = bVar.a(connection, "DatabaseItemWithInteractionsCrossRef");
            if (!tVar40.equals(tVarA40)) {
                return new m0.a(false, "DatabaseItemWithInteractionsCrossRef(com.salesforce.android.smi.database.room.model.crossReference.DatabaseItemWithInteractionsCrossRef).\n Expected:\n" + tVar40 + "\n Found:\n" + tVarA40);
            }
            LinkedHashMap linkedHashMap41 = new LinkedHashMap();
            linkedHashMap41.put("tokenType", new t.a("tokenType", "TEXT", true, 0, (String) null, 1));
            linkedHashMap41.put("sequenceNumber", new t.a("sequenceNumber", "INTEGER", true, 2, (String) null, 1));
            linkedHashMap41.put("timestamp", new t.a("timestamp", "INTEGER", true, 0, (String) null, 1));
            linkedHashMap41.put("targetMessageIdentifier", new t.a("targetMessageIdentifier", "TEXT", true, 1, (String) null, 1));
            linkedHashMap41.put("batchNumber", new t.a("batchNumber", "INTEGER", true, 0, "-1", 1));
            linkedHashMap41.put("turnId", new t.a("turnId", "TEXT", true, 0, "'-1'", 1));
            linkedHashMap41.put("text", new t.a("text", "TEXT", false, 0, (String) null, 1));
            linkedHashMap41.put("valid", new t.a("valid", "INTEGER", false, 0, (String) null, 1));
            linkedHashMap41.put("reason", new t.a("reason", "TEXT", false, 0, (String) null, 1));
            LinkedHashSet linkedHashSet67 = new LinkedHashSet();
            linkedHashSet67.add(new t.c("DatabaseConversationEntry", "CASCADE", "CASCADE", CollectionsKt.listOf("targetMessageIdentifier"), CollectionsKt.listOf("identifier")));
            t tVar41 = new t("DatabaseStreamingToken", linkedHashMap41, linkedHashSet67, new LinkedHashSet());
            t tVarA41 = bVar.a(connection, "DatabaseStreamingToken");
            if (!tVar41.equals(tVarA41)) {
                return new m0.a(false, "DatabaseStreamingToken(com.salesforce.android.smi.database.room.model.entryPayload.streamingToken.DatabaseStreamingToken).\n Expected:\n" + tVar41 + "\n Found:\n" + tVarA41);
            }
            LinkedHashMap linkedHashMap42 = new LinkedHashMap();
            linkedHashMap42.put("parentEntryId", new t.a("parentEntryId", "TEXT", true, 0, (String) null, 1));
            linkedHashMap42.put("id", new t.a("id", "INTEGER", true, 1, (String) null, 1));
            LinkedHashSet linkedHashSet68 = new LinkedHashSet();
            linkedHashSet68.add(new t.c("DatabaseMessage", "CASCADE", "CASCADE", CollectionsKt.listOf("parentEntryId"), CollectionsKt.listOf("entryId")));
            LinkedHashSet linkedHashSet69 = new LinkedHashSet();
            linkedHashSet69.add(new t.d("index_DatabaseCitation_parentEntryId", false, CollectionsKt.listOf("parentEntryId"), CollectionsKt.listOf("ASC")));
            t tVar42 = new t("DatabaseCitation", linkedHashMap42, linkedHashSet68, linkedHashSet69);
            t tVarA42 = bVar.a(connection, "DatabaseCitation");
            if (!tVar42.equals(tVarA42)) {
                return new m0.a(false, "DatabaseCitation(com.salesforce.android.smi.database.room.model.entryPayload.message.component.citation.DatabaseCitation).\n Expected:\n" + tVar42 + "\n Found:\n" + tVarA42);
            }
            LinkedHashMap linkedHashMap43 = new LinkedHashMap();
            linkedHashMap43.put("parentId", new t.a("parentId", "INTEGER", true, 1, (String) null, 1));
            linkedHashMap43.put("citedReferenceType", new t.a("citedReferenceType", "TEXT", true, 0, (String) null, 1));
            linkedHashMap43.put(ItineraryHybridActivity.URL_PARAM, new t.a(ItineraryHybridActivity.URL_PARAM, "TEXT", true, 0, (String) null, 1));
            linkedHashMap43.put("recordId", new t.a("recordId", "TEXT", false, 0, (String) null, 1));
            linkedHashMap43.put("label", new t.a("label", "TEXT", false, 0, (String) null, 1));
            LinkedHashSet linkedHashSet70 = new LinkedHashSet();
            linkedHashSet70.add(new t.c("DatabaseCitation", "CASCADE", "CASCADE", CollectionsKt.listOf("parentId"), CollectionsKt.listOf("id")));
            t tVar43 = new t("DatabaseCitedReference", linkedHashMap43, linkedHashSet70, new LinkedHashSet());
            t tVarA43 = bVar.a(connection, "DatabaseCitedReference");
            if (!tVar43.equals(tVarA43)) {
                return new m0.a(false, "DatabaseCitedReference(com.salesforce.android.smi.database.room.model.entryPayload.message.component.citation.DatabaseCitedReference).\n Expected:\n" + tVar43 + "\n Found:\n" + tVarA43);
            }
            LinkedHashMap linkedHashMap44 = new LinkedHashMap();
            linkedHashMap44.put("parentId", new t.a("parentId", "INTEGER", true, 1, (String) null, 1));
            linkedHashMap44.put("citedDetailsType", new t.a("citedDetailsType", "TEXT", true, 0, (String) null, 1));
            LinkedHashSet linkedHashSet71 = new LinkedHashSet();
            linkedHashSet71.add(new t.c("DatabaseCitation", "CASCADE", "CASCADE", CollectionsKt.listOf("parentId"), CollectionsKt.listOf("id")));
            t tVar44 = new t("DatabaseCitedDetails", linkedHashMap44, linkedHashSet71, new LinkedHashSet());
            t tVarA44 = bVar.a(connection, "DatabaseCitedDetails");
            if (!tVar44.equals(tVarA44)) {
                return new m0.a(false, "DatabaseCitedDetails(com.salesforce.android.smi.database.room.model.entryPayload.message.component.citation.DatabaseCitedDetails).\n Expected:\n" + tVar44 + "\n Found:\n" + tVarA44);
            }
            LinkedHashMap linkedHashMap45 = new LinkedHashMap();
            linkedHashMap45.put("parentId", new t.a("parentId", "INTEGER", true, 0, (String) null, 1));
            linkedHashMap45.put("citedLocationOffset", new t.a("citedLocationOffset", "INTEGER", true, 0, (String) null, 1));
            linkedHashMap45.put("id", new t.a("id", "INTEGER", true, 1, (String) null, 1));
            linkedHashMap45.put("claimStartOffset", new t.a("claimStartOffset", "INTEGER", false, 0, (String) null, 1));
            linkedHashMap45.put("claimEndOffset", new t.a("claimEndOffset", "INTEGER", false, 0, (String) null, 1));
            LinkedHashSet linkedHashSet72 = new LinkedHashSet();
            linkedHashSet72.add(new t.c("DatabaseCitedDetails", "CASCADE", "CASCADE", CollectionsKt.listOf("parentId"), CollectionsKt.listOf("parentId")));
            LinkedHashSet linkedHashSet73 = new LinkedHashSet();
            linkedHashSet73.add(new t.d("index_DatabaseCitedInlineMetadata_parentId", false, CollectionsKt.listOf("parentId"), CollectionsKt.listOf("ASC")));
            t tVar45 = new t("DatabaseCitedInlineMetadata", linkedHashMap45, linkedHashSet72, linkedHashSet73);
            t tVarA45 = bVar.a(connection, "DatabaseCitedInlineMetadata");
            if (!tVar45.equals(tVarA45)) {
                return new m0.a(false, "DatabaseCitedInlineMetadata(com.salesforce.android.smi.database.room.model.entryPayload.message.component.citation.DatabaseCitedInlineMetadata).\n Expected:\n" + tVar45 + "\n Found:\n" + tVarA45);
            }
            LinkedHashMap linkedHashMap46 = new LinkedHashMap();
            linkedHashMap46.put("parentEntryId", new t.a("parentEntryId", "TEXT", true, 1, (String) null, 1));
            linkedHashMap46.put("title", new t.a("title", "TEXT", true, 0, (String) null, 1));
            linkedHashMap46.put("errorCode", new t.a("errorCode", "TEXT", true, 0, (String) null, 1));
            LinkedHashSet linkedHashSet74 = new LinkedHashSet();
            linkedHashSet74.add(new t.c("DatabaseMessage", "CASCADE", "CASCADE", CollectionsKt.listOf("parentEntryId"), CollectionsKt.listOf("entryId")));
            LinkedHashSet linkedHashSet75 = new LinkedHashSet();
            linkedHashSet75.add(new t.d("index_DatabaseErrorMessage_parentEntryId", false, CollectionsKt.listOf("parentEntryId"), CollectionsKt.listOf("ASC")));
            t tVar46 = new t("DatabaseErrorMessage", linkedHashMap46, linkedHashSet74, linkedHashSet75);
            t tVarA46 = bVar.a(connection, "DatabaseErrorMessage");
            if (!tVar46.equals(tVarA46)) {
                return new m0.a(false, "DatabaseErrorMessage(com.salesforce.android.smi.database.room.model.entryPayload.message.component.errorMessage.DatabaseErrorMessage).\n Expected:\n" + tVar46 + "\n Found:\n" + tVarA46);
            }
            LinkedHashMap linkedHashMap47 = new LinkedHashMap();
            linkedHashMap47.put("parentErrorMessageId", new t.a("parentErrorMessageId", "TEXT", true, 0, (String) null, 1));
            linkedHashMap47.put("errorMessage", new t.a("errorMessage", "TEXT", true, 0, (String) null, 1));
            linkedHashMap47.put("id", new t.a("id", "INTEGER", true, 1, (String) null, 1));
            LinkedHashSet linkedHashSet76 = new LinkedHashSet();
            linkedHashSet76.add(new t.c("DatabaseErrorMessage", "CASCADE", "NO ACTION", CollectionsKt.listOf("parentErrorMessageId"), CollectionsKt.listOf("parentEntryId")));
            LinkedHashSet linkedHashSet77 = new LinkedHashSet();
            linkedHashSet77.add(new t.d("index_DatabaseErrorDetail_parentErrorMessageId", false, CollectionsKt.listOf("parentErrorMessageId"), CollectionsKt.listOf("ASC")));
            t tVar47 = new t("DatabaseErrorDetail", linkedHashMap47, linkedHashSet76, linkedHashSet77);
            t tVarA47 = bVar.a(connection, "DatabaseErrorDetail");
            if (!tVar47.equals(tVarA47)) {
                return new m0.a(false, "DatabaseErrorDetail(com.salesforce.android.smi.database.room.model.entryPayload.message.component.errorMessage.DatabaseErrorDetail).\n Expected:\n" + tVar47 + "\n Found:\n" + tVarA47);
            }
            LinkedHashMap linkedHashMap48 = new LinkedHashMap();
            linkedHashMap48.put("messageId", new t.a("messageId", "TEXT", true, 1, (String) null, 1));
            linkedHashMap48.put("inReplyToMessageId", new t.a("inReplyToMessageId", "TEXT", true, 0, (String) null, 1));
            linkedHashMap48.put("sequenceId", new t.a("sequenceId", "INTEGER", true, 0, (String) null, 1));
            linkedHashMap48.put("timestamp", new t.a("timestamp", "INTEGER", true, 0, (String) null, 1));
            LinkedHashSet linkedHashSet78 = new LinkedHashSet();
            linkedHashSet78.add(new t.c("DatabaseMessage", "CASCADE", "NO ACTION", CollectionsKt.listOf("messageId"), CollectionsKt.listOf("entryId")));
            LinkedHashSet linkedHashSet79 = new LinkedHashSet();
            linkedHashSet79.add(new t.d("index_DatabaseCancelAction_messageId", false, CollectionsKt.listOf("messageId"), CollectionsKt.listOf("ASC")));
            t tVar48 = new t("DatabaseCancelAction", linkedHashMap48, linkedHashSet78, linkedHashSet79);
            t tVarA48 = bVar.a(connection, "DatabaseCancelAction");
            if (!tVar48.equals(tVarA48)) {
                return new m0.a(false, "DatabaseCancelAction(com.salesforce.android.smi.database.room.model.entryPayload.message.DatabaseCancelAction).\n Expected:\n" + tVar48 + "\n Found:\n" + tVarA48);
            }
            LinkedHashMap linkedHashMap49 = new LinkedHashMap();
            linkedHashMap49.put("entryId", new t.a("entryId", "TEXT", true, 1, (String) null, 1));
            linkedHashMap49.put("updatedBy", new t.a("updatedBy", "TEXT", true, 0, (String) null, 1));
            LinkedHashSet linkedHashSet80 = new LinkedHashSet();
            linkedHashSet80.add(new t.c("DatabaseConversationEntry", "CASCADE", "CASCADE", CollectionsKt.listOf("entryId"), CollectionsKt.listOf("entryId")));
            t tVar49 = new t("DatabaseConversationUpdated", linkedHashMap49, linkedHashSet80, new LinkedHashSet());
            t tVarA49 = bVar.a(connection, "DatabaseConversationUpdated");
            if (!tVar49.equals(tVarA49)) {
                return new m0.a(false, "DatabaseConversationUpdated(com.salesforce.android.smi.database.room.model.entryPayload.event.DatabaseConversationUpdated).\n Expected:\n" + tVar49 + "\n Found:\n" + tVarA49);
            }
            LinkedHashMap linkedHashMap50 = new LinkedHashMap();
            linkedHashMap50.put("activeModalities", new t.a("activeModalities", "TEXT", true, 0, (String) null, 1));
            linkedHashMap50.put("transitionType", new t.a("transitionType", "TEXT", true, 0, (String) null, 1));
            linkedHashMap50.put("updateType", new t.a("updateType", "TEXT", true, 0, (String) null, 1));
            linkedHashMap50.put("parentEntryId", new t.a("parentEntryId", "TEXT", true, 0, (String) null, 1));
            linkedHashMap50.put("id", new t.a("id", "INTEGER", true, 1, (String) null, 1));
            LinkedHashSet linkedHashSet81 = new LinkedHashSet();
            linkedHashSet81.add(new t.c("DatabaseConversationUpdated", "CASCADE", "CASCADE", CollectionsKt.listOf("parentEntryId"), CollectionsKt.listOf("entryId")));
            LinkedHashSet linkedHashSet82 = new LinkedHashSet();
            linkedHashSet82.add(new t.d("index_DatabaseConversationUpdateOperation_parentEntryId", false, CollectionsKt.listOf("parentEntryId"), CollectionsKt.listOf("ASC")));
            t tVar50 = new t("DatabaseConversationUpdateOperation", linkedHashMap50, linkedHashSet81, linkedHashSet82);
            t tVarA50 = bVar.a(connection, "DatabaseConversationUpdateOperation");
            if (!tVar50.equals(tVarA50)) {
                return new m0.a(false, "DatabaseConversationUpdateOperation(com.salesforce.android.smi.database.room.model.entryPayload.event.DatabaseConversationUpdateOperation).\n Expected:\n" + tVar50 + "\n Found:\n" + tVarA50);
            }
            w wVar = new w("DatabaseActiveParticipant", "CREATE VIEW `DatabaseActiveParticipant` AS SELECT conversationId, subject, operation, entryId, supportedModalities, MAX(transcriptedTimestamp) as transcriptedTimestamp FROM DatabaseEntriesParticipantCrossRef\n\n        INNER JOIN(SELECT unitId as parentUnitId, operation, entryId, supportedModalities FROM DatabaseEntries)\n            ON unitId = parentUnitId\n\n            INNER JOIN(SELECT conversationId, entryId as parentEntryId, transcriptedTimestamp, entryType FROM DatabaseConversationEntry)\n            ON entryId = parentEntryId AND entryType = 'ParticipantChanged'\n\n        GROUP BY conversationId, subject\n        HAVING operation = 'Add'\n        ORDER BY transcriptedTimestamp ASC");
            w.a aVar = w.c;
            w wVarA = aVar.a(connection, "DatabaseActiveParticipant");
            if (!wVar.equals(wVarA)) {
                return new m0.a(false, "DatabaseActiveParticipant(com.salesforce.android.smi.database.room.model.views.DatabaseActiveParticipant).\n Expected:\n" + wVar + "\n Found:\n" + wVarA);
            }
            w wVar2 = new w("DatabaseChoicesResponse", "CREATE VIEW `DatabaseChoicesResponse` AS SELECT DatabaseOptionItemCrossRef.entryId as entryId, DatabaseOptionItemCrossRef.optionId as optionId, originalEntryId FROM DatabaseOptionItemCrossRef\n        INNER JOIN(SELECT entryId as parentEntryId FROM DatabaseConversationEntry) ON entryId = parentEntryId\n            INNER JOIN(SELECT entryId as messageEntryId, inReplyToMessageId FROM DatabaseMessage) ON parentEntryId = messageEntryId\n\n                INNER JOIN(SELECT entryId as originalEntryId, identifier FROM DatabaseConversationEntry) ON inReplyToMessageId = identifier");
            w wVarA2 = aVar.a(connection, "DatabaseChoicesResponse");
            if (!wVar2.equals(wVarA2)) {
                return new m0.a(false, "DatabaseChoicesResponse(com.salesforce.android.smi.database.room.model.views.DatabaseChoicesResponse).\n Expected:\n" + wVar2 + "\n Found:\n" + wVarA2);
            }
            w wVar3 = new w("DatabaseUnreadMessageConversationEntries", "CREATE VIEW `DatabaseUnreadMessageConversationEntries` AS SELECT ce.conversationId, ce.entryId FROM DatabaseConversationEntry as ce\n            INNER JOIN DatabaseConversationEntryParticipantCrossRef as cep ON cep.entryId = ce.entryId\n            INNER JOIN DatabaseParticipant as p ON p.subject = cep.subject AND p.isLocal = 0 AND p.role != \"System\"\n            INNER JOIN DatabaseConversation as c ON c.identifier =  ce.conversationId\n\n        WHERE ce.entryType = \"Message\" AND ce.transcriptedTimestamp > COALESCE(\n            (SELECT transcriptedTimestamp FROM DatabaseConversationEntry as cew WHERE cew.identifier = c.inboundHighWatermarkEntryId),-1)");
            w wVarA3 = aVar.a(connection, "DatabaseUnreadMessageConversationEntries");
            if (wVar3.equals(wVarA3)) {
                return new m0.a(true, (String) null);
            }
            return new m0.a(false, "DatabaseUnreadMessageConversationEntries(com.salesforce.android.smi.database.room.model.views.DatabaseUnreadMessageConversationEntries).\n Expected:\n" + wVar3 + "\n Found:\n" + wVarA3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e A1(CoreDatabase_Impl coreDatabase_Impl) {
        return new e(coreDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j B1(CoreDatabase_Impl coreDatabase_Impl) {
        return new j(coreDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o C1(CoreDatabase_Impl coreDatabase_Impl) {
        return new o(coreDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final oh0.j D1(CoreDatabase_Impl coreDatabase_Impl) {
        return new oh0.j(coreDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final oh0.o E1(CoreDatabase_Impl coreDatabase_Impl) {
        return new oh0.o(coreDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final oh0.t F1(CoreDatabase_Impl coreDatabase_Impl) {
        return new oh0.t(coreDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ph0.y G1(CoreDatabase_Impl coreDatabase_Impl) {
        return new ph0.y(coreDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final d0 H1(CoreDatabase_Impl coreDatabase_Impl) {
        return new d0(coreDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final oh0.y I1(CoreDatabase_Impl coreDatabase_Impl) {
        return new oh0.y(coreDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final oh0.d0 J1(CoreDatabase_Impl coreDatabase_Impl) {
        return new oh0.d0(coreDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i0 K1(CoreDatabase_Impl coreDatabase_Impl) {
        return new i0(coreDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final k5 L1(CoreDatabase_Impl coreDatabase_Impl) {
        return new k5(coreDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final t5 M1(CoreDatabase_Impl coreDatabase_Impl) {
        return new t5(coreDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 N1(CoreDatabase_Impl coreDatabase_Impl) {
        return new n0(coreDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kh0.t O1(CoreDatabase_Impl coreDatabase_Impl) {
        return new kh0.t(coreDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y5 P1(CoreDatabase_Impl coreDatabase_Impl) {
        return new y5(coreDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e6 Q1(CoreDatabase_Impl coreDatabase_Impl) {
        return new e6(coreDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kh0.y R1(CoreDatabase_Impl coreDatabase_Impl) {
        return new kh0.y(coreDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j6 S1(CoreDatabase_Impl coreDatabase_Impl) {
        return new j6(coreDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o6 T1(CoreDatabase_Impl coreDatabase_Impl) {
        return new o6(coreDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final oh0.i0 U1(CoreDatabase_Impl coreDatabase_Impl) {
        return new oh0.i0(coreDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final t6 V1(CoreDatabase_Impl coreDatabase_Impl) {
        return new t6(coreDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final oh0.n0 W1(CoreDatabase_Impl coreDatabase_Impl) {
        return new oh0.n0(coreDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y6 X1(CoreDatabase_Impl coreDatabase_Impl) {
        return new y6(coreDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final s0 Y1(CoreDatabase_Impl coreDatabase_Impl) {
        return new s0(coreDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final d7 Z1(CoreDatabase_Impl coreDatabase_Impl) {
        return new d7(coreDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kh0.d0 a2(CoreDatabase_Impl coreDatabase_Impl) {
        return new kh0.d0(coreDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final jh0.b c1(CoreDatabase_Impl coreDatabase_Impl) {
        return new jh0.b(coreDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kh0.e d1(CoreDatabase_Impl coreDatabase_Impl) {
        return new kh0.e(coreDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final jh0.p e1(CoreDatabase_Impl coreDatabase_Impl) {
        return new jh0.p(coreDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kh0.j f1(CoreDatabase_Impl coreDatabase_Impl) {
        return new kh0.j(coreDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ph0.e g1(CoreDatabase_Impl coreDatabase_Impl) {
        return new ph0.e(coreDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final jh0.u h1(CoreDatabase_Impl coreDatabase_Impl) {
        return new jh0.u(coreDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final lh0.e i1(CoreDatabase_Impl coreDatabase_Impl) {
        return new lh0.e(coreDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final lh0.j j1(CoreDatabase_Impl coreDatabase_Impl) {
        return new lh0.j(coreDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final lh0.o k1(CoreDatabase_Impl coreDatabase_Impl) {
        return new lh0.o(coreDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final lh0.t l1(CoreDatabase_Impl coreDatabase_Impl) {
        return new lh0.t(coreDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final x m1(CoreDatabase_Impl coreDatabase_Impl) {
        return new x(coreDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j2 n1(CoreDatabase_Impl coreDatabase_Impl) {
        return new j2(coreDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j4 o1(CoreDatabase_Impl coreDatabase_Impl) {
        return new j4(coreDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ph0.j p1(CoreDatabase_Impl coreDatabase_Impl) {
        return new ph0.j(coreDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ph0.o q1(CoreDatabase_Impl coreDatabase_Impl) {
        return new ph0.o(coreDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p4 r1(CoreDatabase_Impl coreDatabase_Impl) {
        return new p4(coreDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u4 s1(CoreDatabase_Impl coreDatabase_Impl) {
        return new u4(coreDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kh0.o t1(CoreDatabase_Impl coreDatabase_Impl) {
        return new kh0.o(coreDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final oh0.e u1(CoreDatabase_Impl coreDatabase_Impl) {
        return new oh0.e(coreDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final a5 v1(CoreDatabase_Impl coreDatabase_Impl) {
        return new a5(coreDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ph0.t w1(CoreDatabase_Impl coreDatabase_Impl) {
        return new ph0.t(coreDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f5 x1(CoreDatabase_Impl coreDatabase_Impl) {
        return new f5(coreDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final mh0.e y1(CoreDatabase_Impl coreDatabase_Impl) {
        return new mh0.e(coreDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final mh0.j z1(CoreDatabase_Impl coreDatabase_Impl) {
        return new mh0.j(coreDatabase_Impl);
    }

    @Override // com.salesforce.android.smi.database.room.CoreDatabase
    @NotNull
    public mh0.f A() {
        return (mh0.f) this._errorMessageDao.getValue();
    }

    @Override // com.salesforce.android.smi.database.room.CoreDatabase
    @NotNull
    public nh0.a B() {
        return (nh0.a) this._experienceTypeChoicesDao.getValue();
    }

    @Override // com.salesforce.android.smi.database.room.CoreDatabase
    @NotNull
    public nh0.f C() {
        return (nh0.f) this._experienceTypeDao.getValue();
    }

    @Override // com.salesforce.android.smi.database.room.CoreDatabase
    @NotNull
    public nh0.k D() {
        return (nh0.k) this._experienceTypeResponseDao.getValue();
    }

    @Override // com.salesforce.android.smi.database.room.CoreDatabase
    @NotNull
    public oh0.f E() {
        return (oh0.f) this._formErrorDao.getValue();
    }

    @Override // com.salesforce.android.smi.database.room.CoreDatabase
    @NotNull
    public oh0.k F() {
        return (oh0.k) this._formInputValueDao.getValue();
    }

    @Override // com.salesforce.android.smi.database.room.CoreDatabase
    @NotNull
    public oh0.p G() {
        return (oh0.p) this._formInputsDao.getValue();
    }

    @Override // com.salesforce.android.smi.database.room.CoreDatabase
    @NotNull
    public ph0.u H() {
        return (ph0.u) this._formOptionItemCrossRefDao.getValue();
    }

    @Override // com.salesforce.android.smi.database.room.CoreDatabase
    @NotNull
    public ph0.z I() {
        return (ph0.z) this._formOptionItemSelectionCrossRefDao.getValue();
    }

    @Override // com.salesforce.android.smi.database.room.CoreDatabase
    @NotNull
    public oh0.u J() {
        return (oh0.u) this._formRecordResultDao.getValue();
    }

    @Override // com.salesforce.android.smi.database.room.CoreDatabase
    @NotNull
    public oh0.z K() {
        return (oh0.z) this._formResponseDao.getValue();
    }

    @Override // com.salesforce.android.smi.database.room.CoreDatabase
    @NotNull
    public ph0.e0 L() {
        return (ph0.e0) this._interactionOptionItemCrossRefDao.getValue();
    }

    @Override // com.salesforce.android.smi.database.room.CoreDatabase
    @NotNull
    public k M() {
        return (k) this._databaseItemWithInteractionsDao.getValue();
    }

    @Override // com.salesforce.android.smi.database.room.CoreDatabase
    @NotNull
    public g5 N() {
        return (g5) this._messageDao.getValue();
    }

    @Override // com.salesforce.android.smi.database.room.CoreDatabase
    @NotNull
    public l5 O() {
        return (l5) this._notificationTokenDao.getValue();
    }

    @Override // com.salesforce.android.smi.database.room.CoreDatabase
    @NotNull
    public ph0.j0 P() {
        return (ph0.j0) this._optionItemCrossRefDao.getValue();
    }

    @Override // com.salesforce.android.smi.database.room.CoreDatabase
    @NotNull
    public p Q() {
        return (p) this._optionItemDao.getValue();
    }

    @Override // com.salesforce.android.smi.database.room.CoreDatabase
    @NotNull
    public u5 R() {
        return (u5) this._participantDao.getValue();
    }

    @Override // com.salesforce.android.smi.database.room.CoreDatabase
    @NotNull
    public z5 S() {
        return (z5) this._preChatFieldDao.getValue();
    }

    @Override // com.salesforce.android.smi.database.room.CoreDatabase
    @NotNull
    public u T() {
        return (u) this._richLinkDao.getValue();
    }

    @Override // com.salesforce.android.smi.database.room.CoreDatabase
    @NotNull
    public f6 U() {
        return (f6) this._routingResultDao.getValue();
    }

    @Override // com.salesforce.android.smi.database.room.CoreDatabase
    @NotNull
    public k6 V() {
        return (k6) this._routingWorkResultDao.getValue();
    }

    @Override // com.salesforce.android.smi.database.room.CoreDatabase
    @NotNull
    public e0 W() {
        return (e0) this._selectInputDao.getValue();
    }

    @Override // com.salesforce.android.smi.database.room.CoreDatabase
    @NotNull
    public p6 X() {
        return (p6) this._sessionStatusChangedDao.getValue();
    }

    @Override // com.salesforce.android.smi.database.room.CoreDatabase
    @NotNull
    public j0 Y() {
        return (j0) this._singleInputSectionDao.getValue();
    }

    @Override // com.salesforce.android.smi.database.room.CoreDatabase
    @NotNull
    public u6 Z() {
        return (u6) this._streamingTokenDao.getValue();
    }

    @Override // com.salesforce.android.smi.database.room.CoreDatabase
    @NotNull
    public o0 a0() {
        return (o0) this._textInputDao.getValue();
    }

    @Override // com.salesforce.android.smi.database.room.CoreDatabase
    @NotNull
    public z6 b0() {
        return (z6) this._unknownEntryDao.getValue();
    }

    @Override // com.salesforce.android.smi.database.room.CoreDatabase
    @NotNull
    public z c0() {
        return (z) this._webViewDao.getValue();
    }

    public void clearAllTables() {
        super.performClear(true, new String[]{"DatabaseDeployment", "DatabaseParticipant", "DatabaseParticipantMenu", "DatabaseConversation", "DatabaseConversationParticipantCrossRef", "DatabaseConversationEntryParticipantCrossRef", "DatabaseEntriesParticipantCrossRef", "DatabaseNotificationToken", "DatabaseConversationEntry", "DatabaseMessage", "DatabaseEntries", "DatabaseRoutingResult", "DatabaseRoutingWorkResult", "DatabaseSessionStatusChanged", "DatabaseOptionItem", "DatabaseOptionItemCrossRef", "DatabaseAttachment", "DatabaseRichLink", "DatabaseWebView", "DatabasePreChatField", "DatabaseChoiceListValue", "DatabaseChoiceListCrossRef", "DatabaseExperienceType", "DatabaseExperienceTypeChoices", "DatabaseExperienceTypeResponse", "DatabaseUnknownEntry", "DatabaseFormInputs", "DatabaseSingleInputSection", "DatabaseSelectInput", "DatabaseDatePickerInput", "DatabaseTextInput", "DatabaseFormOptionItemCrossRef", "DatabaseFormOptionItemSelectionCrossRef", "DatabaseFormResponse", "DatabaseFormError", "DatabaseRecordResult", "DatabaseInputValue", "DatabaseCarousel", "DatabaseItemWithInteractions", "DatabaseItemWithInteractionsCrossRef", "DatabaseStreamingToken", "DatabaseCitation", "DatabaseCitedReference", "DatabaseCitedDetails", "DatabaseCitedInlineMetadata", "DatabaseErrorMessage", "DatabaseErrorDetail", "DatabaseCancelAction", "DatabaseConversationUpdated", "DatabaseConversationUpdateOperation"});
    }

    @NotNull
    public List<i9.b> createAutoMigrations(@NotNull Map<KClass<? extends i9.a>, ? extends i9.a> autoMigrationSpecs) {
        Intrinsics.checkNotNullParameter(autoMigrationSpecs, "autoMigrationSpecs");
        ArrayList arrayList = new ArrayList();
        arrayList.add(new hh0.l());
        arrayList.add(new hh0.o());
        arrayList.add(new hh0.p());
        arrayList.add(new hh0.q());
        arrayList.add(new r());
        arrayList.add(new s());
        arrayList.add(new hh0.t());
        arrayList.add(new d());
        arrayList.add(new hh0.e());
        arrayList.add(new hh0.f());
        arrayList.add(new g());
        arrayList.add(new h());
        arrayList.add(new i());
        arrayList.add(new hh0.j());
        arrayList.add(new hh0.k());
        arrayList.add(new m());
        arrayList.add(new n());
        return arrayList;
    }

    @NotNull
    protected androidx.room.r createInvalidationTracker() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add("DatabaseEntriesParticipantCrossRef");
        linkedHashSet.add("DatabaseEntries");
        linkedHashSet.add("DatabaseConversationEntry");
        linkedHashMap2.put("databaseactiveparticipant", linkedHashSet);
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        linkedHashSet2.add("DatabaseOptionItemCrossRef");
        linkedHashSet2.add("DatabaseConversationEntry");
        linkedHashSet2.add("DatabaseMessage");
        linkedHashMap2.put("databasechoicesresponse", linkedHashSet2);
        LinkedHashSet linkedHashSet3 = new LinkedHashSet();
        linkedHashSet3.add("DatabaseConversationEntry");
        linkedHashSet3.add("DatabaseConversationEntryParticipantCrossRef");
        linkedHashSet3.add("DatabaseParticipant");
        linkedHashSet3.add("DatabaseConversation");
        linkedHashMap2.put("databaseunreadmessageconversationentries", linkedHashSet3);
        return new androidx.room.r(this, linkedHashMap, linkedHashMap2, new String[]{"DatabaseDeployment", "DatabaseParticipant", "DatabaseParticipantMenu", "DatabaseConversation", "DatabaseConversationParticipantCrossRef", "DatabaseConversationEntryParticipantCrossRef", "DatabaseEntriesParticipantCrossRef", "DatabaseNotificationToken", "DatabaseConversationEntry", "DatabaseMessage", "DatabaseEntries", "DatabaseRoutingResult", "DatabaseRoutingWorkResult", "DatabaseSessionStatusChanged", "DatabaseOptionItem", "DatabaseOptionItemCrossRef", "DatabaseAttachment", "DatabaseRichLink", "DatabaseWebView", "DatabasePreChatField", "DatabaseChoiceListValue", "DatabaseChoiceListCrossRef", "DatabaseExperienceType", "DatabaseExperienceTypeChoices", "DatabaseExperienceTypeResponse", "DatabaseUnknownEntry", "DatabaseFormInputs", "DatabaseSingleInputSection", "DatabaseSelectInput", "DatabaseDatePickerInput", "DatabaseTextInput", "DatabaseFormOptionItemCrossRef", "DatabaseFormOptionItemSelectionCrossRef", "DatabaseFormResponse", "DatabaseFormError", "DatabaseRecordResult", "DatabaseInputValue", "DatabaseCarousel", "DatabaseItemWithInteractions", "DatabaseItemWithInteractionsCrossRef", "DatabaseStreamingToken", "DatabaseCitation", "DatabaseCitedReference", "DatabaseCitedDetails", "DatabaseCitedInlineMetadata", "DatabaseErrorMessage", "DatabaseErrorDetail", "DatabaseCancelAction", "DatabaseConversationUpdated", "DatabaseConversationUpdateOperation"});
    }

    @Override // com.salesforce.android.smi.database.room.CoreDatabase
    @NotNull
    public kh0.a e() {
        return (kh0.a) this._attachmentDao.getValue();
    }

    @Override // com.salesforce.android.smi.database.room.CoreDatabase
    @NotNull
    public l f() {
        return (l) this._cancelActionDao.getValue();
    }

    @Override // com.salesforce.android.smi.database.room.CoreDatabase
    @NotNull
    public f g() {
        return (f) this._carouselDao.getValue();
    }

    @NotNull
    public Set<KClass<? extends i9.a>> getRequiredAutoMigrationSpecClasses() {
        return new LinkedHashSet();
    }

    @NotNull
    protected Map<KClass<?>, List<KClass<?>>> getRequiredTypeConverterClasses() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(v4.class), a5.INSTANCE.a());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(l5.class), t5.INSTANCE.a());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(u5.class), y5.INSTANCE.a());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(v.class), x.INSTANCE.a());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(z5.class), e6.INSTANCE.a());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(q.class), jh0.u.INSTANCE.a());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(y.class), j2.INSTANCE.a());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(jh0.a.class), jh0.b.INSTANCE.a());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(k2.class), j4.INSTANCE.a());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(g5.class), k5.INSTANCE.a());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(b5.class), f5.INSTANCE.a());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(f6.class), j6.INSTANCE.a());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(k6.class), o6.INSTANCE.a());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(p6.class), t6.INSTANCE.a());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(u6.class), y6.INSTANCE.a());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(kh0.a.class), kh0.e.INSTANCE.a());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(u.class), kh0.y.INSTANCE.a());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(p.class), kh0.t.INSTANCE.a());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(f.class), kh0.j.INSTANCE.a());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(k.class), kh0.o.INSTANCE.a());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(z.class), kh0.d0.INSTANCE.a());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(l4.class), p4.INSTANCE.a());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(q4.class), u4.INSTANCE.a());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(z6.class), d7.INSTANCE.a());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(oh0.p.class), oh0.t.INSTANCE.a());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(j0.class), oh0.n0.INSTANCE.a());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(e0.class), oh0.i0.INSTANCE.a());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(oh0.a.class), oh0.e.INSTANCE.a());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(o0.class), s0.INSTANCE.a());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(oh0.z.class), oh0.d0.INSTANCE.a());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(oh0.f.class), oh0.j.INSTANCE.a());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(oh0.u.class), oh0.y.INSTANCE.a());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(oh0.k.class), oh0.o.INSTANCE.a());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(lh0.a.class), lh0.e.INSTANCE.a());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(lh0.p.class), lh0.t.INSTANCE.a());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(lh0.f.class), lh0.j.INSTANCE.a());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(lh0.k.class), lh0.o.INSTANCE.a());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(nh0.f.class), j.INSTANCE.a());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(nh0.a.class), e.INSTANCE.a());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(nh0.k.class), o.INSTANCE.a());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(mh0.f.class), mh0.j.INSTANCE.a());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(mh0.a.class), mh0.e.INSTANCE.a());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(l.class), jh0.p.INSTANCE.a());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(ph0.k.class), ph0.o.INSTANCE.a());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(ph0.f.class), ph0.j.INSTANCE.a());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(ph0.p.class), ph0.t.INSTANCE.a());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(ph0.j0.class), n0.INSTANCE.a());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(ph0.u.class), ph0.y.INSTANCE.a());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(ph0.z.class), d0.INSTANCE.a());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(ph0.a.class), ph0.e.INSTANCE.a());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(ph0.e0.class), i0.INSTANCE.a());
        return linkedHashMap;
    }

    @Override // com.salesforce.android.smi.database.room.CoreDatabase
    @NotNull
    public ph0.a h() {
        return (ph0.a) this._choiceListCrossRefDao.getValue();
    }

    @Override // com.salesforce.android.smi.database.room.CoreDatabase
    @NotNull
    public q i() {
        return (q) this._choiceListValueDao.getValue();
    }

    @Override // com.salesforce.android.smi.database.room.CoreDatabase
    @NotNull
    public lh0.a j() {
        return (lh0.a) this._citationDao.getValue();
    }

    @Override // com.salesforce.android.smi.database.room.CoreDatabase
    @NotNull
    public lh0.f k() {
        return (lh0.f) this._citedDetailsDao.getValue();
    }

    @Override // com.salesforce.android.smi.database.room.CoreDatabase
    @NotNull
    public lh0.k l() {
        return (lh0.k) this._citedInlineMetadataDao.getValue();
    }

    @Override // com.salesforce.android.smi.database.room.CoreDatabase
    @NotNull
    public lh0.p m() {
        return (lh0.p) this._citedReferenceDao.getValue();
    }

    @Override // com.salesforce.android.smi.database.room.CoreDatabase
    @NotNull
    public v o() {
        return (v) this._clientMenuDao.getValue();
    }

    @Override // com.salesforce.android.smi.database.room.CoreDatabase
    @NotNull
    public y p() {
        return (y) this._conversationDao.getValue();
    }

    @Override // com.salesforce.android.smi.database.room.CoreDatabase
    @NotNull
    public k2 q() {
        return (k2) this._conversationEntryDao.getValue();
    }

    @Override // com.salesforce.android.smi.database.room.CoreDatabase
    @NotNull
    public ph0.f r() {
        return (ph0.f) this._conversationEntryParticipantCrossRefDao.getValue();
    }

    @Override // com.salesforce.android.smi.database.room.CoreDatabase
    @NotNull
    public ph0.k s() {
        return (ph0.k) this._conversationParticipantCrossRefDao.getValue();
    }

    @Override // com.salesforce.android.smi.database.room.CoreDatabase
    @NotNull
    public l4 t() {
        return (l4) this._conversationUpdatedDao.getValue();
    }

    @Override // com.salesforce.android.smi.database.room.CoreDatabase
    @NotNull
    public q4 u() {
        return (q4) this._conversationUpdatedOperationDao.getValue();
    }

    @Override // com.salesforce.android.smi.database.room.CoreDatabase
    @NotNull
    public oh0.a v() {
        return (oh0.a) this._datePickerInputDao.getValue();
    }

    @Override // com.salesforce.android.smi.database.room.CoreDatabase
    @NotNull
    public v4 w() {
        return (v4) this._deploymentDao.getValue();
    }

    @Override // com.salesforce.android.smi.database.room.CoreDatabase
    @NotNull
    public ph0.p x() {
        return (ph0.p) this._entriesCrossRefDao.getValue();
    }

    @Override // com.salesforce.android.smi.database.room.CoreDatabase
    @NotNull
    public b5 y() {
        return (b5) this._entriesDao.getValue();
    }

    @Override // com.salesforce.android.smi.database.room.CoreDatabase
    @NotNull
    public mh0.a z() {
        return (mh0.a) this._errorDetailDao.getValue();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @NotNull
    /* JADX INFO: renamed from: createOpenDelegate, reason: merged with bridge method [inline-methods] */
    public m0 m286createOpenDelegate() {
        return new a();
    }
}
