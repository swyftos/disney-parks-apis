package com.disney.wdpro.fnb.commons.geolocation;

import android.location.Location;
import androidx.lifecycle.m0;
import androidx.lifecycle.r1;
import com.disney.id.android.lightbox.LightboxActivity;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.disney.wdpro.fnb.commons.geolocation.model.ContentModel;
import com.disney.wdpro.fnb.commons.geolocation.model.Coordinates;
import com.disney.wdpro.fnb.commons.geolocation.model.LocationValidatorParams;
import fv.j;
import gv.c;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mv.d;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0003\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001VJ;\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ/\u0010\u000e\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\t¢\u0006\u0004\b\u0014\u0010\u0015JC\u0010\u001c\u001a\u00020\t2\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00020\u00162\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00022\b\b\u0002\u0010\u001b\u001a\u00020\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\t¢\u0006\u0004\b\u001e\u0010\u0015J\u0015\u0010!\u001a\u00020\t2\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\t¢\u0006\u0004\b#\u0010\u0015J\r\u0010$\u001a\u00020\t¢\u0006\u0004\b$\u0010\u0015J\u0015\u0010&\u001a\u00020\t2\u0006\u0010%\u001a\u00020\u0017¢\u0006\u0004\b&\u0010'J\u0015\u0010*\u001a\u00020\t2\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b*\u0010+J\u0015\u0010,\u001a\u00020\t2\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b,\u0010+J\u0015\u0010-\u001a\u00020\t2\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b-\u0010+J\u0015\u0010.\u001a\u00020\t2\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b.\u0010+J\u0015\u0010/\u001a\u00020\t2\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b/\u0010+J\u0015\u00100\u001a\u00020\t2\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b0\u0010+J\u001d\u00103\u001a\u00020\t2\u0006\u0010)\u001a\u00020(2\u0006\u00102\u001a\u000201¢\u0006\u0004\b3\u00104J#\u00106\u001a\u00020\t2\b\u00105\u001a\u0004\u0018\u00010\u00102\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b6\u00107J\u001b\u0010;\u001a\u00020:2\n\b\u0002\u00109\u001a\u0004\u0018\u000108H\u0002¢\u0006\u0004\b;\u0010<J1\u0010C\u001a\u00020\u00022\b\u0010>\u001a\u0004\u0018\u00010=2\u000e\u0010@\u001a\n\u0012\u0004\u0012\u00020=\u0018\u00010?2\u0006\u0010B\u001a\u00020AH\u0002¢\u0006\u0004\bC\u0010DJ\u000f\u0010E\u001a\u00020\tH\u0002¢\u0006\u0004\bE\u0010\u0015J\u000f\u0010F\u001a\u00020:H\u0002¢\u0006\u0004\bF\u0010GJ/\u0010I\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010H\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0002H\u0002¢\u0006\u0004\bI\u0010JJ\u000f\u0010K\u001a\u00020\tH\u0002¢\u0006\u0004\bK\u0010\u0015J\u000f\u0010L\u001a\u00020\tH\u0002¢\u0006\u0004\bL\u0010\u0015R\u001a\u0010N\u001a\b\u0012\u0004\u0012\u00020:0M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u0018\u0010P\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u0017\u0010U\u001a\b\u0012\u0004\u0012\u00020:0R8F¢\u0006\u0006\u001a\u0004\bS\u0010T¨\u0006W"}, d2 = {"Lcom/disney/wdpro/fnb/commons/geolocation/b;", "Landroidx/lifecycle/r1;", "", "coarseLocationEnabled", "needToHandlePreciseLocation", "Lcom/disney/wdpro/fnb/commons/geolocation/model/LocationValidatorParams;", UXProxyConstants.FlowControl.PARAMS_KEY, "dispatchLocationDisabledOnly", "dispatchPreciseLocationOnly", "", "T", "(ZZLcom/disney/wdpro/fnb/commons/geolocation/model/LocationValidatorParams;ZZ)V", "minSdKForPreciseLocation", "preciseLocationDisabled", "V", "(ZZZLcom/disney/wdpro/fnb/commons/geolocation/model/LocationValidatorParams;)V", "Landroid/location/Location;", "location", "K", "(Landroid/location/Location;)V", "E", "()V", "", "", "permissions", "backgroundLocationEnabled", "pushNotificationsEnabled", "permissionRequestForPreciseLocation", "L", "(Ljava/util/Map;ZZZZ)V", "c0", "Lfv/j;", LightboxActivity.PAGE_EXTRA, "a0", "(Lfv/j;)V", "Y", "d0", "alertMessage", "e0", "(Ljava/lang/String;)V", "", "throwable", "Q", "(Ljava/lang/Throwable;)V", "O", "R", "P", "N", "S", "Lgv/b;", UXProxyConstants.Telemetry.RESULT_KEY, "M", "(Ljava/lang/Throwable;Lgv/b;)V", "userLocation", "F", "(Landroid/location/Location;Lcom/disney/wdpro/fnb/commons/geolocation/model/LocationValidatorParams;)V", "", "distanceToCoordinates", "Lcom/disney/wdpro/fnb/commons/geolocation/b$a;", "W", "(Ljava/lang/Float;)Lcom/disney/wdpro/fnb/commons/geolocation/b$a;", "Lcom/disney/wdpro/fnb/commons/geolocation/model/Coordinates;", "currentLocation", "", "listOfCoordinates", "", "distanceInMeters", "J", "(Lcom/disney/wdpro/fnb/commons/geolocation/model/Coordinates;Ljava/util/List;I)Z", "I", "H", "()Lcom/disney/wdpro/fnb/commons/geolocation/b$a;", "preciseLocationEnabled", "f0", "(ZZZZ)V", "Z", "b0", "Lto/b;", "locationEventsMutableLiveData", "Lto/b;", "locationParams", "Lcom/disney/wdpro/fnb/commons/geolocation/model/LocationValidatorParams;", "Landroidx/lifecycle/m0;", "G", "()Landroidx/lifecycle/m0;", "locationEventsLiveData", "a", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLocationValidatorViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocationValidatorViewModel.kt\ncom/disney/wdpro/fnb/commons/geolocation/LocationValidatorViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,394:1\n1761#2,3:395\n*S KotlinDebug\n*F\n+ 1 LocationValidatorViewModel.kt\ncom/disney/wdpro/fnb/commons/geolocation/LocationValidatorViewModel\n*L\n127#1:395,3\n*E\n"})
public final class b extends r1 {
    private final to.b<a> locationEventsMutableLiveData;
    private LocationValidatorParams locationParams;

    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\r\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\r\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/fnb/commons/geolocation/b$a;", "", "<init>", "()V", "e", "m", "g", "h", "d", "f", "a", "j", "i", "k", "l", "c", "b", "Lcom/disney/wdpro/fnb/commons/geolocation/b$a$a;", "Lcom/disney/wdpro/fnb/commons/geolocation/b$a$b;", "Lcom/disney/wdpro/fnb/commons/geolocation/b$a$c;", "Lcom/disney/wdpro/fnb/commons/geolocation/b$a$d;", "Lcom/disney/wdpro/fnb/commons/geolocation/b$a$e;", "Lcom/disney/wdpro/fnb/commons/geolocation/b$a$f;", "Lcom/disney/wdpro/fnb/commons/geolocation/b$a$g;", "Lcom/disney/wdpro/fnb/commons/geolocation/b$a$h;", "Lcom/disney/wdpro/fnb/commons/geolocation/b$a$i;", "Lcom/disney/wdpro/fnb/commons/geolocation/b$a$j;", "Lcom/disney/wdpro/fnb/commons/geolocation/b$a$k;", "Lcom/disney/wdpro/fnb/commons/geolocation/b$a$l;", "Lcom/disney/wdpro/fnb/commons/geolocation/b$a$m;", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class a {

        /* JADX INFO: renamed from: com.disney.wdpro.fnb.commons.geolocation.b$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/fnb/commons/geolocation/b$a$a;", "Lcom/disney/wdpro/fnb/commons/geolocation/b$a;", "Lcom/disney/wdpro/fnb/commons/geolocation/model/ContentModel;", "overrideContent", "<init>", "(Lcom/disney/wdpro/fnb/commons/geolocation/model/ContentModel;)V", "Lcom/disney/wdpro/fnb/commons/geolocation/model/ContentModel;", "a", "()Lcom/disney/wdpro/fnb/commons/geolocation/model/ContentModel;", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class C0052a extends a {
            private final ContentModel overrideContent;

            public C0052a(ContentModel contentModel) {
                super(null);
                this.overrideContent = contentModel;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final ContentModel getOverrideContent() {
                return this.overrideContent;
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.fnb.commons.geolocation.b$a$b, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/disney/wdpro/fnb/commons/geolocation/b$a$b;", "Lcom/disney/wdpro/fnb/commons/geolocation/b$a;", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class C0053b extends a {
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/fnb/commons/geolocation/b$a$c;", "Lcom/disney/wdpro/fnb/commons/geolocation/b$a;", "<init>", "()V", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class c extends a {
            public static final c INSTANCE = new c();

            private c() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/fnb/commons/geolocation/b$a$d;", "Lcom/disney/wdpro/fnb/commons/geolocation/b$a;", "<init>", "()V", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class d extends a {
            public static final d INSTANCE = new d();

            private d() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/disney/wdpro/fnb/commons/geolocation/b$a$e;", "Lcom/disney/wdpro/fnb/commons/geolocation/b$a;", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class e extends a {
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/fnb/commons/geolocation/b$a$f;", "Lcom/disney/wdpro/fnb/commons/geolocation/b$a;", "<init>", "()V", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class f extends a {
            public static final f INSTANCE = new f();

            private f() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/fnb/commons/geolocation/b$a$g;", "Lcom/disney/wdpro/fnb/commons/geolocation/b$a;", "Lcom/disney/wdpro/fnb/commons/geolocation/model/ContentModel;", "overrideContent", "Lcom/disney/wdpro/fnb/commons/geolocation/model/ContentModel;", "a", "()Lcom/disney/wdpro/fnb/commons/geolocation/model/ContentModel;", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class g extends a {
            public final ContentModel a() {
                throw null;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/fnb/commons/geolocation/b$a$h;", "Lcom/disney/wdpro/fnb/commons/geolocation/b$a;", "<init>", "()V", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class h extends a {
            public static final h INSTANCE = new h();

            private h() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/fnb/commons/geolocation/b$a$i;", "Lcom/disney/wdpro/fnb/commons/geolocation/b$a;", "<init>", "()V", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class i extends a {
            public static final i INSTANCE = new i();

            private i() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/fnb/commons/geolocation/b$a$j;", "Lcom/disney/wdpro/fnb/commons/geolocation/b$a;", "Lcom/disney/wdpro/fnb/commons/geolocation/model/ContentModel;", "overrideContent", "Lcom/disney/wdpro/fnb/commons/geolocation/model/ContentModel;", "a", "()Lcom/disney/wdpro/fnb/commons/geolocation/model/ContentModel;", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class j extends a {
            public final ContentModel a() {
                throw null;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/fnb/commons/geolocation/b$a$k;", "Lcom/disney/wdpro/fnb/commons/geolocation/b$a;", "<init>", "()V", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class k extends a {
            public static final k INSTANCE = new k();

            private k() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/fnb/commons/geolocation/b$a$l;", "Lcom/disney/wdpro/fnb/commons/geolocation/b$a;", "<init>", "()V", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class l extends a {
            public static final l INSTANCE = new l();

            private l() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/fnb/commons/geolocation/b$a$m;", "Lcom/disney/wdpro/fnb/commons/geolocation/b$a;", "Lcom/disney/wdpro/fnb/commons/geolocation/model/ContentModel;", "overrideContent", "Lcom/disney/wdpro/fnb/commons/geolocation/model/ContentModel;", "b", "()Lcom/disney/wdpro/fnb/commons/geolocation/model/ContentModel;", "", "distanceToCoordinates", "Ljava/lang/Float;", "a", "()Ljava/lang/Float;", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class m extends a {
            public final Float a() {
                throw null;
            }

            public final ContentModel b() {
                throw null;
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.fnb.commons.geolocation.b$b, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class C0054b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[j.values().length];
            try {
                iArr[j.LOCATION_SERVICES_DISABLED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private final void F(Location userLocation, LocationValidatorParams params) {
        if (userLocation == null || params == null) {
            this.locationEventsMutableLiveData.setValue(a.d.INSTANCE);
            return;
        }
        Coordinates coordinatesF = hv.a.f(userLocation);
        if (J(coordinatesF, params.g(), params.getDistanceInMeter())) {
            new Throwable();
            throw null;
        }
        this.locationEventsMutableLiveData.setValue(W(hv.a.c(coordinatesF, params.g())));
    }

    private final a H() {
        LocationValidatorParams locationValidatorParams = this.locationParams;
        return (locationValidatorParams != null ? locationValidatorParams.getLaunchType() : null) == c.LOCATION_SERVICES ? a.c.INSTANCE : a.f.INSTANCE;
    }

    private final void I() {
        to.b<a> bVar = this.locationEventsMutableLiveData;
        LocationValidatorParams locationValidatorParams = this.locationParams;
        bVar.setValue((locationValidatorParams != null ? locationValidatorParams.getLaunchType() : null) == c.LOCATION_SERVICES ? a.c.INSTANCE : a.h.INSTANCE);
    }

    private final boolean J(Coordinates currentLocation, List<Coordinates> listOfCoordinates, int distanceInMeters) {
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
            if (hv.a.e(currentLocation, (Coordinates) it.next(), Integer.valueOf(distanceInMeters))) {
                return true;
            }
        }
        return false;
    }

    public static /* synthetic */ void U(b bVar, boolean z, boolean z2, LocationValidatorParams locationValidatorParams, boolean z3, boolean z4, int i, Object obj) {
        if ((i & 8) != 0) {
            z3 = false;
        }
        if ((i & 16) != 0) {
            z4 = false;
        }
        bVar.T(z, z2, locationValidatorParams, z3, z4);
    }

    private final a W(Float distanceToCoordinates) {
        new Throwable();
        throw null;
    }

    static /* synthetic */ a X(b bVar, Float f, int i, Object obj) {
        if ((i & 1) != 0) {
            f = null;
        }
        return bVar.W(f);
    }

    private final void Z() {
        LocationValidatorParams locationValidatorParams = this.locationParams;
        Pair<String, Map<String, String>> pairA = hv.a.a(locationValidatorParams != null ? locationValidatorParams.a() : null, su.a.ACTION_DISMISS);
        String str = (String) pairA.component1();
        if (str != null && str.length() != 0) {
            throw null;
        }
    }

    private final void b0() {
        LocationValidatorParams locationValidatorParams = this.locationParams;
        Pair<String, Map<String, String>> pairA = hv.a.a(locationValidatorParams != null ? locationValidatorParams.a() : null, su.a.ACTION_DISMISS_LOCATION_REMINDER);
        String str = (String) pairA.component1();
        if (str != null && str.length() != 0) {
            throw null;
        }
    }

    private final void f0(boolean backgroundLocationEnabled, boolean coarseLocationEnabled, boolean preciseLocationEnabled, boolean pushNotificationsEnabled) {
        LocationValidatorParams locationValidatorParams = this.locationParams;
        Pair<String, Map<String, String>> pairA = hv.a.a(locationValidatorParams != null ? locationValidatorParams.a() : null, su.a.ACTION_USER_SETTINGS);
        String str = (String) pairA.component1();
        if (str != null && str.length() != 0) {
            throw null;
        }
    }

    public final void E() {
        this.locationEventsMutableLiveData.setValue(X(this, null, 1, null));
    }

    public final m0<a> G() {
        return this.locationEventsMutableLiveData;
    }

    public final void K(Location location) {
        LocationValidatorParams locationValidatorParams = this.locationParams;
        Coordinates coordinatesOverride = locationValidatorParams != null ? locationValidatorParams.getCoordinatesOverride() : null;
        if (coordinatesOverride != null) {
            location = d.a(coordinatesOverride);
        }
        F(location, this.locationParams);
    }

    public final void L(Map<String, Boolean> permissions, boolean minSdKForPreciseLocation, boolean backgroundLocationEnabled, boolean pushNotificationsEnabled, boolean permissionRequestForPreciseLocation) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Boolean bool = permissions.get("android.permission.ACCESS_FINE_LOCATION");
        Boolean bool2 = Boolean.TRUE;
        boolean zAreEqual = Intrinsics.areEqual(bool, bool2);
        boolean zAreEqual2 = Intrinsics.areEqual(permissions.get("android.permission.ACCESS_COARSE_LOCATION"), bool2);
        f0(backgroundLocationEnabled, zAreEqual2, minSdKForPreciseLocation && zAreEqual && zAreEqual2, pushNotificationsEnabled);
        if (zAreEqual) {
            I();
            return;
        }
        if (zAreEqual2) {
            if (minSdKForPreciseLocation) {
                T(zAreEqual2, true, this.locationParams, true, permissionRequestForPreciseLocation);
            }
        } else {
            to.b<a> bVar = this.locationEventsMutableLiveData;
            LocationValidatorParams locationValidatorParams = this.locationParams;
            bVar.setValue(new a.C0052a(hv.a.d(locationValidatorParams != null ? locationValidatorParams.b() : null, gv.a.APP_SETTINGS_DIALOG)));
        }
    }

    public final void M(Throwable throwable, gv.b result) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        Intrinsics.checkNotNullParameter(result, UXProxyConstants.Telemetry.RESULT_KEY);
        throw null;
    }

    public final void N(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        throw null;
    }

    public final void O(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        throw null;
    }

    public final void P(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        throw null;
    }

    public final void Q(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        throw null;
    }

    public final void R(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        throw null;
    }

    public final void S(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        throw null;
    }

    public final void T(boolean coarseLocationEnabled, boolean needToHandlePreciseLocation, LocationValidatorParams params, boolean dispatchLocationDisabledOnly, boolean dispatchPreciseLocationOnly) {
        a aVarH;
        this.locationParams = params;
        to.b<a> bVar = this.locationEventsMutableLiveData;
        if (params == null) {
            aVarH = a.d.INSTANCE;
        } else {
            if (needToHandlePreciseLocation) {
                new Throwable();
                throw null;
            }
            if (!coarseLocationEnabled) {
                new Throwable();
                throw null;
            }
            aVarH = H();
        }
        bVar.setValue(aVarH);
    }

    public final void V(boolean minSdKForPreciseLocation, boolean coarseLocationEnabled, boolean preciseLocationDisabled, LocationValidatorParams params) {
        a aVar;
        this.locationParams = params;
        to.b<a> bVar = this.locationEventsMutableLiveData;
        if (!minSdKForPreciseLocation) {
            aVar = a.k.INSTANCE;
        } else if (!coarseLocationEnabled) {
            aVar = a.i.INSTANCE;
        } else {
            if (preciseLocationDisabled) {
                new Throwable();
                throw null;
            }
            aVar = a.l.INSTANCE;
        }
        bVar.setValue(aVar);
    }

    public final void Y() {
        LocationValidatorParams locationValidatorParams = this.locationParams;
        Pair<String, Map<String, String>> pairA = hv.a.a(locationValidatorParams != null ? locationValidatorParams.a() : null, su.a.ACTION_CLOSE);
        String str = (String) pairA.component1();
        if (str != null && str.length() != 0) {
            throw null;
        }
    }

    public final void a0(j page) {
        Intrinsics.checkNotNullParameter(page, LightboxActivity.PAGE_EXTRA);
        if (C0054b.$EnumSwitchMapping$0[page.ordinal()] == 1) {
            b0();
        } else {
            Z();
        }
    }

    public final void c0() {
        LocationValidatorParams locationValidatorParams = this.locationParams;
        Pair<String, Map<String, String>> pairA = hv.a.a(locationValidatorParams != null ? locationValidatorParams.a() : null, su.a.ACTION_OPEN_SETTINGS);
        String str = (String) pairA.component1();
        if (str != null && str.length() != 0) {
            throw null;
        }
    }

    public final void d0() {
        LocationValidatorParams locationValidatorParams = this.locationParams;
        Pair<String, Map<String, String>> pairA = hv.a.a(locationValidatorParams != null ? locationValidatorParams.a() : null, su.a.STATE_LOCATION_REMINDER);
        String str = (String) pairA.component1();
        if (str != null && str.length() != 0) {
            throw null;
        }
    }

    public final void e0(String alertMessage) {
        Intrinsics.checkNotNullParameter(alertMessage, "alertMessage");
        LocationValidatorParams locationValidatorParams = this.locationParams;
        Pair<String, Map<String, String>> pairA = hv.a.a(locationValidatorParams != null ? locationValidatorParams.a() : null, su.a.STATE_TOO_FAR_AWAY);
        String str = (String) pairA.component1();
        if (str != null && str.length() != 0) {
            throw null;
        }
    }
}
