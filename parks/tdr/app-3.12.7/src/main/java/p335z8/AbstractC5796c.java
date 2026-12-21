package p335z8;

import N7.b;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.RecommendFoodsResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.SpotlightResponse;
import jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p296w8.NoticeSmartKeyData;

/* JADX INFO: renamed from: z8.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BaseScreenAction.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\r\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\r\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d¨\u0006\u001e"}, d2 = {"Lz8/c;", "Lv8/a;", "<init>", "()V", "l", "k", "m", "j", "b", "e", "c", "d", "a", "g", "i", "h", "f", "Lz8/c$a;", "Lz8/c$b;", "Lz8/c$c;", "Lz8/c$d;", "Lz8/c$e;", "Lz8/c$f;", "Lz8/c$g;", "Lz8/c$h;", "Lz8/c$i;", "Lz8/c$j;", "Lz8/c$k;", "Lz8/c$l;", "Lz8/c$m;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class AbstractC5796c implements p283v8.a {

    /* JADX INFO: renamed from: z8.c$a */
    /* JADX INFO: compiled from: BaseScreenAction.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lz8/c$a;", "Lz8/c;", "<init>", "()V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a extends AbstractC5796c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f61615a = new a();

        private a() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: z8.c$b, reason: from toString */
    /* JADX INFO: compiled from: BaseScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lz8/c$b;", "Lz8/c;", "LN7/a;", "info", "<init>", "(LN7/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LN7/a;", "()LN7/a;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class DeepLinkInfoFound extends AbstractC5796c {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final N7.a info;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DeepLinkInfoFound(N7.a info) {
            super(null);
            C4448t.f(info, "info");
            this.info = info;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final N7.a getInfo() {
            return this.info;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DeepLinkInfoFound) && C4448t.a(this.info, ((DeepLinkInfoFound) other).info);
        }

        public int hashCode() {
            return this.info.hashCode();
        }

        public String toString() {
            return "DeepLinkInfoFound(info=" + this.info + ")";
        }
    }

    /* JADX INFO: renamed from: z8.c$c, reason: collision with other inner class name and from toString */
    /* JADX INFO: compiled from: BaseScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lz8/c$c;", "Lz8/c;", "LN7/a;", "deepLinkInfo", "<init>", "(LN7/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LN7/a;", "()LN7/a;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class DeepLinkInfoSavedWhenLoginIn extends AbstractC5796c {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final N7.a deepLinkInfo;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DeepLinkInfoSavedWhenLoginIn(N7.a deepLinkInfo) {
            super(null);
            C4448t.f(deepLinkInfo, "deepLinkInfo");
            this.deepLinkInfo = deepLinkInfo;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final N7.a getDeepLinkInfo() {
            return this.deepLinkInfo;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DeepLinkInfoSavedWhenLoginIn) && C4448t.a(this.deepLinkInfo, ((DeepLinkInfoSavedWhenLoginIn) other).deepLinkInfo);
        }

        public int hashCode() {
            return this.deepLinkInfo.hashCode();
        }

        public String toString() {
            return "DeepLinkInfoSavedWhenLoginIn(deepLinkInfo=" + this.deepLinkInfo + ")";
        }
    }

    /* JADX INFO: renamed from: z8.c$d */
    /* JADX INFO: compiled from: BaseScreenAction.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lz8/c$d;", "Lz8/c;", "<init>", "()V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d extends AbstractC5796c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f61618a = new d();

        private d() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: z8.c$e, reason: from toString */
    /* JADX INFO: compiled from: BaseScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lz8/c$e;", "Lz8/c;", "LN7/b;", "result", "<init>", "(LN7/b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LN7/b;", "()LN7/b;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class DeepLinkStartServiceResultFound extends AbstractC5796c {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final b result;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DeepLinkStartServiceResultFound(b result) {
            super(null);
            C4448t.f(result, "result");
            this.result = result;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final b getResult() {
            return this.result;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DeepLinkStartServiceResultFound) && C4448t.a(this.result, ((DeepLinkStartServiceResultFound) other).result);
        }

        public int hashCode() {
            return this.result.hashCode();
        }

        public String toString() {
            return "DeepLinkStartServiceResultFound(result=" + this.result + ")";
        }
    }

    /* JADX INFO: renamed from: z8.c$f */
    /* JADX INFO: compiled from: BaseScreenAction.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lz8/c$f;", "Lz8/c;", "<init>", "()V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class f extends AbstractC5796c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final f f61620a = new f();

        private f() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: z8.c$g */
    /* JADX INFO: compiled from: BaseScreenAction.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lz8/c$g;", "Lz8/c;", "<init>", "()V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class g extends AbstractC5796c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final g f61621a = new g();

        private g() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: z8.c$h */
    /* JADX INFO: compiled from: BaseScreenAction.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lz8/c$h;", "Lz8/c;", "<init>", "()V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class h extends AbstractC5796c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final h f61622a = new h();

        private h() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: z8.c$i */
    /* JADX INFO: compiled from: BaseScreenAction.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lz8/c$i;", "Lz8/c;", "<init>", "()V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class i extends AbstractC5796c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final i f61623a = new i();

        private i() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: z8.c$j, reason: from toString */
    /* JADX INFO: compiled from: BaseScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lz8/c$j;", "Lz8/c;", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/RecommendFoodsResponse;", "recommendFoodsResponse", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/RecommendFoodsResponse;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/RecommendFoodsResponse;", "getRecommendFoodsResponse", "()Ljp/tokyodisneyresort/portalapp/domain/apis/responses/RecommendFoodsResponse;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class RecommendFoodsGot extends AbstractC5796c {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final RecommendFoodsResponse recommendFoodsResponse;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RecommendFoodsGot(RecommendFoodsResponse recommendFoodsResponse) {
            super(null);
            C4448t.f(recommendFoodsResponse, "recommendFoodsResponse");
            this.recommendFoodsResponse = recommendFoodsResponse;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof RecommendFoodsGot) && C4448t.a(this.recommendFoodsResponse, ((RecommendFoodsGot) other).recommendFoodsResponse);
        }

        public int hashCode() {
            return this.recommendFoodsResponse.hashCode();
        }

        public String toString() {
            return "RecommendFoodsGot(recommendFoodsResponse=" + this.recommendFoodsResponse + ")";
        }
    }

    /* JADX INFO: renamed from: z8.c$k, reason: from toString */
    /* JADX INFO: compiled from: BaseScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lz8/c$k;", "Lz8/c;", "Lw8/v3;", "noticeSmartKeyData", "<init>", "(Lw8/v3;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lw8/v3;", "()Lw8/v3;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class SmartKeyNoticeGot extends AbstractC5796c {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final NoticeSmartKeyData noticeSmartKeyData;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SmartKeyNoticeGot(NoticeSmartKeyData noticeSmartKeyData) {
            super(null);
            C4448t.f(noticeSmartKeyData, "noticeSmartKeyData");
            this.noticeSmartKeyData = noticeSmartKeyData;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final NoticeSmartKeyData getNoticeSmartKeyData() {
            return this.noticeSmartKeyData;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SmartKeyNoticeGot) && C4448t.a(this.noticeSmartKeyData, ((SmartKeyNoticeGot) other).noticeSmartKeyData);
        }

        public int hashCode() {
            return this.noticeSmartKeyData.hashCode();
        }

        public String toString() {
            return "SmartKeyNoticeGot(noticeSmartKeyData=" + this.noticeSmartKeyData + ")";
        }
    }

    /* JADX INFO: renamed from: z8.c$l, reason: from toString */
    /* JADX INFO: compiled from: BaseScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lz8/c$l;", "Lz8/c;", "Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;", "smartKeyServiceData", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;", "()Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class SmartKeyServiceDataGot extends AbstractC5796c {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final SmartKeyRealmObject smartKeyServiceData;

        public SmartKeyServiceDataGot(SmartKeyRealmObject smartKeyRealmObject) {
            super(null);
            this.smartKeyServiceData = smartKeyRealmObject;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final SmartKeyRealmObject getSmartKeyServiceData() {
            return this.smartKeyServiceData;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SmartKeyServiceDataGot) && C4448t.a(this.smartKeyServiceData, ((SmartKeyServiceDataGot) other).smartKeyServiceData);
        }

        public int hashCode() {
            SmartKeyRealmObject smartKeyRealmObject = this.smartKeyServiceData;
            if (smartKeyRealmObject == null) {
                return 0;
            }
            return smartKeyRealmObject.hashCode();
        }

        public String toString() {
            return "SmartKeyServiceDataGot(smartKeyServiceData=" + this.smartKeyServiceData + ")";
        }
    }

    /* JADX INFO: renamed from: z8.c$m, reason: from toString */
    /* JADX INFO: compiled from: BaseScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lz8/c$m;", "Lz8/c;", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/SpotlightResponse;", "spotlightResponse", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/SpotlightResponse;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/SpotlightResponse;", "getSpotlightResponse", "()Ljp/tokyodisneyresort/portalapp/domain/apis/responses/SpotlightResponse;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class SpotlightGot extends AbstractC5796c {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final SpotlightResponse spotlightResponse;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SpotlightGot(SpotlightResponse spotlightResponse) {
            super(null);
            C4448t.f(spotlightResponse, "spotlightResponse");
            this.spotlightResponse = spotlightResponse;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SpotlightGot) && C4448t.a(this.spotlightResponse, ((SpotlightGot) other).spotlightResponse);
        }

        public int hashCode() {
            return this.spotlightResponse.hashCode();
        }

        public String toString() {
            return "SpotlightGot(spotlightResponse=" + this.spotlightResponse + ")";
        }
    }

    public /* synthetic */ AbstractC5796c(C4440k c4440k) {
        this();
    }

    private AbstractC5796c() {
    }
}
