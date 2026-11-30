package com.disney.wdpro.eservices_ui.olci.data.repository;

import com.disney.wdpro.eservices_ui.olci.data.datasource.local.checkin.CheckInLocalDataSource;
import com.disney.wdpro.eservices_ui.olci.data.datasource.local.content.CheckInStaticCopiesLocalDataSource;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.GeneralInfo;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.ResortMessagingData;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.RoomCheckInDetails;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.CheckInAllCopies;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.CheckInStaticCopies;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.ResortMessagingCopies;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.ResortMessagingDetailCopies;
import com.disney.wdpro.eservices_ui.olci.domain.CheckInData;
import com.disney.wdpro.eservices_ui.olci.domain.repository.ResortMessagingRepository;
import com.disney.wdpro.eservices_ui.olci.utils.OlciAnalyticsUtils;
import java.io.IOException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u0004\u0018\u00010\tH\u0096@¢\u0006\u0002\u0010\nJ\b\u0010\u000b\u001a\u00020\fH\u0016J\u001c\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/repository/ResortMessagingRepositoryImpl;", "Lcom/disney/wdpro/eservices_ui/olci/domain/repository/ResortMessagingRepository;", "checkInLocalDataSource", "Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/checkin/CheckInLocalDataSource;", "checkInStaticCopiesLocalDataSource", "Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/content/CheckInStaticCopiesLocalDataSource;", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/checkin/CheckInLocalDataSource;Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/content/CheckInStaticCopiesLocalDataSource;)V", "fetchScreenInfo", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/ResortMessagingData;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isAlreadySaved", "", "saveInfo", "", OlciAnalyticsUtils.NOTIFICATIONS_KEY_EMAIL_VALUE, "", OlciAnalyticsUtils.MOBILE_KEY, "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nResortMessagingRepositoryImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ResortMessagingRepositoryImpl.kt\ncom/disney/wdpro/eservices_ui/olci/data/repository/ResortMessagingRepositoryImpl\n+ 2 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,45:1\n434#2:46\n507#2,5:47\n*S KotlinDebug\n*F\n+ 1 ResortMessagingRepositoryImpl.kt\ncom/disney/wdpro/eservices_ui/olci/data/repository/ResortMessagingRepositoryImpl\n*L\n31#1:46\n31#1:47,5\n*E\n"})
public final class ResortMessagingRepositoryImpl implements ResortMessagingRepository {
    public static final int $stable = 0;

    @NotNull
    private final CheckInLocalDataSource checkInLocalDataSource;

    @NotNull
    private final CheckInStaticCopiesLocalDataSource checkInStaticCopiesLocalDataSource;

    @Inject
    public ResortMessagingRepositoryImpl(@NotNull CheckInLocalDataSource checkInLocalDataSource, @NotNull CheckInStaticCopiesLocalDataSource checkInStaticCopiesLocalDataSource) {
        Intrinsics.checkNotNullParameter(checkInLocalDataSource, "checkInLocalDataSource");
        Intrinsics.checkNotNullParameter(checkInStaticCopiesLocalDataSource, "checkInStaticCopiesLocalDataSource");
        this.checkInLocalDataSource = checkInLocalDataSource;
        this.checkInStaticCopiesLocalDataSource = checkInStaticCopiesLocalDataSource;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.domain.repository.ResortMessagingRepository
    @Nullable
    public Object fetchScreenInfo(@NotNull Continuation<? super ResortMessagingData> continuation) throws IOException {
        String mobileNotification;
        GeneralInfo generalInfo;
        CheckInAllCopies strings;
        ResortMessagingCopies resortMessaging;
        CheckInStaticCopies checkInStaticCopies = this.checkInStaticCopiesLocalDataSource.getCheckInStaticCopies();
        String string = null;
        ResortMessagingDetailCopies detailView = (checkInStaticCopies == null || (strings = checkInStaticCopies.getStrings()) == null || (resortMessaging = strings.getResortMessaging()) == null) ? null : resortMessaging.getDetailView();
        RoomCheckInDetails roomCheckInDetailsFetchRoomCheckInDetails = this.checkInLocalDataSource.fetchRoomCheckInDetails();
        String notificationsTermsConditions = (roomCheckInDetailsFetchRoomCheckInDetails == null || (generalInfo = roomCheckInDetailsFetchRoomCheckInDetails.getGeneralInfo()) == null) ? null : generalInfo.getNotificationsTermsConditions();
        if (notificationsTermsConditions == null) {
            notificationsTermsConditions = "";
        }
        String str = notificationsTermsConditions;
        CheckInData checkInDataFetchCheckInData = this.checkInLocalDataSource.fetchCheckInData();
        String emailNotification = checkInDataFetchCheckInData != null ? checkInDataFetchCheckInData.getEmailNotification() : null;
        String strFetchEmailPreselection = this.checkInLocalDataSource.fetchEmailPreselection();
        String mdxEmail = this.checkInLocalDataSource.getMdxEmail();
        CheckInData checkInDataFetchCheckInData2 = this.checkInLocalDataSource.fetchCheckInData();
        if (checkInDataFetchCheckInData2 != null && (mobileNotification = checkInDataFetchCheckInData2.getMobileNotification()) != null) {
            StringBuilder sb = new StringBuilder();
            int length = mobileNotification.length();
            for (int i = 0; i < length; i++) {
                char cCharAt = mobileNotification.charAt(i);
                if (Character.isDigit(cCharAt)) {
                    sb.append(cCharAt);
                }
            }
            string = sb.toString();
        }
        return new ResortMessagingData(emailNotification, mdxEmail, strFetchEmailPreselection, string, detailView, this.checkInLocalDataSource.isOlciEdition(), str);
    }

    @Override // com.disney.wdpro.eservices_ui.olci.domain.repository.ResortMessagingRepository
    public boolean isAlreadySaved() {
        return this.checkInLocalDataSource.isNotificationValueSavedByUser();
    }

    @Override // com.disney.wdpro.eservices_ui.olci.domain.repository.ResortMessagingRepository
    public void saveInfo(@Nullable String email, @Nullable String mobile) {
        CheckInLocalDataSource checkInLocalDataSource = this.checkInLocalDataSource;
        if (email == null) {
            email = "";
        }
        checkInLocalDataSource.setNotificationEmail(email);
        CheckInLocalDataSource checkInLocalDataSource2 = this.checkInLocalDataSource;
        if (mobile == null) {
            mobile = "";
        }
        checkInLocalDataSource2.setNotificationMobile(mobile);
        this.checkInLocalDataSource.setNotificationValueByUser(true);
    }
}
