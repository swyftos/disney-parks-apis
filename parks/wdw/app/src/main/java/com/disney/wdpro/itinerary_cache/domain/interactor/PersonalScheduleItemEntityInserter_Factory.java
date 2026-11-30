package com.disney.wdpro.itinerary_cache.domain.interactor;

/* JADX INFO: loaded from: classes5.dex */
public final class PersonalScheduleItemEntityInserter_Factory implements jm0.e<PersonalScheduleItemEntityInserter> {
    private final jm0.j<GuestDao> guestDaoProvider;
    private final jm0.j<PersonalScheduleItemDao> personalScheduleItemDaoProvider;

    private PersonalScheduleItemEntityInserter_Factory(jm0.j<GuestDao> jVar, jm0.j<PersonalScheduleItemDao> jVar2) {
        this.guestDaoProvider = jVar;
        this.personalScheduleItemDaoProvider = jVar2;
    }

    public static PersonalScheduleItemEntityInserter_Factory create(jm0.j<GuestDao> jVar, jm0.j<PersonalScheduleItemDao> jVar2) {
        return new PersonalScheduleItemEntityInserter_Factory(jVar, jVar2);
    }

    public static PersonalScheduleItemEntityInserter newInstance(GuestDao guestDao, PersonalScheduleItemDao personalScheduleItemDao) {
        return new PersonalScheduleItemEntityInserter(guestDao, personalScheduleItemDao);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PersonalScheduleItemEntityInserter m58get() {
        return newInstance((GuestDao) this.guestDaoProvider.get(), (PersonalScheduleItemDao) this.personalScheduleItemDaoProvider.get());
    }
}
