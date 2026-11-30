package com.disney.commerce.hkdlcommercelib.features.scanner;

import android.os.Bundle;
import androidx.lifecycle.b1;
import androidx.navigation.y;
import java.util.HashMap;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public class ScannerTicketFragmentArgs implements y {
    private final HashMap arguments;

    public static ScannerTicketFragmentArgs fromBundle(Bundle bundle) {
        ScannerTicketFragmentArgs scannerTicketFragmentArgs = new ScannerTicketFragmentArgs();
        bundle.setClassLoader(ScannerTicketFragmentArgs.class.getClassLoader());
        if (!bundle.containsKey("scannerRegex")) {
            throw new IllegalArgumentException("Required argument \"scannerRegex\" is missing and does not have an android:defaultValue");
        }
        String string = bundle.getString("scannerRegex");
        if (string == null) {
            throw new IllegalArgumentException("Argument \"scannerRegex\" is marked as non-null but was passed a null value.");
        }
        scannerTicketFragmentArgs.arguments.put("scannerRegex", string);
        if (!bundle.containsKey("manualInputRegex")) {
            throw new IllegalArgumentException("Required argument \"manualInputRegex\" is missing and does not have an android:defaultValue");
        }
        String string2 = bundle.getString("manualInputRegex");
        if (string2 == null) {
            throw new IllegalArgumentException("Argument \"manualInputRegex\" is marked as non-null but was passed a null value.");
        }
        scannerTicketFragmentArgs.arguments.put("manualInputRegex", string2);
        if (!bundle.containsKey("poiLocationConfigUrl")) {
            throw new IllegalArgumentException("Required argument \"poiLocationConfigUrl\" is missing and does not have an android:defaultValue");
        }
        String string3 = bundle.getString("poiLocationConfigUrl");
        if (string3 == null) {
            throw new IllegalArgumentException("Argument \"poiLocationConfigUrl\" is marked as non-null but was passed a null value.");
        }
        scannerTicketFragmentArgs.arguments.put("poiLocationConfigUrl", string3);
        return scannerTicketFragmentArgs;
    }

    public static ScannerTicketFragmentArgs fromSavedStateHandle(b1 b1Var) {
        ScannerTicketFragmentArgs scannerTicketFragmentArgs = new ScannerTicketFragmentArgs();
        if (!b1Var.a("scannerRegex")) {
            throw new IllegalArgumentException("Required argument \"scannerRegex\" is missing and does not have an android:defaultValue");
        }
        String str = (String) b1Var.b("scannerRegex");
        if (str == null) {
            throw new IllegalArgumentException("Argument \"scannerRegex\" is marked as non-null but was passed a null value.");
        }
        scannerTicketFragmentArgs.arguments.put("scannerRegex", str);
        if (!b1Var.a("manualInputRegex")) {
            throw new IllegalArgumentException("Required argument \"manualInputRegex\" is missing and does not have an android:defaultValue");
        }
        String str2 = (String) b1Var.b("manualInputRegex");
        if (str2 == null) {
            throw new IllegalArgumentException("Argument \"manualInputRegex\" is marked as non-null but was passed a null value.");
        }
        scannerTicketFragmentArgs.arguments.put("manualInputRegex", str2);
        if (!b1Var.a("poiLocationConfigUrl")) {
            throw new IllegalArgumentException("Required argument \"poiLocationConfigUrl\" is missing and does not have an android:defaultValue");
        }
        String str3 = (String) b1Var.b("poiLocationConfigUrl");
        if (str3 == null) {
            throw new IllegalArgumentException("Argument \"poiLocationConfigUrl\" is marked as non-null but was passed a null value.");
        }
        scannerTicketFragmentArgs.arguments.put("poiLocationConfigUrl", str3);
        return scannerTicketFragmentArgs;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ScannerTicketFragmentArgs scannerTicketFragmentArgs = (ScannerTicketFragmentArgs) obj;
        if (this.arguments.containsKey("scannerRegex") != scannerTicketFragmentArgs.arguments.containsKey("scannerRegex")) {
            return false;
        }
        if (getScannerRegex() == null ? scannerTicketFragmentArgs.getScannerRegex() != null : !getScannerRegex().equals(scannerTicketFragmentArgs.getScannerRegex())) {
            return false;
        }
        if (this.arguments.containsKey("manualInputRegex") != scannerTicketFragmentArgs.arguments.containsKey("manualInputRegex")) {
            return false;
        }
        if (getManualInputRegex() == null ? scannerTicketFragmentArgs.getManualInputRegex() != null : !getManualInputRegex().equals(scannerTicketFragmentArgs.getManualInputRegex())) {
            return false;
        }
        if (this.arguments.containsKey("poiLocationConfigUrl") != scannerTicketFragmentArgs.arguments.containsKey("poiLocationConfigUrl")) {
            return false;
        }
        return getPoiLocationConfigUrl() == null ? scannerTicketFragmentArgs.getPoiLocationConfigUrl() == null : getPoiLocationConfigUrl().equals(scannerTicketFragmentArgs.getPoiLocationConfigUrl());
    }

    public String getManualInputRegex() {
        return (String) this.arguments.get("manualInputRegex");
    }

    public String getPoiLocationConfigUrl() {
        return (String) this.arguments.get("poiLocationConfigUrl");
    }

    public String getScannerRegex() {
        return (String) this.arguments.get("scannerRegex");
    }

    public int hashCode() {
        return (((((getScannerRegex() != null ? getScannerRegex().hashCode() : 0) + 31) * 31) + (getManualInputRegex() != null ? getManualInputRegex().hashCode() : 0)) * 31) + (getPoiLocationConfigUrl() != null ? getPoiLocationConfigUrl().hashCode() : 0);
    }

    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        if (this.arguments.containsKey("scannerRegex")) {
            bundle.putString("scannerRegex", (String) this.arguments.get("scannerRegex"));
        }
        if (this.arguments.containsKey("manualInputRegex")) {
            bundle.putString("manualInputRegex", (String) this.arguments.get("manualInputRegex"));
        }
        if (this.arguments.containsKey("poiLocationConfigUrl")) {
            bundle.putString("poiLocationConfigUrl", (String) this.arguments.get("poiLocationConfigUrl"));
        }
        return bundle;
    }

    public b1 toSavedStateHandle() {
        b1 b1Var = new b1();
        if (this.arguments.containsKey("scannerRegex")) {
            b1Var.d("scannerRegex", (String) this.arguments.get("scannerRegex"));
        }
        if (this.arguments.containsKey("manualInputRegex")) {
            b1Var.d("manualInputRegex", (String) this.arguments.get("manualInputRegex"));
        }
        if (this.arguments.containsKey("poiLocationConfigUrl")) {
            b1Var.d("poiLocationConfigUrl", (String) this.arguments.get("poiLocationConfigUrl"));
        }
        return b1Var;
    }

    public String toString() {
        return "ScannerTicketFragmentArgs{scannerRegex=" + getScannerRegex() + ", manualInputRegex=" + getManualInputRegex() + ", poiLocationConfigUrl=" + getPoiLocationConfigUrl() + "}";
    }

    private ScannerTicketFragmentArgs() {
        this.arguments = new HashMap();
    }

    public static final class Builder {
        private final HashMap arguments;

        public Builder(ScannerTicketFragmentArgs scannerTicketFragmentArgs) {
            HashMap map = new HashMap();
            this.arguments = map;
            map.putAll(scannerTicketFragmentArgs.arguments);
        }

        public ScannerTicketFragmentArgs build() {
            return new ScannerTicketFragmentArgs(this.arguments);
        }

        public String getManualInputRegex() {
            return (String) this.arguments.get("manualInputRegex");
        }

        public String getPoiLocationConfigUrl() {
            return (String) this.arguments.get("poiLocationConfigUrl");
        }

        public String getScannerRegex() {
            return (String) this.arguments.get("scannerRegex");
        }

        public Builder setManualInputRegex(String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"manualInputRegex\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("manualInputRegex", str);
            return this;
        }

        public Builder setPoiLocationConfigUrl(String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"poiLocationConfigUrl\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("poiLocationConfigUrl", str);
            return this;
        }

        public Builder setScannerRegex(String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"scannerRegex\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("scannerRegex", str);
            return this;
        }

        public Builder(String str, String str2, String str3) {
            HashMap map = new HashMap();
            this.arguments = map;
            if (str != null) {
                map.put("scannerRegex", str);
                if (str2 != null) {
                    map.put("manualInputRegex", str2);
                    if (str3 != null) {
                        map.put("poiLocationConfigUrl", str3);
                        return;
                    }
                    throw new IllegalArgumentException("Argument \"poiLocationConfigUrl\" is marked as non-null but was passed a null value.");
                }
                throw new IllegalArgumentException("Argument \"manualInputRegex\" is marked as non-null but was passed a null value.");
            }
            throw new IllegalArgumentException("Argument \"scannerRegex\" is marked as non-null but was passed a null value.");
        }
    }

    private ScannerTicketFragmentArgs(HashMap map) {
        HashMap map2 = new HashMap();
        this.arguments = map2;
        map2.putAll(map);
    }
}
