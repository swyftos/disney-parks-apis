package com.disney.wdpro.itinerary_cache.model.transfomer;

import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class PersonalScheduleItemWrapperTransformer_Factory implements tk0.e<PersonalScheduleItemWrapperTransformer> {
    private final j<GuestWrapperTransformer> guestWrapperTransformerProvider;

    private PersonalScheduleItemWrapperTransformer_Factory(j<GuestWrapperTransformer> jVar) {
        this.guestWrapperTransformerProvider = jVar;
    }

    public static PersonalScheduleItemWrapperTransformer_Factory create(j<GuestWrapperTransformer> jVar) {
        return new PersonalScheduleItemWrapperTransformer_Factory(jVar);
    }

    public static PersonalScheduleItemWrapperTransformer newInstance(GuestWrapperTransformer guestWrapperTransformer) {
        return new PersonalScheduleItemWrapperTransformer(guestWrapperTransformer);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PersonalScheduleItemWrapperTransformer m77get() {
        return newInstance((GuestWrapperTransformer) this.guestWrapperTransformerProvider.get());
    }
}
