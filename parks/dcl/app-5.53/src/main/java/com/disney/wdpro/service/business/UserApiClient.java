package com.disney.wdpro.service.business;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.midichlorian.CacheContextModifier;
import com.disney.wdpro.midichlorian.annotations.CacheEvict;
import com.disney.wdpro.midichlorian.annotations.Cacheable;
import com.disney.wdpro.service.model.Affiliations;
import com.disney.wdpro.service.model.Avatar;
import com.disney.wdpro.service.model.CompactProfile;
import com.disney.wdpro.service.model.ManagedGuestAffiliation;
import java.io.IOException;
import java.util.EnumSet;
import java.util.List;
import kotlin.Metadata;
import org.json.JSONException;

/* JADX INFO: compiled from: UserApiClient.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002J\u0019\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H'¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0003H'¢\u0006\u0004\b\u0006\u0010\tJ)\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0003H'¢\u0006\u0004\b\f\u0010\rJ)\u0010\u0011\u001a\u00020\u00102\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000eH&¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\n2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0003H'¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u0003H'¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/service/business/UserApiClient;", "Lcom/disney/wdpro/midichlorian/CacheContextModifier;", "", "", "swid", "Lcom/disney/wdpro/service/model/Affiliations;", "getAffiliations", "(Ljava/lang/String;)Lcom/disney/wdpro/service/model/Affiliations;", "site", "(Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/service/model/Affiliations;", "", "Lcom/disney/wdpro/service/model/ManagedGuestAffiliation;", "getManagedGuestsAffiliations", "(Ljava/lang/String;Ljava/lang/String;)Ljava/util/List;", "", "jwt", "Lcom/disney/wdpro/service/model/CompactProfile;", "getCompactProfile", "(Ljava/lang/String;[Ljava/lang/String;)Lcom/disney/wdpro/service/model/CompactProfile;", "Ljava/util/EnumSet;", "Lcom/disney/wdpro/service/model/Affiliations$Affiliation$AffiliationType;", "getAffiliationsSummaryCompact", "(Ljava/lang/String;)Ljava/util/EnumSet;", "destination", "Lcom/disney/wdpro/service/model/Avatar;", "getAllAvatars", "(Ljava/lang/String;)Ljava/util/List;", "avatarId", "", "updateAvatar", "(Ljava/lang/String;Ljava/lang/String;)V", "profile-services_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface UserApiClient extends CacheContextModifier<UserApiClient> {
    @Cacheable
    Affiliations getAffiliations(String swid) throws IOException;

    @Cacheable
    Affiliations getAffiliations(String swid, String site) throws IOException;

    EnumSet<Affiliations.Affiliation.AffiliationType> getAffiliationsSummaryCompact(String swid) throws IOException;

    @Cacheable
    List<Avatar> getAllAvatars(String destination) throws IOException;

    CompactProfile getCompactProfile(String swid, String[] jwt) throws IOException;

    @Cacheable
    List<ManagedGuestAffiliation> getManagedGuestsAffiliations(String swid, String site) throws IOException;

    @CacheEvict
    void updateAvatar(String swid, String avatarId) throws JSONException, IOException;
}
