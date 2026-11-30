package com.disney.wdpro.itinerary_cache.domain.interactor;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class PersonalScheduleItemEntityInserter_Factory implements tk0.e<PersonalScheduleItemEntityInserter> {
    private final tk0.j<GuestDao> guestDaoProvider;
    private final tk0.j<PersonalScheduleItemDao> personalScheduleItemDaoProvider;

    private PersonalScheduleItemEntityInserter_Factory(tk0.j<GuestDao> jVar, tk0.j<PersonalScheduleItemDao> jVar2) {
        this.guestDaoProvider = jVar;
        this.personalScheduleItemDaoProvider = jVar2;
    }

    public static PersonalScheduleItemEntityInserter_Factory create(tk0.j<GuestDao> jVar, tk0.j<PersonalScheduleItemDao> jVar2) {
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
