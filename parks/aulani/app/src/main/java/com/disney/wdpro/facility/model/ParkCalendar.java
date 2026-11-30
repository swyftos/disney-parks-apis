package com.disney.wdpro.facility.model;

import com.disney.wdpro.dlog.DLog;
import com.google.common.base.Optional;
import java.io.Serializable;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class ParkCalendar implements Serializable {
    private static final long serialVersionUID = 7545484297781129792L;
    private List<Location> locations;

    public List<Location> getLocations() {
        List<Location> list = this.locations;
        return list != null ? list : Collections.emptyList();
    }

    public static class Location implements Serializable {
        private static final long serialVersionUID = -7463297875634180881L;
        private Optional<List<Event>> events;
        private String id;
        private String title;

        public String getId() {
            return this.id;
        }

        public String getTitle() {
            return this.title;
        }

        public Optional<List<Event>> getEvents() {
            Optional<List<Event>> optional = this.events;
            return optional != null ? optional : Optional.of(Collections.EMPTY_LIST);
        }

        public static class Event implements Serializable {
            private static final long serialVersionUID = 2691599199947068421L;
            private String eventType;
            private String id;
            private Optional<Media> media;
            private String name;
            private Optional<CalendarSchedule> schedule;

            public String getId() {
                return this.id;
            }

            public String getName() {
                return this.name;
            }

            public String getEventType() {
                return this.eventType;
            }

            public Optional<CalendarSchedule> getSchedule() {
                return this.schedule;
            }

            public Optional<Media> getMedia() {
                return this.media;
            }
        }
    }

    public static class Media implements Serializable {
        private static final long serialVersionUID = 7600927303156466977L;
        private Optional<Thumb> mapBubbleThumbLarge;

        public Optional<Thumb> getMapBubbleThumbLarge() {
            return this.mapBubbleThumbLarge;
        }

        public static class Thumb implements Serializable {
            private static final long serialVersionUID = 4044021987898698961L;
            private String url;

            public String getUrl() {
                return this.url;
            }
        }
    }

    public static class CalendarSchedule implements Serializable {
        private static final long serialVersionUID = 8850124417657389736L;
        private List<ScheduleData> schedules;
        private String timeZone;

        public String getTimeZone() {
            return this.timeZone;
        }

        public List<Schedule> getSchedules() {
            return convertSchedules(this.schedules);
        }

        private List<Schedule> convertSchedules(List<ScheduleData> list) {
            ArrayList arrayList = new ArrayList();
            if (list != null) {
                Schedule.Builder builder = new Schedule.Builder();
                for (ScheduleData scheduleData : list) {
                    try {
                        builder.startTime(scheduleData.startTime);
                        builder.endTime(scheduleData.endTime);
                        builder.date(parseDate(scheduleData.date));
                        builder.type(Schedule.ScheduleType.findByType(scheduleData.type));
                        arrayList.add(builder.build());
                    } catch (ParseException e) {
                        DLog.e(e.getMessage(), new Object[0]);
                    }
                }
            }
            return arrayList;
        }

        private Date parseDate(String str) throws ParseException {
            return new SimpleDateFormat("yyyy-MM-dd").parse(str);
        }
    }

    public static class ScheduleData implements Serializable {
        private static final long serialVersionUID = 3137955251224990605L;
        private String date;
        private String endTime;
        private String startTime;
        private String type;
    }
}
