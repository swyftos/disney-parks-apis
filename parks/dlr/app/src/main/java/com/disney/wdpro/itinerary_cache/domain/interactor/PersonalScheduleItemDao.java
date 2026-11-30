package com.disney.wdpro.itinerary_cache.domain.interactor;

import com.disney.wdpro.itinerary_cache.model.entity.EntityStatus;
import com.disney.wdpro.itinerary_cache.model.entity.PersonalScheduleItemEntity;
import com.disney.wdpro.itinerary_cache.model.wrapper.PersonalScheduleItemWrapper;
import com.disney.wdpro.itinerary_cache.security.SecurityStringWrapper;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public interface PersonalScheduleItemDao {
    List<PersonalScheduleItemWrapper> getAllPersonalSchedules(SecurityStringWrapper securityStringWrapper, EntityStatus entityStatus);

    PersonalScheduleItemWrapper getPersonalSchedule(SecurityStringWrapper securityStringWrapper, SecurityStringWrapper securityStringWrapper2, EntityStatus entityStatus);

    void insertPersonalScheduleItemEntity(PersonalScheduleItemEntity personalScheduleItemEntity);
}
