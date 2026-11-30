package com.disney.wdpro.fnb.commons.geolocation;

import android.location.Location;
import androidx.lifecycle.m0;
import androidx.lifecycle.r1;
import com.disney.wdpro.fnb.commons.geolocation.model.ContentModel;
import com.disney.wdpro.fnb.commons.geolocation.model.Coordinates;
import com.disney.wdpro.fnb.commons.geolocation.model.LocationValidatorParams;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0003\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001aB\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J;\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\b¢\u0006\u0004\b\u0010\u0010\u0011J/\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u000f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u000f¢\u0006\u0004\b\u001a\u0010\u001bJC\u0010\"\u001a\u00020\u000f2\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\b0\u001c2\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\b2\u0006\u0010 \u001a\u00020\b2\b\b\u0002\u0010!\u001a\u00020\b¢\u0006\u0004\b\"\u0010#J\r\u0010$\u001a\u00020\u000f¢\u0006\u0004\b$\u0010\u001bJ\u0015\u0010'\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b'\u0010(J\r\u0010)\u001a\u00020\u000f¢\u0006\u0004\b)\u0010\u001bJ\r\u0010*\u001a\u00020\u000f¢\u0006\u0004\b*\u0010\u001bJ\u0015\u0010,\u001a\u00020\u000f2\u0006\u0010+\u001a\u00020\u001d¢\u0006\u0004\b,\u0010-J\u0015\u00100\u001a\u00020\u000f2\u0006\u0010/\u001a\u00020.¢\u0006\u0004\b0\u00101J\u0015\u00102\u001a\u00020\u000f2\u0006\u0010/\u001a\u00020.¢\u0006\u0004\b2\u00101J\u0015\u00103\u001a\u00020\u000f2\u0006\u0010/\u001a\u00020.¢\u0006\u0004\b3\u00101J\u0015\u00104\u001a\u00020\u000f2\u0006\u0010/\u001a\u00020.¢\u0006\u0004\b4\u00101J\u0015\u00105\u001a\u00020\u000f2\u0006\u0010/\u001a\u00020.¢\u0006\u0004\b5\u00101J\u0015\u00106\u001a\u00020\u000f2\u0006\u0010/\u001a\u00020.¢\u0006\u0004\b6\u00101J\u001d\u00109\u001a\u00020\u000f2\u0006\u0010/\u001a\u00020.2\u0006\u00108\u001a\u000207¢\u0006\u0004\b9\u0010:J#\u0010<\u001a\u00020\u000f2\b\u0010;\u001a\u0004\u0018\u00010\u00162\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b<\u0010=J\u001b\u0010A\u001a\u00020@2\n\b\u0002\u0010?\u001a\u0004\u0018\u00010>H\u0002¢\u0006\u0004\bA\u0010BJ1\u0010I\u001a\u00020\b2\b\u0010D\u001a\u0004\u0018\u00010C2\u000e\u0010F\u001a\n\u0012\u0004\u0012\u00020C\u0018\u00010E2\u0006\u0010H\u001a\u00020GH\u0002¢\u0006\u0004\bI\u0010JJ\u000f\u0010K\u001a\u00020\u000fH\u0002¢\u0006\u0004\bK\u0010\u001bJ\u0017\u0010L\u001a\u00020@2\u0006\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\bL\u0010MJ\u0017\u0010N\u001a\u00020@2\u0006\u0010\u000e\u001a\u00020\bH\u0002¢\u0006\u0004\bN\u0010MJ\u000f\u0010O\u001a\u00020@H\u0002¢\u0006\u0004\bO\u0010PJ/\u0010R\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010Q\u001a\u00020\b2\u0006\u0010 \u001a\u00020\bH\u0002¢\u0006\u0004\bR\u0010SJ\u000f\u0010T\u001a\u00020\u000fH\u0002¢\u0006\u0004\bT\u0010\u001bJ\u000f\u0010U\u001a\u00020\u000fH\u0002¢\u0006\u0004\bU\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010VR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010WR\u001a\u0010Y\u001a\b\u0012\u0004\u0012\u00020@0X8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR\u0018\u0010[\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R\u0017\u0010`\u001a\b\u0012\u0004\u0012\u00020@0]8F¢\u0006\u0006\u001a\u0004\b^\u0010_¨\u0006b"}, d2 = {"Lcom/disney/wdpro/fnb/commons/geolocation/p;", "Landroidx/lifecycle/r1;", "Ldp/a;", "analyticsHelper", "Lbq/a;", "breadcrumbs", "<init>", "(Ldp/a;Lbq/a;)V", StringUtils.EMPTY, "coarseLocationEnabled", "needToHandlePreciseLocation", "Lcom/disney/wdpro/fnb/commons/geolocation/model/LocationValidatorParams;", "params", "dispatchLocationDisabledOnly", "dispatchPreciseLocationOnly", StringUtils.EMPTY, "I", "(ZZLcom/disney/wdpro/fnb/commons/geolocation/model/LocationValidatorParams;ZZ)V", "minSdKForPreciseLocation", "preciseLocationDisabled", "K", "(ZZZLcom/disney/wdpro/fnb/commons/geolocation/model/LocationValidatorParams;)V", "Landroid/location/Location;", "location", "z", "(Landroid/location/Location;)V", "r", "()V", StringUtils.EMPTY, StringUtils.EMPTY, "permissions", "backgroundLocationEnabled", "pushNotificationsEnabled", "permissionRequestForPreciseLocation", "A", "(Ljava/util/Map;ZZZZ)V", "S", "Lcom/disney/wdpro/fnb/commons/geolocation/o;", "page", "Q", "(Lcom/disney/wdpro/fnb/commons/geolocation/o;)V", "N", "T", "alertMessage", "U", "(Ljava/lang/String;)V", StringUtils.EMPTY, "throwable", "F", "(Ljava/lang/Throwable;)V", "D", "G", "E", "C", "H", "Lcq/b;", "result", "B", "(Ljava/lang/Throwable;Lcq/b;)V", "userLocation", "s", "(Landroid/location/Location;Lcom/disney/wdpro/fnb/commons/geolocation/model/LocationValidatorParams;)V", StringUtils.EMPTY, "distanceToCoordinates", "Lcom/disney/wdpro/fnb/commons/geolocation/p$a;", "L", "(Ljava/lang/Float;)Lcom/disney/wdpro/fnb/commons/geolocation/p$a;", "Lcom/disney/wdpro/fnb/commons/geolocation/model/Coordinates;", "currentLocation", StringUtils.EMPTY, "listOfCoordinates", StringUtils.EMPTY, "distanceInMeters", "y", "(Lcom/disney/wdpro/fnb/commons/geolocation/model/Coordinates;Ljava/util/List;I)Z", "w", "v", "(Z)Lcom/disney/wdpro/fnb/commons/geolocation/p$a;", "x", "u", "()Lcom/disney/wdpro/fnb/commons/geolocation/p$a;", "preciseLocationEnabled", "V", "(ZZZZ)V", "P", "R", "Ldp/a;", "Lbq/a;", "Lcom/disney/wdpro/commons/livedata/b;", "locationEventsMutableLiveData", "Lcom/disney/wdpro/commons/livedata/b;", "locationParams", "Lcom/disney/wdpro/fnb/commons/geolocation/model/LocationValidatorParams;", "Landroidx/lifecycle/m0;", "t", "()Landroidx/lifecycle/m0;", "locationEventsLiveData", "a", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLocationValidatorViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocationValidatorViewModel.kt\ncom/disney/wdpro/fnb/commons/geolocation/LocationValidatorViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,394:1\n1761#2,3:395\n*S KotlinDebug\n*F\n+ 1 LocationValidatorViewModel.kt\ncom/disney/wdpro/fnb/commons/geolocation/LocationValidatorViewModel\n*L\n127#1:395,3\n*E\n"})
public final class p extends r1 {
    public static final int $stable = 8;

    @NotNull
    private final dp.a analyticsHelper;

    @NotNull
    private final bq.a breadcrumbs;

    @NotNull
    private final com.disney.wdpro.commons.livedata.b<a> locationEventsMutableLiveData;

    @Nullable
    private LocationValidatorParams locationParams;

    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\r\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\r\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/fnb/commons/geolocation/p$a;", StringUtils.EMPTY, "<init>", "()V", "e", "m", "g", "h", "d", "f", "a", "j", "i", "k", "l", "c", "b", "Lcom/disney/wdpro/fnb/commons/geolocation/p$a$a;", "Lcom/disney/wdpro/fnb/commons/geolocation/p$a$b;", "Lcom/disney/wdpro/fnb/commons/geolocation/p$a$c;", "Lcom/disney/wdpro/fnb/commons/geolocation/p$a$d;", "Lcom/disney/wdpro/fnb/commons/geolocation/p$a$e;", "Lcom/disney/wdpro/fnb/commons/geolocation/p$a$f;", "Lcom/disney/wdpro/fnb/commons/geolocation/p$a$g;", "Lcom/disney/wdpro/fnb/commons/geolocation/p$a$h;", "Lcom/disney/wdpro/fnb/commons/geolocation/p$a$i;", "Lcom/disney/wdpro/fnb/commons/geolocation/p$a$j;", "Lcom/disney/wdpro/fnb/commons/geolocation/p$a$k;", "Lcom/disney/wdpro/fnb/commons/geolocation/p$a$l;", "Lcom/disney/wdpro/fnb/commons/geolocation/p$a$m;", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class a {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: com.disney.wdpro.fnb.commons.geolocation.p$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/fnb/commons/geolocation/p$a$a;", "Lcom/disney/wdpro/fnb/commons/geolocation/p$a;", "Lcom/disney/wdpro/fnb/commons/geolocation/model/ContentModel;", "overrideContent", "<init>", "(Lcom/disney/wdpro/fnb/commons/geolocation/model/ContentModel;)V", "Lcom/disney/wdpro/fnb/commons/geolocation/model/ContentModel;", "a", "()Lcom/disney/wdpro/fnb/commons/geolocation/model/ContentModel;", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class C0010a extends a {
            public static final int $stable = 8;

            @Nullable
            private final ContentModel overrideContent;

            public C0010a(@Nullable ContentModel contentModel) {
                super(null);
                this.overrideContent = contentModel;
            }

            @Nullable
            /* JADX INFO: renamed from: a, reason: from getter */
            public final ContentModel getOverrideContent() {
                return this.overrideContent;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/fnb/commons/geolocation/p$a$b;", "Lcom/disney/wdpro/fnb/commons/geolocation/p$a;", "<init>", "()V", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class b extends a {
            public static final int $stable = 0;

            @NotNull
            public static final b INSTANCE = new b();

            private b() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/fnb/commons/geolocation/p$a$c;", "Lcom/disney/wdpro/fnb/commons/geolocation/p$a;", "<init>", "()V", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class c extends a {
            public static final int $stable = 0;

            @NotNull
            public static final c INSTANCE = new c();

            private c() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/fnb/commons/geolocation/p$a$d;", "Lcom/disney/wdpro/fnb/commons/geolocation/p$a;", "<init>", "()V", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class d extends a {
            public static final int $stable = 0;

            @NotNull
            public static final d INSTANCE = new d();

            private d() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/fnb/commons/geolocation/p$a$e;", "Lcom/disney/wdpro/fnb/commons/geolocation/p$a;", "<init>", "()V", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class e extends a {
            public static final int $stable = 0;

            @NotNull
            public static final e INSTANCE = new e();

            private e() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/fnb/commons/geolocation/p$a$f;", "Lcom/disney/wdpro/fnb/commons/geolocation/p$a;", "<init>", "()V", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class f extends a {
            public static final int $stable = 0;

            @NotNull
            public static final f INSTANCE = new f();

            private f() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/fnb/commons/geolocation/p$a$g;", "Lcom/disney/wdpro/fnb/commons/geolocation/p$a;", "Lcom/disney/wdpro/fnb/commons/geolocation/model/ContentModel;", "overrideContent", "<init>", "(Lcom/disney/wdpro/fnb/commons/geolocation/model/ContentModel;)V", "Lcom/disney/wdpro/fnb/commons/geolocation/model/ContentModel;", "a", "()Lcom/disney/wdpro/fnb/commons/geolocation/model/ContentModel;", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class g extends a {
            public static final int $stable = 8;

            @Nullable
            private final ContentModel overrideContent;

            public g(@Nullable ContentModel contentModel) {
                super(null);
                this.overrideContent = contentModel;
            }

            @Nullable
            /* JADX INFO: renamed from: a, reason: from getter */
            public final ContentModel getOverrideContent() {
                return this.overrideContent;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/fnb/commons/geolocation/p$a$h;", "Lcom/disney/wdpro/fnb/commons/geolocation/p$a;", "<init>", "()V", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class h extends a {
            public static final int $stable = 0;

            @NotNull
            public static final h INSTANCE = new h();

            private h() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/fnb/commons/geolocation/p$a$i;", "Lcom/disney/wdpro/fnb/commons/geolocation/p$a;", "<init>", "()V", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class i extends a {
            public static final int $stable = 0;

            @NotNull
            public static final i INSTANCE = new i();

            private i() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/fnb/commons/geolocation/p$a$j;", "Lcom/disney/wdpro/fnb/commons/geolocation/p$a;", "Lcom/disney/wdpro/fnb/commons/geolocation/model/ContentModel;", "overrideContent", "<init>", "(Lcom/disney/wdpro/fnb/commons/geolocation/model/ContentModel;)V", "Lcom/disney/wdpro/fnb/commons/geolocation/model/ContentModel;", "a", "()Lcom/disney/wdpro/fnb/commons/geolocation/model/ContentModel;", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class j extends a {
            public static final int $stable = 8;

            @Nullable
            private final ContentModel overrideContent;

            public j(@Nullable ContentModel contentModel) {
                super(null);
                this.overrideContent = contentModel;
            }

            @Nullable
            /* JADX INFO: renamed from: a, reason: from getter */
            public final ContentModel getOverrideContent() {
                return this.overrideContent;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/fnb/commons/geolocation/p$a$k;", "Lcom/disney/wdpro/fnb/commons/geolocation/p$a;", "<init>", "()V", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class k extends a {
            public static final int $stable = 0;

            @NotNull
            public static final k INSTANCE = new k();

            private k() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/fnb/commons/geolocation/p$a$l;", "Lcom/disney/wdpro/fnb/commons/geolocation/p$a;", "<init>", "()V", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class l extends a {
            public static final int $stable = 0;

            @NotNull
            public static final l INSTANCE = new l();

            private l() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/fnb/commons/geolocation/p$a$m;", "Lcom/disney/wdpro/fnb/commons/geolocation/p$a;", "Lcom/disney/wdpro/fnb/commons/geolocation/model/ContentModel;", "overrideContent", StringUtils.EMPTY, "distanceToCoordinates", "<init>", "(Lcom/disney/wdpro/fnb/commons/geolocation/model/ContentModel;Ljava/lang/Float;)V", "Lcom/disney/wdpro/fnb/commons/geolocation/model/ContentModel;", "b", "()Lcom/disney/wdpro/fnb/commons/geolocation/model/ContentModel;", "Ljava/lang/Float;", "a", "()Ljava/lang/Float;", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class m extends a {
            public static final int $stable = 8;

            @Nullable
            private final Float distanceToCoordinates;

            @Nullable
            private final ContentModel overrideContent;

            public m(@Nullable ContentModel contentModel, @Nullable Float f) {
                super(null);
                this.overrideContent = contentModel;
                this.distanceToCoordinates = f;
            }

            @Nullable
            /* JADX INFO: renamed from: a, reason: from getter */
            public final Float getDistanceToCoordinates() {
                return this.distanceToCoordinates;
            }

            @Nullable
            /* JADX INFO: renamed from: b, reason: from getter */
            public final ContentModel getOverrideContent() {
                return this.overrideContent;
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[o.values().length];
            try {
                iArr[o.LOCATION_SERVICES_DISABLED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public p(@NotNull dp.a aVar, @NotNull bq.a aVar2) {
        Intrinsics.checkNotNullParameter(aVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(aVar2, "breadcrumbs");
        this.analyticsHelper = aVar;
        this.breadcrumbs = aVar2;
        this.locationEventsMutableLiveData = new com.disney.wdpro.commons.livedata.b<>();
    }

    public static /* synthetic */ void J(p pVar, boolean z, boolean z2, LocationValidatorParams locationValidatorParams, boolean z3, boolean z4, int i, Object obj) {
        if ((i & 8) != 0) {
            z3 = false;
        }
        if ((i & 16) != 0) {
            z4 = false;
        }
        pVar.I(z, z2, locationValidatorParams, z3, z4);
    }

    private final a L(Float distanceToCoordinates) {
        this.breadcrumbs.g(new Throwable());
        LocationValidatorParams locationValidatorParams = this.locationParams;
        return new a.m(dq.a.d(locationValidatorParams != null ? locationValidatorParams.b() : null, cq.a.TOO_FAR), distanceToCoordinates);
    }

    static /* synthetic */ a M(p pVar, Float f, int i, Object obj) {
        if ((i & 1) != 0) {
            f = null;
        }
        return pVar.L(f);
    }

    private final void P() {
        LocationValidatorParams locationValidatorParams = this.locationParams;
        Pair<String, Map<String, String>> pairA = dq.a.a(locationValidatorParams != null ? locationValidatorParams.a() : null, dp.c.ACTION_DISMISS);
        String str = (String) pairA.component1();
        Map<String, String> map = (Map) pairA.component2();
        if (str == null || str.length() == 0) {
            return;
        }
        this.analyticsHelper.h(str, map);
    }

    private final void R() {
        LocationValidatorParams locationValidatorParams = this.locationParams;
        Pair<String, Map<String, String>> pairA = dq.a.a(locationValidatorParams != null ? locationValidatorParams.a() : null, dp.c.ACTION_DISMISS_LOCATION_REMINDER);
        String str = (String) pairA.component1();
        Map<String, String> map = (Map) pairA.component2();
        if (str == null || str.length() == 0) {
            return;
        }
        this.analyticsHelper.i(str, map);
    }

    private final void V(boolean backgroundLocationEnabled, boolean coarseLocationEnabled, boolean preciseLocationEnabled, boolean pushNotificationsEnabled) {
        LocationValidatorParams locationValidatorParams = this.locationParams;
        Pair<String, Map<String, String>> pairA = dq.a.a(locationValidatorParams != null ? locationValidatorParams.a() : null, dp.c.ACTION_USER_SETTINGS);
        String str = (String) pairA.component1();
        Map<String, String> map = (Map) pairA.component2();
        if (str == null || str.length() == 0) {
            return;
        }
        this.analyticsHelper.k(str, map, backgroundLocationEnabled, coarseLocationEnabled, preciseLocationEnabled, pushNotificationsEnabled);
    }

    private final void s(Location userLocation, LocationValidatorParams params) {
        a aVarL;
        if (userLocation == null || params == null) {
            this.locationEventsMutableLiveData.setValue(a.d.INSTANCE);
            return;
        }
        Coordinates coordinatesF = dq.a.f(userLocation);
        if (y(coordinatesF, params.f(), params.getDistanceInMeter())) {
            this.breadcrumbs.e(new Throwable());
            aVarL = a.e.INSTANCE;
        } else {
            aVarL = L(dq.a.c(coordinatesF, params.f()));
        }
        this.locationEventsMutableLiveData.setValue(aVarL);
    }

    private final a u() {
        LocationValidatorParams locationValidatorParams = this.locationParams;
        return (locationValidatorParams != null ? locationValidatorParams.getLaunchType() : null) == cq.c.LOCATION_SERVICES ? a.c.INSTANCE : a.f.INSTANCE;
    }

    private final a v(boolean dispatchLocationDisabledOnly) {
        LocationValidatorParams locationValidatorParams = this.locationParams;
        if ((locationValidatorParams != null ? locationValidatorParams.getLaunchType() : null) == cq.c.LOCATION_SERVICES && dispatchLocationDisabledOnly) {
            return a.b.INSTANCE;
        }
        LocationValidatorParams locationValidatorParams2 = this.locationParams;
        return new a.g(dq.a.d(locationValidatorParams2 != null ? locationValidatorParams2.b() : null, cq.a.LOCATION_DISABLED));
    }

    private final void w() {
        com.disney.wdpro.commons.livedata.b<a> bVar = this.locationEventsMutableLiveData;
        LocationValidatorParams locationValidatorParams = this.locationParams;
        bVar.setValue((locationValidatorParams != null ? locationValidatorParams.getLaunchType() : null) == cq.c.LOCATION_SERVICES ? a.c.INSTANCE : a.h.INSTANCE);
    }

    private final a x(boolean dispatchPreciseLocationOnly) {
        LocationValidatorParams locationValidatorParams = this.locationParams;
        if ((locationValidatorParams != null ? locationValidatorParams.getLaunchType() : null) == cq.c.LOCATION_SERVICES && dispatchPreciseLocationOnly) {
            return a.b.INSTANCE;
        }
        LocationValidatorParams locationValidatorParams2 = this.locationParams;
        return new a.j(dq.a.d(locationValidatorParams2 != null ? locationValidatorParams2.b() : null, cq.a.PRECISE_LOCATION));
    }

    private final boolean y(Coordinates currentLocation, List<Coordinates> listOfCoordinates, int distanceInMeters) {
        List<Coordinates> list;
        if (currentLocation == null || (list = listOfCoordinates) == null || list.isEmpty() || distanceInMeters == -1) {
            return false;
        }
        List<Coordinates> list2 = listOfCoordinates;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return false;
        }
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            if (dq.a.e(currentLocation, (Coordinates) it.next(), Integer.valueOf(distanceInMeters))) {
                return true;
            }
        }
        return false;
    }

    public final void A(@NotNull Map<String, Boolean> permissions, boolean minSdKForPreciseLocation, boolean backgroundLocationEnabled, boolean pushNotificationsEnabled, boolean permissionRequestForPreciseLocation) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Boolean bool = permissions.get("android.permission.ACCESS_FINE_LOCATION");
        Boolean bool2 = Boolean.TRUE;
        boolean zAreEqual = Intrinsics.areEqual(bool, bool2);
        boolean zAreEqual2 = Intrinsics.areEqual(permissions.get("android.permission.ACCESS_COARSE_LOCATION"), bool2);
        V(backgroundLocationEnabled, zAreEqual2, minSdKForPreciseLocation && zAreEqual && zAreEqual2, pushNotificationsEnabled);
        if (zAreEqual) {
            w();
            return;
        }
        if (zAreEqual2) {
            if (minSdKForPreciseLocation) {
                I(zAreEqual2, true, this.locationParams, true, permissionRequestForPreciseLocation);
            }
        } else {
            com.disney.wdpro.commons.livedata.b<a> bVar = this.locationEventsMutableLiveData;
            LocationValidatorParams locationValidatorParams = this.locationParams;
            bVar.setValue(new a.C0010a(dq.a.d(locationValidatorParams != null ? locationValidatorParams.b() : null, cq.a.APP_SETTINGS_DIALOG)));
        }
    }

    public final void B(@NotNull Throwable throwable, @NotNull cq.b result) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        Intrinsics.checkNotNullParameter(result, "result");
        this.breadcrumbs.b(throwable, result);
    }

    public final void C(@NotNull Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        this.breadcrumbs.c(throwable);
    }

    public final void D(@NotNull Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        this.breadcrumbs.h(throwable);
    }

    public final void E(@NotNull Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        this.breadcrumbs.i(throwable);
    }

    public final void F(@NotNull Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        this.breadcrumbs.l(throwable);
        this.breadcrumbs.m(throwable);
    }

    public final void G(@NotNull Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        this.breadcrumbs.n(throwable);
    }

    public final void H(@NotNull Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        this.breadcrumbs.o(throwable);
    }

    public final void I(boolean coarseLocationEnabled, boolean needToHandlePreciseLocation, @Nullable LocationValidatorParams params, boolean dispatchLocationDisabledOnly, boolean dispatchPreciseLocationOnly) {
        a aVarU;
        this.locationParams = params;
        com.disney.wdpro.commons.livedata.b<a> bVar = this.locationEventsMutableLiveData;
        if (params == null) {
            aVarU = a.d.INSTANCE;
        } else if (needToHandlePreciseLocation) {
            this.breadcrumbs.j(new Throwable());
            aVarU = x(dispatchPreciseLocationOnly);
        } else if (coarseLocationEnabled) {
            aVarU = u();
        } else {
            this.breadcrumbs.f(new Throwable());
            aVarU = v(dispatchLocationDisabledOnly);
        }
        bVar.setValue(aVarU);
    }

    public final void K(boolean minSdKForPreciseLocation, boolean coarseLocationEnabled, boolean preciseLocationDisabled, @Nullable LocationValidatorParams params) {
        Object jVar;
        this.locationParams = params;
        com.disney.wdpro.commons.livedata.b<a> bVar = this.locationEventsMutableLiveData;
        if (!minSdKForPreciseLocation) {
            jVar = a.k.INSTANCE;
        } else if (!coarseLocationEnabled) {
            jVar = a.i.INSTANCE;
        } else if (preciseLocationDisabled) {
            this.breadcrumbs.j(new Throwable());
            LocationValidatorParams locationValidatorParams = this.locationParams;
            jVar = new a.j(dq.a.d(locationValidatorParams != null ? locationValidatorParams.b() : null, cq.a.PRECISE_LOCATION));
        } else {
            jVar = a.l.INSTANCE;
        }
        bVar.setValue(jVar);
    }

    public final void N() {
        LocationValidatorParams locationValidatorParams = this.locationParams;
        Pair<String, Map<String, String>> pairA = dq.a.a(locationValidatorParams != null ? locationValidatorParams.a() : null, dp.c.ACTION_CLOSE);
        String str = (String) pairA.component1();
        Map<String, String> map = (Map) pairA.component2();
        if (str == null || str.length() == 0) {
            return;
        }
        this.analyticsHelper.g(str, map);
    }

    public final void Q(@NotNull o page) {
        Intrinsics.checkNotNullParameter(page, "page");
        if (b.$EnumSwitchMapping$0[page.ordinal()] == 1) {
            R();
        } else {
            P();
        }
    }

    public final void S() {
        LocationValidatorParams locationValidatorParams = this.locationParams;
        Pair<String, Map<String, String>> pairA = dq.a.a(locationValidatorParams != null ? locationValidatorParams.a() : null, dp.c.ACTION_OPEN_SETTINGS);
        String str = (String) pairA.component1();
        Map<String, String> map = (Map) pairA.component2();
        if (str == null || str.length() == 0) {
            return;
        }
        this.analyticsHelper.j(str, map);
    }

    public final void T() {
        LocationValidatorParams locationValidatorParams = this.locationParams;
        Pair<String, Map<String, String>> pairA = dq.a.a(locationValidatorParams != null ? locationValidatorParams.a() : null, dp.c.STATE_LOCATION_REMINDER);
        String str = (String) pairA.component1();
        Map<String, String> map = (Map) pairA.component2();
        if (str == null || str.length() == 0) {
            return;
        }
        this.analyticsHelper.l(str, map);
    }

    public final void U(@NotNull String alertMessage) {
        Intrinsics.checkNotNullParameter(alertMessage, "alertMessage");
        LocationValidatorParams locationValidatorParams = this.locationParams;
        Pair<String, Map<String, String>> pairA = dq.a.a(locationValidatorParams != null ? locationValidatorParams.a() : null, dp.c.STATE_TOO_FAR_AWAY);
        String str = (String) pairA.component1();
        Map<String, String> map = (Map) pairA.component2();
        if (str == null || str.length() == 0) {
            return;
        }
        this.analyticsHelper.n(str, map, alertMessage);
    }

    public final void r() {
        this.locationEventsMutableLiveData.setValue(M(this, null, 1, null));
    }

    @NotNull
    public final m0<a> t() {
        return this.locationEventsMutableLiveData;
    }

    public final void z(@Nullable Location location) {
        LocationValidatorParams locationValidatorParams = this.locationParams;
        Coordinates coordinatesOverride = locationValidatorParams != null ? locationValidatorParams.getCoordinatesOverride() : null;
        if (coordinatesOverride != null) {
            location = com.disney.wdpro.fnb.commons.util.i.a(coordinatesOverride);
        }
        s(location, this.locationParams);
    }
}
