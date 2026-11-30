package com.disney.wdpro.ticket_sales_managers;

import android.content.Context;
import android.content.SharedPreferences;
import com.disney.wdpro.base_sales_ui_lib.utils.SharedPreferenceUtility;
import com.disney.wdpro.ticket_sales_booking_lib.business.checkout.BookingApiSession;
import com.google.common.base.s;
import com.google.common.collect.v0;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class BookingApiSessionStore {
    private static final String SESSION_STORE_NAME = BookingApiSession.class.getName();
    private Context context;

    @Inject
    public BookingApiSessionStore(Context context) {
        this.context = context;
    }

    private String getKey(long j) {
        return BookingApiSessionStore.class.getSimpleName() + String.valueOf(j);
    }

    private SharedPreferences getPreferences() {
        return this.context.getSharedPreferences(SESSION_STORE_NAME, 0);
    }

    public void clear() {
        try {
            getPreferences().edit().clear().commit();
        } catch (Exception unused) {
        }
    }

    public void deleteAPISession(long j) {
        try {
            getPreferences().edit().remove(getKey(j)).commit();
        } catch (Exception unused) {
        }
    }

    public List<String> getAllIds() {
        return v0.r(getPreferences().getAll().keySet());
    }

    public BookingApiSession readApiSession(long j) {
        try {
            return (BookingApiSession) SharedPreferenceUtility.getObject(getPreferences(), getKey(j), (String) null, BookingApiSession.class);
        } catch (Exception unused) {
            return null;
        }
    }

    public void writeApiSession(long j, BookingApiSession bookingApiSession) {
        s.t(bookingApiSession, "session == null");
        try {
            SharedPreferenceUtility.putObject(getPreferences(), getKey(j), bookingApiSession, BookingApiSession.class);
        } catch (Exception unused) {
        }
    }

    public BookingApiSession readApiSession(String str) {
        try {
            return (BookingApiSession) SharedPreferenceUtility.getObject(getPreferences(), str, (String) null, BookingApiSession.class);
        } catch (Exception unused) {
            return null;
        }
    }
}
