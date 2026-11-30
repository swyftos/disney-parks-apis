package com.disney.wdpro.facility.business;

import android.support.v4.media.session.MediaControllerCompat$MediaControllerImplApi21$ExtraBinderRequestResultReceiver$;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.facility.dto.BlockOutLocationDTO;
import com.disney.wdpro.facility.dto.ScheduleDTO;
import com.disney.wdpro.facility.i18n.DisneyLocale;
import com.disney.wdpro.facility.model.FacilityEnvironment;
import com.disney.wdpro.httpclient.Decoder;
import com.disney.wdpro.httpclient.HttpApiClient;
import com.disney.wdpro.httpclient.OAuthApiClient;
import com.disney.wdpro.httpclient.ServerError;
import com.disney.wdpro.httpclient.UnSuccessStatusException;
import com.google.android.exoplayer2.source.rtsp.RtspHeaders;
import com.google.common.base.Preconditions;
import com.google.common.io.Closeables;
import com.google.gson.Gson;
import com.google.gson.JsonParseException;
import com.google.gson.stream.JsonReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.Type;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class ScheduleApiStreamClientImpl implements ScheduleApiClient {
    private static final String CHILD_SCHEDULES = "childSchedules";
    private static final String END_DATE_PARAM = "endDate";
    private static final String FILTERS_PARAM = "filters";
    private static final String HEADER_CACHE_KEY = "Cache-Control";
    private static final String REGION_PARAM = "region";
    private static final String START_DATE_PARAM = "startDate";
    private FacilityEnvironment environment;
    private ScheduleParserHandler handler;
    private OAuthApiClient httpApiClient;
    private DisneyLocale locale;
    private Time time;

    private static class BlockOutCalendarDTO {
        private List<BlockOutLocationDTO> locations;

        private BlockOutCalendarDTO() {
        }
    }

    private class QueryStringInvalidException extends UnSuccessStatusException {
        public QueryStringInvalidException(int i, String str, Object obj) {
            super(i, str, obj);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean handleQueryStringInvalidException(String str, String str2, String str3, String str4, String str5, boolean z) throws IOException {
            ServerError serverError;
            if (400 != getStatusCode() || (serverError = (ServerError) getServiceError()) == null || serverError.getErrors().isEmpty()) {
                return false;
            }
            MediaControllerCompat$MediaControllerImplApi21$ExtraBinderRequestResultReceiver$.ExternalSyntheticThrowCCEIfNotNull0.m(serverError.getErrors().get(0));
            throw null;
        }
    }

    private static final class ScheduleDecoder extends Decoder.FileDecoder {
        private String blockOutEndDate;
        private boolean deleteFutureDate;
        private String endDate;
        private Gson gson = new Gson();
        private ScheduleParserHandler handler;
        private String startDate;

        public ScheduleDecoder(ScheduleParserHandler scheduleParserHandler, String str, String str2, String str3, boolean z) {
            this.handler = scheduleParserHandler;
            this.startDate = str;
            this.endDate = str2;
            this.deleteFutureDate = z;
            this.blockOutEndDate = str3;
        }

        @Override // com.disney.wdpro.httpclient.Decoder.FileDecoder
        public Object decodeFile(File file, Type type) throws Throwable {
            JsonReader jsonReader;
            System.currentTimeMillis();
            JsonReader jsonReader2 = null;
            try {
                this.handler.onPreParsing(this.startDate, this.endDate, this.blockOutEndDate, this.deleteFutureDate);
                this.handler.onStartParsing();
                jsonReader = new JsonReader(new FileReader(file));
                try {
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        if ("activities".equals(jsonReader.nextName())) {
                            jsonReader.beginArray();
                            while (jsonReader.hasNext()) {
                                this.handler.onSchedule((ScheduleDTO) this.gson.fromJson(jsonReader, ScheduleDTO.class));
                            }
                            jsonReader.endArray();
                        } else {
                            jsonReader.skipValue();
                        }
                    }
                    this.handler.applyChanges();
                    jsonReader.endObject();
                } catch (IOException unused) {
                } catch (Throwable th) {
                    th = th;
                    jsonReader2 = jsonReader;
                    Closeables.close(jsonReader2, true);
                    throw th;
                }
            } catch (IOException unused2) {
                jsonReader = null;
            } catch (Throwable th2) {
                th = th2;
            }
            Closeables.close(jsonReader, true);
            System.currentTimeMillis();
            return null;
        }
    }

    public interface ScheduleParserHandler {
        void applyChanges();

        void onBlockout(BlockOutLocationDTO blockOutLocationDTO);

        void onComplete();

        void onPreParsing(String str, String str2, String str3, boolean z);

        void onSchedule(ScheduleDTO scheduleDTO);

        void onStartParsing();
    }

    @Inject
    public ScheduleApiStreamClientImpl(OAuthApiClient oAuthApiClient, ScheduleParserHandler scheduleParserHandler, FacilityEnvironment facilityEnvironment, Time time, DisneyLocale disneyLocale) {
        this.httpApiClient = (OAuthApiClient) Preconditions.checkNotNull(oAuthApiClient);
        this.environment = (FacilityEnvironment) Preconditions.checkNotNull(facilityEnvironment);
        this.handler = (ScheduleParserHandler) Preconditions.checkNotNull(scheduleParserHandler);
        this.time = (Time) Preconditions.checkNotNull(time);
        this.locale = (DisneyLocale) Preconditions.checkNotNull(disneyLocale);
    }

    private void fetchBlockOutDates(String str, String str2) throws IOException {
        try {
            storeBlockoutsInSchedulesTable((BlockOutCalendarDTO) this.httpApiClient.get(this.environment.getServiceBaseUrl(), BlockOutCalendarDTO.class).withPublicAuthentication().appendEncodedPath("mobile-service/public/finder/calendar").appendEncodedPath(str).withParam(RtspHeaders.DATE, str2).withParam("mode", "month").withParam("region", this.locale.getRegion()).acceptsJson().execute().getPayload());
        } catch (JsonParseException unused) {
        }
    }

    private void storeBlockoutsInSchedulesTable(BlockOutCalendarDTO blockOutCalendarDTO) {
        if (blockOutCalendarDTO == null || blockOutCalendarDTO.locations == null) {
            return;
        }
        this.handler.onStartParsing();
        Iterator it = blockOutCalendarDTO.locations.iterator();
        while (it.hasNext()) {
            this.handler.onBlockout((BlockOutLocationDTO) it.next());
        }
        this.handler.applyChanges();
    }

    @Override // com.disney.wdpro.facility.business.ScheduleApiClient
    public void retrieveSchedules(String str, String str2, String str3, String str4) throws IOException {
        retrieveSchedules(str, str2, str3, str4, true);
    }

    @Override // com.disney.wdpro.facility.business.ScheduleApiClient
    public void retrieveSchedules(String str, String str2, String str3, String str4, String str5, String str6, boolean z) throws IOException {
        String str7;
        System.currentTimeMillis();
        HttpApiClient.RequestBuilder requestBuilderWithResponseDecoder = this.httpApiClient.get(this.environment.getServiceBaseUrl(), Void.class).withPublicAuthentication().appendEncodedPath("resource-assembler-platform/public/ancestor-activities-schedules").appendEncodedPath(str).withHeader("Cache-Control", "no-cache, max-age=0").withParam(FILTERS_PARAM, str2).withParam(START_DATE_PARAM, str3).withParam(END_DATE_PARAM, str4).withParam("region", this.locale.getRegion()).acceptsJson().withResponseDecoder(new ScheduleDecoder(this.handler, str3, str4, str5, z));
        if (str6 != null) {
            requestBuilderWithResponseDecoder.withParam(CHILD_SCHEDULES, str6);
        }
        try {
            requestBuilderWithResponseDecoder.execute();
            str7 = str;
        } catch (UnSuccessStatusException e) {
            str7 = str;
            if (new QueryStringInvalidException(e.getStatusCode(), e.getStatusMessage(), e.getServiceError()).handleQueryStringInvalidException(str7, str2, str3, str4, str5, z)) {
                return;
            }
        }
        if (str5 != null) {
            SimpleDateFormat serviceDateFormatter = this.time.getServiceDateFormatter();
            SimpleDateFormat simpleDateFormatCreateFormatter = this.time.createFormatter("yyyy-MM");
            try {
                Date date = serviceDateFormatter.parse(str3);
                Date date2 = serviceDateFormatter.parse(str5);
                Calendar calendar = Calendar.getInstance();
                calendar.setTime(date);
                do {
                    fetchBlockOutDates(str7, serviceDateFormatter.format(calendar.getTime()));
                    calendar.add(2, 1);
                } while (simpleDateFormatCreateFormatter.format(calendar.getTime()).compareTo(simpleDateFormatCreateFormatter.format(date2)) <= 0);
            } catch (ParseException unused) {
            }
        }
        this.handler.onComplete();
        System.currentTimeMillis();
    }

    @Override // com.disney.wdpro.facility.business.ScheduleApiClient
    public void retrieveSchedules(String str, String str2, String str3, String str4, boolean z) throws IOException {
        retrieveSchedules(str, str2, str3, str4, z, "guest-service(point-of-interest)");
    }

    @Override // com.disney.wdpro.facility.business.ScheduleApiClient
    public void retrieveSchedules(String str, String str2, String str3, String str4, boolean z, String str5) throws IOException {
        retrieveSchedules(str, str2, str3, str4, z, str5, false);
    }

    @Override // com.disney.wdpro.facility.business.ScheduleApiClient
    public void retrieveSchedules(String str, String str2, String str3, String str4, boolean z, String str5, boolean z2) throws IOException {
        String str6;
        String str7;
        if (z) {
            str6 = str4;
            str7 = str6;
        } else {
            str6 = str4;
            str7 = null;
        }
        retrieveSchedules(str, str2, str3, str6, str7, str5, z2);
    }
}
