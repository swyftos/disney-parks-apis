package kotlin;

import a9.o;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.util.AttributeSet;
import androidx.collection.m1;
import androidx.collection.o1;
import com.disney.wdpro.analytics.f;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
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
import n9.c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v8.a;
import z8.h;
import z8.z;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\r\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\f\b\u0016\u0018\u0000 p2\u00020\u0001:\u0002D@B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u000e\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00000\u0006¢\u0006\u0004\b\u0004\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0017¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0014\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0019\u001a\u00020\u0018H\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ\u001b\u0010\u001e\u001a\u00020\u001d2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010$\u001a\u00020#2\u0006\u0010\u0014\u001a\u00020\u00022\u000e\u0010\"\u001a\n\u0018\u00010 j\u0004\u0018\u0001`!H\u0007¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020#H\u0017¢\u0006\u0004\b&\u0010'J\u0019\u0010+\u001a\u0004\u0018\u00010*2\b\b\u0001\u0010)\u001a\u00020(¢\u0006\u0004\b+\u0010,J\u001f\u0010/\u001a\u00020\r2\b\b\u0001\u0010-\u001a\u00020(2\u0006\u0010.\u001a\u00020*¢\u0006\u0004\b/\u00100J\u001d\u00104\u001a\u00020\r2\u0006\u00101\u001a\u00020\u00022\u0006\u00103\u001a\u000202¢\u0006\u0004\b4\u00105J'\u00107\u001a\n\u0018\u00010 j\u0004\u0018\u0001`!2\u000e\u00106\u001a\n\u0018\u00010 j\u0004\u0018\u0001`!H\u0007¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\u0002H\u0016¢\u0006\u0004\b9\u0010:J\u001a\u0010<\u001a\u00020#2\b\u0010;\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020(H\u0016¢\u0006\u0004\b>\u0010?R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010:R\u0014\u0010F\u001a\u00020C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER.\u0010O\u001a\u0004\u0018\u00010G2\b\u0010H\u001a\u0004\u0018\u00010G8\u0006@GX\u0086\u000e¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR$\u0010V\u001a\u0004\u0018\u00010P8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR\u001a\u0010Y\u001a\b\u0012\u0004\u0012\u00020*0W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010XR/\u0010_\u001a\u0004\u0018\u00010\u00022\b\u0010Z\u001a\u0004\u0018\u00010\u00028B@BX\u0082\u008e\u0002¢\u0006\u0012\u001a\u0004\b[\u0010:\"\u0004\b\\\u0010\u0005*\u0004\b]\u0010^R!\u0010d\u001a\b\u0012\u0004\u0012\u00020\u00100`8BX\u0082\u0084\u0002¢\u0006\f\u001a\u0004\ba\u0010b*\u0004\bc\u0010^R\u001d\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u0002020e8F¢\u0006\u0006\u001a\u0004\bf\u0010gR&\u0010)\u001a\u00020(2\b\b\u0001\u0010H\u001a\u00020(8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\bh\u0010?\"\u0004\bi\u0010jR/\u0010\u0014\u001a\u0004\u0018\u00010\u00022\b\u0010Z\u001a\u0004\u0018\u00010\u00028F@FX\u0086\u008e\u0002¢\u0006\u0012\u001a\u0004\bk\u0010:\"\u0004\bl\u0010\u0005*\u0004\bm\u0010^R\u0014\u0010o\u001a\u00020\u00028WX\u0096\u0004¢\u0006\u0006\u001a\u0004\bn\u0010:¨\u0006q"}, d2 = {"Lu8/k1;", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "navigatorName", "<init>", "(Ljava/lang/String;)V", "Lu8/l2;", "navigator", "(Lu8/l2;)V", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", ResidentOffersDataFactory.EMPTY_STRING, "x", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lu8/e1;", "navDeepLink", "e", "(Lu8/e1;)V", "route", "Lu8/k1$b;", "w", "(Ljava/lang/String;)Lu8/k1$b;", "Lu8/i1;", "navDeepLinkRequest", "v", "(Lu8/i1;)Lu8/k1$b;", "previousDestination", ResidentOffersDataFactory.EMPTY_STRING, "h", "(Lu8/k1;)[I", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "arguments", ResidentOffersDataFactory.EMPTY_STRING, "u", "(Ljava/lang/String;Landroid/os/Bundle;)Z", "E", "()Z", ResidentOffersDataFactory.EMPTY_STRING, "id", "Lu8/x;", "j", "(I)Lu8/x;", "actionId", f.KEY_TRACK_ACTION, "y", "(ILu8/x;)V", "argumentName", "Lu8/b0;", "argument", "d", "(Ljava/lang/String;Lu8/b0;)V", "args", "g", "(Landroid/os/Bundle;)Landroid/os/Bundle;", "toString", "()Ljava/lang/String;", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "a", "Ljava/lang/String;", "r", "Lz8/z;", "b", "Lz8/z;", "impl", "Lu8/o1;", "value", "c", "Lu8/o1;", "s", "()Lu8/o1;", "C", "(Lu8/o1;)V", "parent", ResidentOffersDataFactory.EMPTY_STRING, "Ljava/lang/CharSequence;", "getLabel", "()Ljava/lang/CharSequence;", "B", "(Ljava/lang/CharSequence;)V", "label", "Landroidx/collection/m1;", "Landroidx/collection/m1;", "actions", "<set-?>", "q", "A", "getIdName$delegate", "(Lu8/k1;)Ljava/lang/Object;", "idName", ResidentOffersDataFactory.EMPTY_STRING, "l", "()Ljava/util/List;", "getDeepLinks$delegate", "deepLinks", ResidentOffersDataFactory.EMPTY_STRING, "k", "()Ljava/util/Map;", "p", "z", "(I)V", "t", "D", "getRoute$delegate", "o", "displayName", "f", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNavDestination.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavDestination.android.kt\nandroidx/navigation/NavDestination\n+ 2 TypedArray.kt\nandroidx/core/content/res/TypedArrayKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 SavedState.kt\nandroidx/savedstate/SavedStateKt__SavedStateKt\n+ 6 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 7 Iterators.kt\nkotlin/collections/CollectionsKt__IteratorsKt\n*L\n1#1,515:1\n233#2,3:516\n1557#3:519\n1628#3,3:520\n1863#3,2:529\n1863#3,2:534\n1#4:523\n90#5:524\n90#5:532\n1228#6,2:525\n1228#6,2:527\n32#7:531\n33#7:533\n*S KotlinDebug\n*F\n+ 1 NavDestination.android.kt\nandroidx/navigation/NavDestination\n*L\n138#1:516,3\n224#1:519\n224#1:520,3\n402#1:529,2\n412#1:534,2\n331#1:524\n410#1:532\n383#1:525,2\n387#1:527,2\n407#1:531\n407#1:533\n*E\n"})
public class k1 {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final Map<String, Class<?>> g = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final String navigatorName;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final z impl;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    private o1 parent;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    private CharSequence label;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final m1<x> actions;

    /* JADX INFO: renamed from: u8.k1$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\f\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\b\f\u0010\rJ+\u0010\u0012\u001a\u00020\u0011\"\b\b\u0000\u0010\u000e*\u00020\u0001*\u00020\u000f2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010H\u0007¢\u0006\u0004\b\u0012\u0010\u0013R$\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0014*\u00020\u000f8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0015\u0010\u0016R$\u0010\u001c\u001a\u0012\u0012\u0004\u0012\u00020\b\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001b0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lu8/k1$a;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", "Lz8/h;", "context", ResidentOffersDataFactory.EMPTY_STRING, "id", ResidentOffersDataFactory.EMPTY_STRING, "d", "(Lz8/h;I)Ljava/lang/String;", "route", "c", "(Ljava/lang/String;)Ljava/lang/String;", "T", "Lu8/k1;", "Lkotlin/reflect/KClass;", ResidentOffersDataFactory.EMPTY_STRING, "f", "(Lu8/k1;Lkotlin/reflect/KClass;)Z", "Lkotlin/sequences/Sequence;", "e", "(Lu8/k1;)Lkotlin/sequences/Sequence;", "getHierarchy$annotations", "(Lu8/k1;)V", "hierarchy", ResidentOffersDataFactory.EMPTY_STRING, "Ljava/lang/Class;", "classes", "Ljava/util/Map;", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final k1 b(k1 k1Var) {
            Intrinsics.checkNotNullParameter(k1Var, "it");
            return k1Var.getParent();
        }

        @NotNull
        public final String c(@Nullable String route) {
            if (route == null) {
                return ResidentOffersDataFactory.EMPTY_STRING;
            }
            return "android-app://androidx.navigation/" + route;
        }

        @JvmStatic
        @NotNull
        public final String d(@NotNull h context, int id) {
            Intrinsics.checkNotNullParameter(context, "context");
            return id <= 16777215 ? String.valueOf(id) : context.c(id);
        }

        @NotNull
        public final Sequence<k1> e(@NotNull k1 k1Var) {
            Intrinsics.checkNotNullParameter(k1Var, "<this>");
            return SequencesKt.generateSequence(k1Var, new Function1() { // from class: u8.j1
                public final Object invoke(Object obj) {
                    return k1.Companion.b((k1) obj);
                }
            });
        }

        @JvmStatic
        public final <T> boolean f(@NotNull k1 k1Var, @NotNull KClass<T> kClass) {
            Intrinsics.checkNotNullParameter(k1Var, "<this>");
            Intrinsics.checkNotNullParameter(kClass, "route");
            return o.j(SerializersKt.serializer(kClass)) == k1Var.p();
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0016\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0018\u00010\u0004j\u0004\u0018\u0001`\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0006\u0010\f\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u0010\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0013\u001a\u00020\u00072\u000e\u0010\u0012\u001a\n\u0018\u00010\u0004j\u0004\u0018\u0001`\u0005¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001f\u0010\u0006\u001a\n\u0018\u00010\u0004j\u0004\u0018\u0001`\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001cR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001dR\u0014\u0010\u000b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001cR\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001d¨\u0006\u001f"}, d2 = {"Lu8/k1$b;", ResidentOffersDataFactory.EMPTY_STRING, "Lu8/k1;", "destination", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "matchingArgs", ResidentOffersDataFactory.EMPTY_STRING, "isExactDeepLink", ResidentOffersDataFactory.EMPTY_STRING, "matchingPathSegments", "hasMatchingAction", "mimeTypeMatchLevel", "<init>", "(Lu8/k1;Landroid/os/Bundle;ZIZI)V", "other", "a", "(Lu8/k1$b;)I", "arguments", "e", "(Landroid/os/Bundle;)Z", "Lu8/k1;", "c", "()Lu8/k1;", "b", "Landroid/os/Bundle;", "d", "()Landroid/os/Bundle;", "Z", "I", "f", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nNavDestination.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavDestination.android.kt\nandroidx/navigation/NavDestination$DeepLinkMatch\n+ 2 SavedState.kt\nandroidx/savedstate/SavedStateKt__SavedStateKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,515:1\n90#2:516\n90#2:518\n1863#3:517\n1864#3:519\n*S KotlinDebug\n*F\n+ 1 NavDestination.android.kt\nandroidx/navigation/NavDestination$DeepLinkMatch\n*L\n80#1:516\n100#1:518\n98#1:517\n98#1:519\n*E\n"})
    public static final class b implements Comparable<b> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        private final k1 destination;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @Nullable
        private final Bundle matchingArgs;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final boolean isExactDeepLink;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final int matchingPathSegments;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private final boolean hasMatchingAction;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private final int mimeTypeMatchLevel;

        public b(@NotNull k1 k1Var, @Nullable Bundle bundle, boolean z, int i, boolean z2, int i2) {
            Intrinsics.checkNotNullParameter(k1Var, "destination");
            this.destination = k1Var;
            this.matchingArgs = bundle;
            this.isExactDeepLink = z;
            this.matchingPathSegments = i;
            this.hasMatchingAction = z2;
            this.mimeTypeMatchLevel = i2;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(@NotNull b other) {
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

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final k1 getDestination() {
            return this.destination;
        }

        @Nullable
        /* JADX INFO: renamed from: d, reason: from getter */
        public final Bundle getMatchingArgs() {
            return this.matchingArgs;
        }

        public final boolean e(@Nullable Bundle arguments) {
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
                b0 b0Var = this.destination.k().get(str);
                b2<Object> b2VarA = b0Var != null ? b0Var.a() : null;
                Object objA = b2VarA != null ? b2VarA.a(this.matchingArgs, str) : null;
                Object objA2 = b2VarA != null ? b2VarA.a(arguments, str) : null;
                if (b2VarA != null && !b2VarA.j(objA, objA2)) {
                    return false;
                }
            }
            return true;
        }
    }

    public k1(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "navigatorName");
        this.navigatorName = str;
        this.impl = new z(this);
        this.actions = new m1<>(0, 1, (DefaultConstructorMarker) null);
    }

    private final void A(String str) {
        this.impl.v(str);
    }

    public static /* synthetic */ int[] i(k1 k1Var, k1 k1Var2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: buildDeepLinkIds");
        }
        if ((i & 1) != 0) {
            k1Var2 = null;
        }
        return k1Var.h(k1Var2);
    }

    private final List<e1> l() {
        return this.impl.l();
    }

    private final String q() {
        return this.impl.getIdName();
    }

    public final void B(@Nullable CharSequence charSequence) {
        this.label = charSequence;
    }

    public final void C(@Nullable o1 o1Var) {
        this.parent = o1Var;
    }

    public final void D(@Nullable String str) {
        this.impl.w(str);
    }

    public boolean E() {
        return true;
    }

    public final void d(@NotNull String argumentName, @NotNull b0 argument) {
        Intrinsics.checkNotNullParameter(argumentName, "argumentName");
        Intrinsics.checkNotNullParameter(argument, "argument");
        this.impl.g(argumentName, argument);
    }

    public final void e(@NotNull e1 navDeepLink) {
        Intrinsics.checkNotNullParameter(navDeepLink, "navDeepLink");
        this.impl.i(navDeepLink);
    }

    public boolean equals(@Nullable Object other) {
        boolean z;
        boolean z2;
        if (this == other) {
            return true;
        }
        if (other != null && (other instanceof k1)) {
            k1 k1Var = (k1) other;
            boolean zAreEqual = Intrinsics.areEqual(l(), k1Var.l());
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
            if (k().size() != k1Var.k().size()) {
                z2 = false;
                break;
            }
            Iterator it2 = MapsKt.asSequence(k()).iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z2 = true;
                    break;
                }
                Map.Entry entry = (Map.Entry) it2.next();
                if (!k1Var.k().containsKey(entry.getKey()) || !Intrinsics.areEqual(k1Var.k().get(entry.getKey()), entry.getValue())) {
                    z2 = false;
                    break;
                }
            }
            if (p() == k1Var.p() && Intrinsics.areEqual(t(), k1Var.t()) && zAreEqual && z && z2) {
                return true;
            }
        }
        return false;
    }

    @Nullable
    public final Bundle g(@Nullable Bundle args) {
        return this.impl.j(args);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0025  */
    /* JADX WARN: Code duplicated, block: B:14:0x0031  */
    @JvmOverloads
    @NotNull
    public final int[] h(@Nullable k1 previousDestination) {
        ArrayDeque arrayDeque = new ArrayDeque();
        while (true) {
            Intrinsics.checkNotNull(this);
            o1 o1Var = this.parent;
            if ((previousDestination != null ? previousDestination.parent : null) != null) {
                o1 o1Var2 = previousDestination.parent;
                Intrinsics.checkNotNull(o1Var2);
                if (o1Var2.H(this.p()) != this) {
                    if (o1Var != null || o1Var.N() != this.p()) {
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
            arrayList.add(Integer.valueOf(((k1) it.next()).p()));
        }
        return CollectionsKt.toIntArray(arrayList);
    }

    public int hashCode() {
        int iP = p() * 31;
        String strT = t();
        int iHashCode = iP + (strT != null ? strT.hashCode() : 0);
        for (e1 e1Var : l()) {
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
        for (String str : k().keySet()) {
            int iHashCode4 = ((iHashCode * 31) + str.hashCode()) * 31;
            b0 b0Var = k().get(str);
            iHashCode = iHashCode4 + (b0Var != null ? b0Var.hashCode() : 0);
        }
        return iHashCode;
    }

    @Nullable
    public final x j(int id) {
        x xVar = this.actions.f() ? null : (x) this.actions.e(id);
        if (xVar != null) {
            return xVar;
        }
        o1 o1Var = this.parent;
        if (o1Var != null) {
            return o1Var.j(id);
        }
        return null;
    }

    @NotNull
    public final Map<String, b0> k() {
        return MapsKt.toMap(this.impl.k());
    }

    @NotNull
    public String o() {
        String strQ = q();
        return strQ == null ? String.valueOf(p()) : strQ;
    }

    public final int p() {
        return this.impl.getId();
    }

    @NotNull
    /* JADX INFO: renamed from: r, reason: from getter */
    public final String getNavigatorName() {
        return this.navigatorName;
    }

    @Nullable
    /* JADX INFO: renamed from: s, reason: from getter */
    public final o1 getParent() {
        return this.parent;
    }

    @Nullable
    public final String t() {
        return this.impl.getRoute();
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append("(");
        if (q() == null) {
            sb.append("0x");
            sb.append(Integer.toHexString(p()));
        } else {
            sb.append(q());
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

    public final boolean u(@NotNull String route, @Nullable Bundle arguments) {
        Intrinsics.checkNotNullParameter(route, "route");
        return this.impl.r(route, arguments);
    }

    @Nullable
    public b v(@NotNull i1 navDeepLinkRequest) {
        Intrinsics.checkNotNullParameter(navDeepLinkRequest, "navDeepLinkRequest");
        return this.impl.s(navDeepLinkRequest);
    }

    @Nullable
    public final b w(@NotNull String route) {
        Intrinsics.checkNotNullParameter(route, "route");
        return this.impl.t(route);
    }

    public void x(@NotNull Context context, @NotNull AttributeSet attrs) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attrs, a.Navigator);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainAttributes, "obtainAttributes(...)");
        D(typedArrayObtainAttributes.getString(a.Navigator_route));
        if (typedArrayObtainAttributes.hasValue(a.Navigator_android_id)) {
            z(typedArrayObtainAttributes.getResourceId(a.Navigator_android_id, 0));
            A(INSTANCE.d(new h(context), p()));
        }
        this.label = typedArrayObtainAttributes.getText(a.Navigator_android_label);
        Unit unit = Unit.INSTANCE;
        typedArrayObtainAttributes.recycle();
    }

    public final void y(int actionId, @NotNull x action) {
        Intrinsics.checkNotNullParameter(action, f.KEY_TRACK_ACTION);
        if (E()) {
            if (actionId == 0) {
                throw new IllegalArgumentException("Cannot have an action with actionId 0");
            }
            this.actions.k(actionId, action);
        } else {
            throw new UnsupportedOperationException("Cannot add action " + actionId + " to " + this + " as it does not support actions, indicating that it is a terminal destination in your navigation graph and will never trigger actions.");
        }
    }

    public final void z(int i) {
        this.impl.u(i);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public k1(@NotNull l2<? extends k1> l2Var) {
        this(m2.INSTANCE.a(l2Var.getClass()));
        Intrinsics.checkNotNullParameter(l2Var, "navigator");
    }
}
