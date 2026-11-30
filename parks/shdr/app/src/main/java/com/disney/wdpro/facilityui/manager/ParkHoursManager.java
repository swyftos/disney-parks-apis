package com.disney.wdpro.facilityui.manager;

import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.ParkCalendar;
import com.disney.wdpro.facility.model.ParkCalendarMode;
import com.disney.wdpro.facilityui.event.SchedulesEvent;
import com.disney.wdpro.facilityui.fragments.ParkHoursFragment;
import com.disney.wdpro.facilityui.model.FacilityFilter;
import com.disney.wdpro.midichlorian.annotations.UIEvent;
import com.disney.wdpro.profile_ui.manager.ResponseEvent;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public interface ParkHoursManager {

    public static class ParkCalendarEvent extends ResponseEvent<Void> {
        private List<ParkCalendar.Location> parkCalendarLocations;
        private List<Facility> refurbs;

        public List<ParkCalendar.Location> getParkCalendarLocations() {
            return this.parkCalendarLocations;
        }

        public List<Facility> getRefurbs() {
            return this.refurbs;
        }

        public void setParkCalendarLocations(List<ParkCalendar.Location> list) {
            this.parkCalendarLocations = list;
        }

        public void setRefurbs(List<Facility> list) {
            this.refurbs = list;
        }
    }

    public static class ParkHoursEvent extends ResponseEvent<Void> {
        private List<ParkHoursFragment.ClosedFacilityItem> castCloseEvents;
        private List<ParkHoursFragment.ClosedFacilityItem> eventCloseEvents;
        private List<ParkHoursFragment.ClosedFacilityItem> otherCloseEvents;
        private List<ParkHoursFragment.ParkHour> parkHours;
        private List<ParkHoursFragment.ClosedFacilityItem> privateEvents;
        private List<ParkHoursFragment.ClosedFacilityItem> refurbs;
        private List<ParkHoursFragment.ClosedFacilityItem> scheduleCloseEvents;
        private List<ParkHoursFragment.ClosedFacilityItem> seasonCloseEvents;
        private List<ParkHoursFragment.ClosedFacilityItem> temporarilyEvents;
        private List<ParkHoursFragment.ClosedFacilityItem> weatherEvents;

        public List<ParkHoursFragment.ClosedFacilityItem> getCastCloseEvents() {
            return this.castCloseEvents;
        }

        public List<ParkHoursFragment.ClosedFacilityItem> getEventCloseEvents() {
            return this.eventCloseEvents;
        }

        public List<ParkHoursFragment.ClosedFacilityItem> getOtherCloseEvents() {
            return this.otherCloseEvents;
        }

        public List<ParkHoursFragment.ParkHour> getParkHours() {
            return this.parkHours;
        }

        public List<ParkHoursFragment.ClosedFacilityItem> getPrivateEvents() {
            return this.privateEvents;
        }

        public List<ParkHoursFragment.ClosedFacilityItem> getRefurbs() {
            return this.refurbs;
        }

        public List<ParkHoursFragment.ClosedFacilityItem> getScheduleCloseEvents() {
            return this.scheduleCloseEvents;
        }

        public List<ParkHoursFragment.ClosedFacilityItem> getSeasonCloseEvents() {
            return this.seasonCloseEvents;
        }

        public List<ParkHoursFragment.ClosedFacilityItem> getTemporarilyEvents() {
            return this.temporarilyEvents;
        }

        public List<ParkHoursFragment.ClosedFacilityItem> getWeatherEvents() {
            return this.weatherEvents;
        }

        public void setCastCloseEvents(List<ParkHoursFragment.ClosedFacilityItem> list) {
            this.castCloseEvents = list;
        }

        public void setEventCloseEvents(List<ParkHoursFragment.ClosedFacilityItem> list) {
            this.eventCloseEvents = list;
        }

        public void setOtherCloseEvents(List<ParkHoursFragment.ClosedFacilityItem> list) {
            this.otherCloseEvents = list;
        }

        public void setParkHours(List<ParkHoursFragment.ParkHour> list) {
            this.parkHours = list;
        }

        public void setPrivateEvents(List<ParkHoursFragment.ClosedFacilityItem> list) {
            this.privateEvents = list;
        }

        public void setRefurbs(List<ParkHoursFragment.ClosedFacilityItem> list) {
            this.refurbs = list;
        }

        public void setScheduleCloseEvents(List<ParkHoursFragment.ClosedFacilityItem> list) {
            this.scheduleCloseEvents = list;
        }

        public void setSeasonCloseEvents(List<ParkHoursFragment.ClosedFacilityItem> list) {
            this.seasonCloseEvents = list;
        }

        public void setTemporarilyEvents(List<ParkHoursFragment.ClosedFacilityItem> list) {
            this.temporarilyEvents = list;
        }

        public void setWeatherEvents(List<ParkHoursFragment.ClosedFacilityItem> list) {
            this.weatherEvents = list;
        }
    }

    public static class TodayCalendarEvent extends ResponseEvent<Void> {
        private List<Facility> castEvents;
        private List<Facility> eventEvents;
        private List<Facility> fireworks;
        private List<Facility> otherEvents;
        private List<Facility> parades;
        private List<Facility> privateEvents;
        private List<Facility> refurbs;
        private List<Facility> scheduleEvents;
        private SchedulesEvent schedulesEvent;
        private List<Facility> seasonEvents;
        private List<Facility> shows;
        private List<Facility> temporarilyEvents;
        private List<Facility> weatherEvents;

        public List<Facility> getCastEvents() {
            return this.castEvents;
        }

        public List<Facility> getEventEvents() {
            return this.eventEvents;
        }

        public List<Facility> getFireworks() {
            return this.fireworks;
        }

        public List<Facility> getOtherEvents() {
            return this.otherEvents;
        }

        public List<Facility> getParades() {
            return this.parades;
        }

        public List<Facility> getPrivateEvents() {
            return this.privateEvents;
        }

        public List<Facility> getRefurbs() {
            return this.refurbs;
        }

        public List<Facility> getScheduleEvents() {
            return this.scheduleEvents;
        }

        public SchedulesEvent getSchedulesEvent() {
            return this.schedulesEvent;
        }

        public List<Facility> getSeasonEvents() {
            return this.seasonEvents;
        }

        public List<Facility> getShows() {
            return this.shows;
        }

        public List<Facility> getTemporarilyEvents() {
            return this.temporarilyEvents;
        }

        public List<Facility> getWeatherEvents() {
            return this.weatherEvents;
        }

        public void setCastEvents(List<Facility> list) {
            this.castEvents = list;
        }

        public void setEventEvents(List<Facility> list) {
            this.eventEvents = list;
        }

        public void setFireworks(List<Facility> list) {
            this.fireworks = list;
        }

        public void setOtherEvents(List<Facility> list) {
            this.otherEvents = list;
        }

        public void setParades(List<Facility> list) {
            this.parades = list;
        }

        public void setPrivateEvents(List<Facility> list) {
            this.privateEvents = list;
        }

        public void setRefurbs(List<Facility> list) {
            this.refurbs = list;
        }

        public void setScheduleEvents(List<Facility> list) {
            this.schedulesEvent = this.schedulesEvent;
        }

        public void setSchedulesEvent(SchedulesEvent schedulesEvent) {
            this.schedulesEvent = schedulesEvent;
        }

        public void setSeasonEvents(List<Facility> list) {
            this.seasonEvents = list;
        }

        public void setShows(List<Facility> list) {
            this.shows = list;
        }

        public void setTemporarilyEvents(List<Facility> list) {
            this.temporarilyEvents = list;
        }

        public void setWeatherEvents(List<Facility> list) {
            this.weatherEvents = list;
        }
    }

    @UIEvent
    ParkHoursEvent fetchParkHoursInformation(Date date);

    @UIEvent
    ParkHoursEvent fetchParkHoursInformationForMyPlan(Date date);

    ParkHoursManagerImpl.ParkDetails getFacilityParkLocation(Facility facility);

    @UIEvent
    ParkCalendarEvent lookupParkCalendar(String str, Date date, ParkCalendarMode parkCalendarMode);

    @UIEvent
    TodayCalendarEvent lookupTodayCalendar(FacilityFilter facilityFilter);
}
