package com.venuenext.vnlocationservice;

import android.location.Criteria;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.Looper;
import com.venuenext.vncoredata.data.Environments;
import com.venuenext.vncoredata.utils.Utils;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public class Location implements LocationListener {
    private static Location instance;
    private final int TIMEOUT = 15000;
    private Listener m_Listener;
    private LocationManager m_LocationManager;
    private String m_Provider;
    private Timer m_Timer;

    public interface Listener {
        void onLocationFailed();

        void onLocationFound(android.location.Location location);
    }

    protected Location() {
    }

    public static Location getInstance() {
        if (instance == null) {
            instance = new Location();
        }
        return instance;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onResult(android.location.Location location) {
        stopTimeoutTimer();
        LocationManager locationManager = this.m_LocationManager;
        if (locationManager != null) {
            locationManager.removeUpdates(this);
        }
        Listener listener = this.m_Listener;
        if (listener != null) {
            if (location != null) {
                listener.onLocationFound(location);
            } else {
                String str = this.m_Provider;
                if (str != null) {
                    android.location.Location lastKnownLocation = this.m_LocationManager.getLastKnownLocation(str);
                    if (lastKnownLocation != null) {
                        this.m_Listener.onLocationFound(lastKnownLocation);
                    } else {
                        this.m_Listener.onLocationFailed();
                    }
                } else {
                    listener.onLocationFailed();
                }
            }
        }
        this.m_Provider = null;
    }

    private void startTimeoutTimer() {
        if (this.m_Timer == null) {
            Timer timer = new Timer();
            this.m_Timer = timer;
            timer.schedule(new TimerTask() { // from class: com.venuenext.vnlocationservice.Location.1
                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    Utils.Thread.runOnUiThread(Environments.getInstance().getContext(), new Runnable() { // from class: com.venuenext.vnlocationservice.Location.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            Location.this.onResult(null);
                        }
                    });
                }
            }, 15000L);
        }
    }

    private void stopTimeoutTimer() {
        Timer timer = this.m_Timer;
        if (timer != null) {
            timer.cancel();
            this.m_Timer = null;
        }
    }

    public void getLocation(Listener listener) {
        try {
            this.m_Listener = listener;
            if (this.m_LocationManager == null) {
                this.m_LocationManager = (LocationManager) Environments.getInstance().getContext().getSystemService("location");
            }
            Criteria criteria = new Criteria();
            criteria.setHorizontalAccuracy(3);
            String bestProvider = this.m_LocationManager.getBestProvider(criteria, true);
            this.m_Provider = bestProvider;
            if (bestProvider == null) {
                this.m_Listener.onLocationFailed();
            } else {
                this.m_LocationManager.requestSingleUpdate(bestProvider, this, Looper.getMainLooper());
                startTimeoutTimer();
            }
        } catch (Exception unused) {
            this.m_Listener.onLocationFailed();
        }
    }

    @Override // android.location.LocationListener
    public void onLocationChanged(android.location.Location location) {
        onResult(location);
    }

    @Override // android.location.LocationListener
    public void onProviderDisabled(String str) {
    }

    @Override // android.location.LocationListener
    public void onProviderEnabled(String str) {
    }

    @Override // android.location.LocationListener
    public void onStatusChanged(String str, int i, Bundle bundle) {
    }
}
