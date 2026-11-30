package androidx.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.util.AttributeSet;
import androidx.collection.m1;
import androidx.collection.o1;
import com.baidu.mapsdkplatform.comapi.d;
import com.baidu.platform.comapi.map.MapBundleKey;
import g9.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.SerializersKt;
import p8.a;
import s8.h;
import s8.z;
import t8.o;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\r\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u000b\b\u0016\u0018\u0000 72\u00020\u0001:\u0002D@B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u000e\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00000\u0006¢\u0006\u0004\b\u0004\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0017¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0014\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0019\u001a\u00020\u0018H\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ\u001b\u0010\u001e\u001a\u00020\u001d2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010$\u001a\u00020#2\u0006\u0010\u0014\u001a\u00020\u00022\u000e\u0010\"\u001a\n\u0018\u00010 j\u0004\u0018\u0001`!H\u0007¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020#H\u0017¢\u0006\u0004\b&\u0010'J\u0019\u0010+\u001a\u0004\u0018\u00010*2\b\b\u0001\u0010)\u001a\u00020(¢\u0006\u0004\b+\u0010,J\u001f\u0010/\u001a\u00020\r2\b\b\u0001\u0010-\u001a\u00020(2\u0006\u0010.\u001a\u00020*¢\u0006\u0004\b/\u00100J\u001d\u00104\u001a\u00020\r2\u0006\u00101\u001a\u00020\u00022\u0006\u00103\u001a\u000202¢\u0006\u0004\b4\u00105J'\u00107\u001a\n\u0018\u00010 j\u0004\u0018\u0001`!2\u000e\u00106\u001a\n\u0018\u00010 j\u0004\u0018\u0001`!H\u0007¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\u0002H\u0016¢\u0006\u0004\b9\u0010:J\u001a\u0010<\u001a\u00020#2\b\u0010;\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020(H\u0016¢\u0006\u0004\b>\u0010?R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010:R\u0014\u0010F\u001a\u00020C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER.\u0010N\u001a\u0004\u0018\u00010G2\b\u0010H\u001a\u0004\u0018\u00010G8\u0006@GX\u0086\u000e¢\u0006\u0012\n\u0004\b4\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR$\u0010U\u001a\u0004\u0018\u00010O8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR\u001a\u0010Y\u001a\b\u0012\u0004\u0012\u00020*0V8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010XR/\u0010_\u001a\u0004\u0018\u00010\u00022\b\u0010Z\u001a\u0004\u0018\u00010\u00028B@BX\u0082\u008e\u0002¢\u0006\u0012\u001a\u0004\b[\u0010:\"\u0004\b\\\u0010\u0005*\u0004\b]\u0010^R!\u0010d\u001a\b\u0012\u0004\u0012\u00020\u00100`8BX\u0082\u0084\u0002¢\u0006\f\u001a\u0004\ba\u0010b*\u0004\bc\u0010^R\u001d\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u0002020e8F¢\u0006\u0006\u001a\u0004\bf\u0010gR&\u0010)\u001a\u00020(2\b\b\u0001\u0010H\u001a\u00020(8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\bh\u0010?\"\u0004\bi\u0010jR/\u0010\u0014\u001a\u0004\u0018\u00010\u00022\b\u0010Z\u001a\u0004\u0018\u00010\u00028F@FX\u0086\u008e\u0002¢\u0006\u0012\u001a\u0004\bk\u0010:\"\u0004\bl\u0010\u0005*\u0004\bm\u0010^R\u0014\u0010o\u001a\u00020\u00028WX\u0096\u0004¢\u0006\u0006\u001a\u0004\bn\u0010:¨\u0006p"}, d2 = {"Landroidx/navigation/k1;", "", "", "navigatorName", "<init>", "(Ljava/lang/String;)V", "Landroidx/navigation/m2;", "navigator", "(Landroidx/navigation/m2;)V", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "x", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Landroidx/navigation/e1;", "navDeepLink", d.a, "(Landroidx/navigation/e1;)V", "route", "Landroidx/navigation/k1$b;", "w", "(Ljava/lang/String;)Landroidx/navigation/k1$b;", "Landroidx/navigation/i1;", "navDeepLinkRequest", "v", "(Landroidx/navigation/i1;)Landroidx/navigation/k1$b;", "previousDestination", "", "g", "(Landroidx/navigation/k1;)[I", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "arguments", "", "u", "(Ljava/lang/String;Landroid/os/Bundle;)Z", "F", "()Z", "", "id", "Landroidx/navigation/x;", "i", "(I)Landroidx/navigation/x;", "actionId", "action", MapBundleKey.MapObjKey.OBJ_SS_ARROW_Z, "(ILandroidx/navigation/x;)V", "argumentName", "Landroidx/navigation/b0;", "argument", "c", "(Ljava/lang/String;Landroidx/navigation/b0;)V", "args", "f", "(Landroid/os/Bundle;)Landroid/os/Bundle;", "toString", "()Ljava/lang/String;", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "a", "Ljava/lang/String;", "q", "Ls8/z;", "b", "Ls8/z;", "impl", "Landroidx/navigation/o1;", "value", "Landroidx/navigation/o1;", "r", "()Landroidx/navigation/o1;", "D", "(Landroidx/navigation/o1;)V", "parent", "", "Ljava/lang/CharSequence;", "getLabel", "()Ljava/lang/CharSequence;", "C", "(Ljava/lang/CharSequence;)V", "label", "Landroidx/collection/m1;", "e", "Landroidx/collection/m1;", "actions", "<set-?>", "p", "B", "getIdName$delegate", "(Landroidx/navigation/k1;)Ljava/lang/Object;", "idName", "", "m", "()Ljava/util/List;", "getDeepLinks$delegate", "deepLinks", "", "j", "()Ljava/util/Map;", "o", "A", "(I)V", "t", "E", "getRoute$delegate", "n", "displayName", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNavDestination.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavDestination.android.kt\nandroidx/navigation/NavDestination\n+ 2 TypedArray.kt\nandroidx/core/content/res/TypedArrayKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 SavedState.kt\nandroidx/savedstate/SavedStateKt__SavedStateKt\n+ 6 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 7 Iterators.kt\nkotlin/collections/CollectionsKt__IteratorsKt\n*L\n1#1,515:1\n233#2,3:516\n1557#3:519\n1628#3,3:520\n1863#3,2:529\n1863#3,2:534\n1#4:523\n90#5:524\n90#5:532\n1228#6,2:525\n1228#6,2:527\n32#7:531\n33#7:533\n*S KotlinDebug\n*F\n+ 1 NavDestination.android.kt\nandroidx/navigation/NavDestination\n*L\n138#1:516,3\n224#1:519\n224#1:520,3\n402#1:529,2\n412#1:534,2\n331#1:524\n410#1:532\n383#1:525,2\n387#1:527,2\n407#1:531\n407#1:533\n*E\n"})
public class k1 {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Map<String, Class<?>> g = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final String navigatorName;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final z impl;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private o1 parent;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private CharSequence label;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final m1<x> actions;

    /* JADX INFO: renamed from: androidx.navigation.k1$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\f\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\b\f\u0010\rJ+\u0010\u0012\u001a\u00020\u0011\"\b\b\u0000\u0010\u000e*\u00020\u0001*\u00020\u000f2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010H\u0007¢\u0006\u0004\b\u0012\u0010\u0013R$\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0014*\u00020\u000f8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0015\u0010\u0016R$\u0010\u001c\u001a\u0012\u0012\u0004\u0012\u00020\b\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001b0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Landroidx/navigation/k1$a;", "", "<init>", "()V", "Ls8/h;", "context", "", "id", "", d.a, "(Ls8/h;I)Ljava/lang/String;", "route", "c", "(Ljava/lang/String;)Ljava/lang/String;", "T", "Landroidx/navigation/k1;", "Lkotlin/reflect/KClass;", "", "f", "(Landroidx/navigation/k1;Lkotlin/reflect/KClass;)Z", "Lkotlin/sequences/Sequence;", "e", "(Landroidx/navigation/k1;)Lkotlin/sequences/Sequence;", "getHierarchy$annotations", "(Landroidx/navigation/k1;)V", "hierarchy", "", "Ljava/lang/Class;", "classes", "Ljava/util/Map;", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final k1 b(k1 k1Var) {
            Intrinsics.checkNotNullParameter(k1Var, "it");
            return k1Var.getParent();
        }

        public final String c(String route) {
            if (route == null) {
                return "";
            }
            return "android-app://androidx.navigation/" + route;
        }

        @JvmStatic
        public final String d(h context, int id) {
            Intrinsics.checkNotNullParameter(context, "context");
            return id <= 16777215 ? String.valueOf(id) : context.c(id);
        }

        public final Sequence<k1> e(k1 k1Var) {
            Intrinsics.checkNotNullParameter(k1Var, "<this>");
            return SequencesKt.generateSequence(k1Var, new Function1() { // from class: androidx.navigation.j1
                public final Object invoke(Object obj) {
                    return k1.Companion.b((k1) obj);
                }
            });
        }

        @JvmStatic
        public final <T> boolean f(k1 k1Var, KClass<T> kClass) {
            Intrinsics.checkNotNullParameter(k1Var, "<this>");
            Intrinsics.checkNotNullParameter(kClass, "route");
            return o.j(SerializersKt.serializer(kClass)) == k1Var.o();
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0016\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0018\u00010\u0004j\u0004\u0018\u0001`\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0006\u0010\f\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u0010\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0013\u001a\u00020\u00072\u000e\u0010\u0012\u001a\n\u0018\u00010\u0004j\u0004\u0018\u0001`\u0005¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001f\u0010\u0006\u001a\n\u0018\u00010\u0004j\u0004\u0018\u0001`\u00058\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u001cR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001dR\u0014\u0010\u000b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001cR\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001d¨\u0006\u001f"}, d2 = {"Landroidx/navigation/k1$b;", "", "Landroidx/navigation/k1;", "destination", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "matchingArgs", "", "isExactDeepLink", "", "matchingPathSegments", "hasMatchingAction", "mimeTypeMatchLevel", "<init>", "(Landroidx/navigation/k1;Landroid/os/Bundle;ZIZI)V", "other", "b", "(Landroidx/navigation/k1$b;)I", "arguments", "e", "(Landroid/os/Bundle;)Z", "a", "Landroidx/navigation/k1;", "c", "()Landroidx/navigation/k1;", "Landroid/os/Bundle;", d.a, "()Landroid/os/Bundle;", "Z", "I", "f", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nNavDestination.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavDestination.android.kt\nandroidx/navigation/NavDestination$DeepLinkMatch\n+ 2 SavedState.kt\nandroidx/savedstate/SavedStateKt__SavedStateKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,515:1\n90#2:516\n90#2:518\n1863#3:517\n1864#3:519\n*S KotlinDebug\n*F\n+ 1 NavDestination.android.kt\nandroidx/navigation/NavDestination$DeepLinkMatch\n*L\n80#1:516\n100#1:518\n98#1:517\n98#1:519\n*E\n"})
    public static final class b implements Comparable<b> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final k1 destination;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final Bundle matchingArgs;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final boolean isExactDeepLink;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final int matchingPathSegments;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private final boolean hasMatchingAction;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private final int mimeTypeMatchLevel;

        public b(k1 k1Var, Bundle bundle, boolean z, int i, boolean z2, int i2) {
            Intrinsics.checkNotNullParameter(k1Var, "destination");
            this.destination = k1Var;
            this.matchingArgs = bundle;
            this.isExactDeepLink = z;
            this.matchingPathSegments = i;
            this.hasMatchingAction = z2;
            this.mimeTypeMatchLevel = i2;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public int compareTo(b other) {
            Intrinsics.checkNotNullParameter(other, "other");
            boolean z = this.isExactDeepLink;
            if (z && !other.isExactDeepLink) {
                return 1;
            }
            if (!z && other.isExactDeepLink) {
                return -1;
            }
            int i = this.matchingPathSegments - other.matchingPathSegments;
            if (i > 0) {
                return 1;
            }
            if (i < 0) {
                return -1;
            }
            Bundle bundle = this.matchingArgs;
            if (bundle != null && other.matchingArgs == null) {
                return 1;
            }
            if (bundle == null && other.matchingArgs != null) {
                return -1;
            }
            if (bundle != null) {
                int iZ = c.z(c.a(bundle));
                Bundle bundle2 = other.matchingArgs;
                Intrinsics.checkNotNull(bundle2);
                int iZ2 = iZ - c.z(c.a(bundle2));
                if (iZ2 > 0) {
                    return 1;
                }
                if (iZ2 < 0) {
                    return -1;
                }
            }
            boolean z2 = this.hasMatchingAction;
            if (z2 && !other.hasMatchingAction) {
                return 1;
            }
            if (z2 || !other.hasMatchingAction) {
                return this.mimeTypeMatchLevel - other.mimeTypeMatchLevel;
            }
            return -1;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final k1 getDestination() {
            return this.destination;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final Bundle getMatchingArgs() {
            return this.matchingArgs;
        }

        public final boolean e(Bundle arguments) {
            Bundle bundle;
            if (arguments == null || (bundle = this.matchingArgs) == null) {
                return false;
            }
            Set<String> setKeySet = bundle.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "keySet(...)");
            for (String str : setKeySet) {
                Bundle bundleA = c.a(arguments);
                Intrinsics.checkNotNull(str);
                if (!c.b(bundleA, str)) {
                    return false;
                }
                b0 b0Var = this.destination.j().get(str);
                c2<Object> c2VarA = b0Var != null ? b0Var.a() : null;
                Object objA = c2VarA != null ? c2VarA.a(this.matchingArgs, str) : null;
                Object objA2 = c2VarA != null ? c2VarA.a(arguments, str) : null;
                if (c2VarA != null && !c2VarA.j(objA, objA2)) {
                    return false;
                }
            }
            return true;
        }
    }

    public k1(String str) {
        Intrinsics.checkNotNullParameter(str, "navigatorName");
        this.navigatorName = str;
        this.impl = new z(this);
        this.actions = new m1<>(0, 1, (DefaultConstructorMarker) null);
    }

    private final void B(String str) {
        this.impl.v(str);
    }

    public static /* synthetic */ int[] h(k1 k1Var, k1 k1Var2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: buildDeepLinkIds");
        }
        if ((i & 1) != 0) {
            k1Var2 = null;
        }
        return k1Var.g(k1Var2);
    }

    private final List<e1> m() {
        return this.impl.l();
    }

    private final String p() {
        return this.impl.getIdName();
    }

    public final void A(int i) {
        this.impl.u(i);
    }

    public final void C(CharSequence charSequence) {
        this.label = charSequence;
    }

    public final void D(o1 o1Var) {
        this.parent = o1Var;
    }

    public final void E(String str) {
        this.impl.w(str);
    }

    public boolean F() {
        return true;
    }

    public final void c(String argumentName, b0 argument) {
        Intrinsics.checkNotNullParameter(argumentName, "argumentName");
        Intrinsics.checkNotNullParameter(argument, "argument");
        this.impl.g(argumentName, argument);
    }

    public final void d(e1 navDeepLink) {
        Intrinsics.checkNotNullParameter(navDeepLink, "navDeepLink");
        this.impl.i(navDeepLink);
    }

    public boolean equals(Object other) {
        boolean z;
        boolean z2;
        if (this == other) {
            return true;
        }
        if (other != null && (other instanceof k1)) {
            k1 k1Var = (k1) other;
            boolean zAreEqual = Intrinsics.areEqual(m(), k1Var.m());
            if (this.actions.p() != k1Var.actions.p()) {
                z = false;
                break;
            }
            Iterator it = SequencesKt.asSequence(o1.a(this.actions)).iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = true;
                    break;
                }
                int iIntValue = ((Number) it.next()).intValue();
                if (!Intrinsics.areEqual(this.actions.e(iIntValue), k1Var.actions.e(iIntValue))) {
                    z = false;
                    break;
                }
            }
            if (j().size() != k1Var.j().size()) {
                z2 = false;
                break;
            }
            Iterator it2 = MapsKt.asSequence(j()).iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z2 = true;
                    break;
                }
                Map.Entry entry = (Map.Entry) it2.next();
                if (!k1Var.j().containsKey(entry.getKey()) || !Intrinsics.areEqual(k1Var.j().get(entry.getKey()), entry.getValue())) {
                    z2 = false;
                    break;
                }
            }
            if (o() == k1Var.o() && Intrinsics.areEqual(t(), k1Var.t()) && zAreEqual && z && z2) {
                return true;
            }
        }
        return false;
    }

    public final Bundle f(Bundle args) {
        return this.impl.j(args);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0025  */
    /* JADX WARN: Code duplicated, block: B:14:0x0031  */
    @JvmOverloads
    public final int[] g(k1 previousDestination) {
        ArrayDeque arrayDeque = new ArrayDeque();
        while (true) {
            Intrinsics.checkNotNull(this);
            o1 o1Var = this.parent;
            if ((previousDestination != null ? previousDestination.parent : null) != null) {
                o1 o1Var2 = previousDestination.parent;
                Intrinsics.checkNotNull(o1Var2);
                if (o1Var2.I(this.o()) != this) {
                    if (o1Var != null || o1Var.P() != this.o()) {
                        arrayDeque.addFirst(this);
                    }
                    if (!Intrinsics.areEqual(o1Var, previousDestination) || o1Var == null) {
                        break;
                    }
                    this = o1Var;
                } else {
                    arrayDeque.addFirst(this);
                    break;
                }
            } else {
                if (o1Var != null) {
                    arrayDeque.addFirst(this);
                } else {
                    arrayDeque.addFirst(this);
                }
                if (!Intrinsics.areEqual(o1Var, previousDestination)) {
                    break;
                }
                this = o1Var;
            }
        }
        List list = CollectionsKt.toList(arrayDeque);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((k1) it.next()).o()));
        }
        return CollectionsKt.toIntArray(arrayList);
    }

    public int hashCode() {
        int iO = o() * 31;
        String strT = t();
        int iHashCode = iO + (strT != null ? strT.hashCode() : 0);
        for (e1 e1Var : m()) {
            int i = iHashCode * 31;
            String strG = e1Var.getUriPattern();
            int iHashCode2 = (i + (strG != null ? strG.hashCode() : 0)) * 31;
            String strP = e1Var.getAction();
            int iHashCode3 = (iHashCode2 + (strP != null ? strP.hashCode() : 0)) * 31;
            String strB = e1Var.getMimeType();
            iHashCode = iHashCode3 + (strB != null ? strB.hashCode() : 0);
        }
        Iterator itB = o1.b(this.actions);
        while (itB.hasNext()) {
            x xVar = (x) itB.next();
            int iB = ((iHashCode * 31) + xVar.getDestinationId()) * 31;
            y1 y1VarC = xVar.getNavOptions();
            iHashCode = iB + (y1VarC != null ? y1VarC.hashCode() : 0);
            Bundle bundleA = xVar.getDefaultArguments();
            if (bundleA != null) {
                iHashCode = (iHashCode * 31) + c.d(c.a(bundleA));
            }
        }
        for (String str : j().keySet()) {
            int iHashCode4 = ((iHashCode * 31) + str.hashCode()) * 31;
            b0 b0Var = j().get(str);
            iHashCode = iHashCode4 + (b0Var != null ? b0Var.hashCode() : 0);
        }
        return iHashCode;
    }

    public final x i(int id) {
        x xVar = this.actions.g() ? null : (x) this.actions.e(id);
        if (xVar != null) {
            return xVar;
        }
        o1 o1Var = this.parent;
        if (o1Var != null) {
            return o1Var.i(id);
        }
        return null;
    }

    public final Map<String, b0> j() {
        return MapsKt.toMap(this.impl.k());
    }

    public String n() {
        String strP = p();
        return strP == null ? String.valueOf(o()) : strP;
    }

    public final int o() {
        return this.impl.getId();
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final String getNavigatorName() {
        return this.navigatorName;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final o1 getParent() {
        return this.parent;
    }

    public final String t() {
        return this.impl.getRoute();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append("(");
        if (p() == null) {
            sb.append("0x");
            sb.append(Integer.toHexString(o()));
        } else {
            sb.append(p());
        }
        sb.append(")");
        String strT = t();
        if (strT != null && !StringsKt.isBlank(strT)) {
            sb.append(" route=");
            sb.append(t());
        }
        if (this.label != null) {
            sb.append(" label=");
            sb.append(this.label);
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final boolean u(String route, Bundle arguments) {
        Intrinsics.checkNotNullParameter(route, "route");
        return this.impl.r(route, arguments);
    }

    public b v(i1 navDeepLinkRequest) {
        Intrinsics.checkNotNullParameter(navDeepLinkRequest, "navDeepLinkRequest");
        return this.impl.s(navDeepLinkRequest);
    }

    public final b w(String route) {
        Intrinsics.checkNotNullParameter(route, "route");
        return this.impl.t(route);
    }

    public void x(Context context, AttributeSet attrs) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attrs, a.x);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainAttributes, "obtainAttributes(...)");
        E(typedArrayObtainAttributes.getString(a.A));
        if (typedArrayObtainAttributes.hasValue(a.z)) {
            A(typedArrayObtainAttributes.getResourceId(a.z, 0));
            B(INSTANCE.d(new h(context), o()));
        }
        this.label = typedArrayObtainAttributes.getText(a.y);
        Unit unit = Unit.INSTANCE;
        typedArrayObtainAttributes.recycle();
    }

    public final void z(int actionId, x action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (F()) {
            if (actionId == 0) {
                throw new IllegalArgumentException("Cannot have an action with actionId 0");
            }
            this.actions.m(actionId, action);
        } else {
            throw new UnsupportedOperationException("Cannot add action " + actionId + " to " + this + " as it does not support actions, indicating that it is a terminal destination in your navigation graph and will never trigger actions.");
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public k1(m2<? extends k1> m2Var) {
        this(n2.INSTANCE.a(m2Var.getClass()));
        Intrinsics.checkNotNullParameter(m2Var, "navigator");
    }
}
