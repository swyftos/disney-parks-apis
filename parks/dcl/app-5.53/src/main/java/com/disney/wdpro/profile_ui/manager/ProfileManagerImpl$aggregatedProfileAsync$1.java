package com.disney.wdpro.profile_ui.manager;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.Guest;
import com.disney.wdpro.service.model.CompactProfile;
import com.disney.wdpro.service.model.Profile;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.SingleSource;
import io.reactivex.schedulers.Schedulers;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: ProfileManagerImpl.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a*\u0012\u000e\b\u0001\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002 \u0003*\u0014\u0012\u000e\b\u0001\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0018\u00010\u00010\u00012\u0006\u0010\u0004\u001a\u00020\u0002H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "Lio/reactivex/SingleSource;", "Lcom/disney/wdpro/service/model/Profile;", "kotlin.jvm.PlatformType", Guest.PROFILE, "invoke"}, k = 3, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
final class ProfileManagerImpl$aggregatedProfileAsync$1 extends Lambda implements Function1<Profile, SingleSource<? extends Profile>> {
    final /* synthetic */ ProfileManagerImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ProfileManagerImpl$aggregatedProfileAsync$1(ProfileManagerImpl profileManagerImpl) {
        super(1);
        this.this$0 = profileManagerImpl;
    }

    public final SingleSource<? extends Profile> invoke(final Profile profile) {
        Intrinsics.checkNotNullParameter(profile, Guest.PROFILE);
        final ProfileManagerImpl profileManagerImpl = this.this$0;
        return Single.create(new SingleOnSubscribe() { // from class: com.disney.wdpro.profile_ui.manager.ProfileManagerImpl$aggregatedProfileAsync$1$$ExternalSyntheticLambda0
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter singleEmitter) throws InterruptedException {
                ProfileManagerImpl$aggregatedProfileAsync$1.invoke$lambda$2(profileManagerImpl, profile, singleEmitter);
            }
        }).subscribeOn(Schedulers.single());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$2(ProfileManagerImpl profileManagerImpl, Profile profile, SingleEmitter singleEmitter) throws InterruptedException {
        Intrinsics.checkNotNullParameter(profileManagerImpl, "this$0");
        Intrinsics.checkNotNullParameter(profile, "$profile");
        Intrinsics.checkNotNullParameter(singleEmitter, "emitter");
        String userSwid = profileManagerImpl.authenticationManager.getUserSwid();
        Unit unit = null;
        if (userSwid != null) {
            CompactProfile compactProfileFetchAndCacheProfile = profileManagerImpl.fetchAndCacheProfile(userSwid);
            if (compactProfileFetchAndCacheProfile != null) {
                singleEmitter.onSuccess(profileManagerImpl.mergeWithCompactProfile(profile, compactProfileFetchAndCacheProfile));
                unit = Unit.INSTANCE;
            }
            if (unit == null) {
                singleEmitter.onError(new RuntimeException("Can't fetch aggregate profile"));
            }
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            singleEmitter.onError(new RuntimeException("Can't get user swid, to fetch aggregate profile"));
        }
    }
}
