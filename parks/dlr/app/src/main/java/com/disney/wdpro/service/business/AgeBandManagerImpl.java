package com.disney.wdpro.service.business;

import com.disney.wdpro.service.model.AgeBand;
import java.util.Objects;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/service/business/AgeBandManagerImpl;", "Lcom/disney/wdpro/service/business/AgeBandManager;", "Lcom/disney/wdpro/commons/policy/a;", "ageBandPolicy", "<init>", "(Lcom/disney/wdpro/commons/policy/a;)V", "Lcom/disney/wdpro/commons/policy/a$a$e;", "sharedAge", "", "isTeen", "(Lcom/disney/wdpro/commons/policy/a$a$e;)Z", "Lcom/disney/wdpro/service/model/AgeBand;", "ageBand", "validate", "(Lcom/disney/wdpro/service/model/AgeBand;)Lcom/disney/wdpro/service/model/AgeBand;", "Lcom/disney/wdpro/commons/policy/a;", "Companion", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AgeBandManagerImpl implements AgeBandManager {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final IntRange TEEN_AGE_RANGE_LIMIT = new IntRange(13, 17);

    @NotNull
    private final com.disney.wdpro.commons.policy.a ageBandPolicy;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/service/business/AgeBandManagerImpl$Companion;", "", "<init>", "()V", "TEEN_AGE_RANGE_LIMIT", "Lkotlin/ranges/IntRange;", "getTEEN_AGE_RANGE_LIMIT", "()Lkotlin/ranges/IntRange;", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final IntRange getTEEN_AGE_RANGE_LIMIT() {
            return AgeBandManagerImpl.TEEN_AGE_RANGE_LIMIT;
        }

        private Companion() {
        }
    }

    @Inject
    public AgeBandManagerImpl(@NotNull com.disney.wdpro.commons.policy.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "ageBandPolicy");
        this.ageBandPolicy = aVar;
    }

    private final boolean isTeen(com.disney.wdpro.commons.policy.a.a.e sharedAge) {
        Integer numB;
        sharedAge.a();
        sharedAge.b();
        IntRange intRange = TEEN_AGE_RANGE_LIMIT;
        Integer numA = sharedAge.a();
        return numA != null && intRange.contains(numA.intValue()) && (numB = sharedAge.b()) != null && intRange.contains(numB.intValue());
    }

    @Override // com.disney.wdpro.service.business.AgeBandManager
    @NotNull
    public AgeBand validate(@Nullable AgeBand ageBand) {
        com.disney.wdpro.commons.policy.a.a aVarA = this.ageBandPolicy.a();
        AgeBand ageBand2 = (ageBand == AgeBand.ADULT && (aVarA instanceof com.disney.wdpro.commons.policy.a.a.e) && isTeen((com.disney.wdpro.commons.policy.a.a.e) aVarA)) ? AgeBand.TEEN : ageBand;
        Objects.toString(ageBand);
        Objects.toString(ageBand2);
        return ageBand2 == null ? AgeBand.UNKNOWN : ageBand2;
    }
}
