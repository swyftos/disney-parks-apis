package com.disney.wdpro.ma.das.domain.repositories.facility;

import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.ma.support.facility.MAFacilityRepository;
import com.disney.wdpro.ma.support.facility.model.MAFacility;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import js.m;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import qm.n;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\t\u0018\u0000 \u00182\u00020\u0001:\u0002\u0019\u0018B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\u000b\u001a\u00020\n*\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\r\u001a\u00020\nH\u0086@¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\n0\u00112\u0006\u0010\r\u001a\u00020\nH\u0000¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0016R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0017¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/das/domain/repositories/facility/HkdlDasFacilityLookup;", "", "Lcom/disney/wdpro/ma/support/facility/MAFacilityRepository;", "facilityRepository", "Ljs/m;", "legacyFacilityRepository", "Lqm/n;", "crashHelper", "<init>", "(Lcom/disney/wdpro/ma/support/facility/MAFacilityRepository;Ljs/m;Lqm/n;)V", "", "baseExperienceId", "(Ljava/lang/String;)Ljava/lang/String;", "facilityId", "Lcom/disney/wdpro/ma/das/domain/repositories/facility/HkdlDasFacilityLookup$ResolvedFacility;", "resolve", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "candidateDbIds$ma_das_domain_release", "(Ljava/lang/String;)Ljava/util/List;", "candidateDbIds", "Lcom/disney/wdpro/ma/support/facility/MAFacilityRepository;", "Ljs/m;", "Lqm/n;", "Companion", "ResolvedFacility", "ma-das-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHkdlDasFacilityLookup.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HkdlDasFacilityLookup.kt\ncom/disney/wdpro/ma/das/domain/repositories/facility/HkdlDasFacilityLookup\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,90:1\n1#2:91\n1563#3:92\n1634#3,3:93\n1563#3:96\n1634#3,3:97\n*S KotlinDebug\n*F\n+ 1 HkdlDasFacilityLookup.kt\ncom/disney/wdpro/ma/das/domain/repositories/facility/HkdlDasFacilityLookup\n*L\n84#1:92\n84#1:93,3\n80#1:96\n80#1:97,3\n*E\n"})
public final class HkdlDasFacilityLookup {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final String DESTINATION_KEY = ";destination=";

    @Deprecated
    public static final String ENTITY_TYPE_KEY = ";entityType=";

    @Deprecated
    public static final String HKDL_DESTINATION = "hkdl";
    private static final List<String> HKDL_ENTITY_TYPES;
    private final n crashHelper;
    private final MAFacilityRepository facilityRepository;
    private final m legacyFacilityRepository;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u001f\u0010\b\u001a\u0010\u0012\f\u0012\n \n*\u0004\u0018\u00010\u00050\u00050\t¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/ma/das/domain/repositories/facility/HkdlDasFacilityLookup$Companion;", "", "<init>", "()V", "HKDL_DESTINATION", "", "ENTITY_TYPE_KEY", "DESTINATION_KEY", "HKDL_ENTITY_TYPES", "", "kotlin.jvm.PlatformType", "getHKDL_ENTITY_TYPES", "()Ljava/util/List;", "ma-das-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final List<String> getHKDL_ENTITY_TYPES() {
            return HkdlDasFacilityLookup.HKDL_ENTITY_TYPES;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/das/domain/repositories/facility/HkdlDasFacilityLookup$ResolvedFacility;", "", "facility", "Lcom/disney/wdpro/ma/support/facility/model/MAFacility;", "facilityType", "", "<init>", "(Lcom/disney/wdpro/ma/support/facility/model/MAFacility;Ljava/lang/String;)V", "getFacility", "()Lcom/disney/wdpro/ma/support/facility/model/MAFacility;", "getFacilityType", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ma-das-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ResolvedFacility {
        private final MAFacility facility;
        private final String facilityType;

        public ResolvedFacility(MAFacility mAFacility, String str) {
            Intrinsics.checkNotNullParameter(mAFacility, "facility");
            Intrinsics.checkNotNullParameter(str, "facilityType");
            this.facility = mAFacility;
            this.facilityType = str;
        }

        public static /* synthetic */ ResolvedFacility copy$default(ResolvedFacility resolvedFacility, MAFacility mAFacility, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                mAFacility = resolvedFacility.facility;
            }
            if ((i & 2) != 0) {
                str = resolvedFacility.facilityType;
            }
            return resolvedFacility.copy(mAFacility, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MAFacility getFacility() {
            return this.facility;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getFacilityType() {
            return this.facilityType;
        }

        public final ResolvedFacility copy(MAFacility facility, String facilityType) {
            Intrinsics.checkNotNullParameter(facility, "facility");
            Intrinsics.checkNotNullParameter(facilityType, "facilityType");
            return new ResolvedFacility(facility, facilityType);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ResolvedFacility)) {
                return false;
            }
            ResolvedFacility resolvedFacility = (ResolvedFacility) other;
            return Intrinsics.areEqual(this.facility, resolvedFacility.facility) && Intrinsics.areEqual(this.facilityType, resolvedFacility.facilityType);
        }

        public final MAFacility getFacility() {
            return this.facility;
        }

        public final String getFacilityType() {
            return this.facilityType;
        }

        public int hashCode() {
            return (this.facility.hashCode() * 31) + this.facilityType.hashCode();
        }

        public String toString() {
            return "ResolvedFacility(facility=" + this.facility + ", facilityType=" + this.facilityType + ")";
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.das.domain.repositories.facility.HkdlDasFacilityLookup$resolve$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.das.domain.repositories.facility.HkdlDasFacilityLookup", f = "HkdlDasFacilityLookup.kt", i = {0, 0, 0}, l = {37}, m = "resolve", n = {"facilityId", "experienceId", "dbId"}, s = {"L$0", "L$1", "L$3"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HkdlDasFacilityLookup.this.resolve(null, this);
        }
    }

    static {
        List listListOf = CollectionsKt.listOf(new Facility.FacilityDataType[]{Facility.FacilityDataType.ENTERTAINMENT, Facility.FacilityDataType.ATTRACTIONS, Facility.FacilityDataType.SHOPPING, Facility.FacilityDataType.DINING});
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listListOf, 10));
        Iterator it = listListOf.iterator();
        while (it.hasNext()) {
            arrayList.add(((Facility.FacilityDataType) it.next()).getType());
        }
        HKDL_ENTITY_TYPES = arrayList;
    }

    @Inject
    public HkdlDasFacilityLookup(MAFacilityRepository mAFacilityRepository, m mVar, n nVar) {
        Intrinsics.checkNotNullParameter(mAFacilityRepository, "facilityRepository");
        Intrinsics.checkNotNullParameter(mVar, "legacyFacilityRepository");
        Intrinsics.checkNotNullParameter(nVar, "crashHelper");
        this.facilityRepository = mAFacilityRepository;
        this.legacyFacilityRepository = mVar;
        this.crashHelper = nVar;
    }

    private final String baseExperienceId(String str) {
        return StringsKt.substringBefore$default(str, ENTITY_TYPE_KEY, (String) null, 2, (Object) null);
    }

    public final List<String> candidateDbIds$ma_das_domain_release(String facilityId) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        List<String> list = HKDL_ENTITY_TYPES;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (String str : list) {
            arrayList.add(baseExperienceId(facilityId) + ENTITY_TYPE_KEY + str + ";destination=hkdl");
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0063  */
    /* JADX WARN: Code duplicated, block: B:19:0x007f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0080  */
    /* JADX WARN: Code duplicated, block: B:25:0x009a  */
    /* JADX WARN: Code duplicated, block: B:27:0x009e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0080 -> B:21:0x0082). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object resolve(java.lang.String r18, kotlin.coroutines.Continuation<? super com.disney.wdpro.ma.das.domain.repositories.facility.HkdlDasFacilityLookup.ResolvedFacility> r19) {
        /*
            Method dump skipped, instruction units count: 261
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.ma.das.domain.repositories.facility.HkdlDasFacilityLookup.resolve(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
