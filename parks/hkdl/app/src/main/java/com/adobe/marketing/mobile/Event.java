package com.adobe.marketing.mobile;

import ed.t;
import java.util.Arrays;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public final class Event {
    private String a;
    private String b;
    private String c;
    private String d;
    private Map<String, Object> e;
    private long f;
    private String g;
    private String h;
    private String[] i;

    public static class Builder {
        private final Event a;
        private boolean b;

        public Builder(String str, String str2, String str3) {
            this(str, str2, str3, null);
        }

        private void i() {
            if (this.b) {
                throw new UnsupportedOperationException("Event - attempted to call methods on Event.Builder after build() was called");
            }
        }

        public Event a() {
            i();
            this.b = true;
            if (this.a.d == null || this.a.c == null) {
                return null;
            }
            if (this.a.f == 0) {
                this.a.f = System.currentTimeMillis();
            }
            return this.a;
        }

        public Builder b(Event event) {
            i();
            if (event == null) {
                throw new NullPointerException("parentEvent cannot be null");
            }
            this.a.h = event.x();
            return this;
        }

        public Builder c(Event event) {
            i();
            if (event == null) {
                throw new NullPointerException("requestEvent is null");
            }
            f(event.b);
            b(event);
            return this;
        }

        public Builder d(Map<String, Object> map) {
            i();
            try {
                this.a.e = td.e.g(map);
                return this;
            } catch (Exception e) {
                t.f("MobileCore", "EventBuilder", "Event data couldn't be serialized, empty data was set instead %s", e);
                return this;
            }
        }

        Builder e(String str) {
            i();
            this.a.h = str;
            return this;
        }

        Builder f(String str) {
            i();
            this.a.g = str;
            return this;
        }

        Builder g(long j) {
            i();
            this.a.f = j;
            return this;
        }

        Builder h(String str) {
            if (str == null) {
                return this;
            }
            i();
            this.a.b = str;
            return this;
        }

        public Builder(String str, String str2, String str3, String[] strArr) {
            Event event = new Event();
            this.a = event;
            event.a = str;
            event.b = UUID.randomUUID().toString();
            event.d = str2;
            event.c = str3;
            event.g = null;
            event.h = null;
            event.i = strArr;
            this.b = false;
        }
    }

    public Event n(Map<String, Object> map) {
        Event eventA = new Builder(this.a, this.d, this.c, this.i).d(map).a();
        eventA.b = this.b;
        eventA.f = this.f;
        eventA.g = this.g;
        return eventA;
    }

    public Map<String, Object> o() {
        return this.e;
    }

    public String[] p() {
        return this.i;
    }

    public String q() {
        return this.a;
    }

    public String r() {
        return this.h;
    }

    public String s() {
        return this.g;
    }

    public String t() {
        return this.c;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("{");
        sb2.append("\n");
        sb2.append("    class: Event");
        sb2.append(",");
        sb2.append("\n");
        sb2.append("    name: ");
        sb2.append(this.a);
        sb2.append(",");
        sb2.append("\n");
        sb2.append("    uniqueIdentifier: ");
        sb2.append(this.b);
        sb2.append(",");
        sb2.append("\n");
        sb2.append("    source: ");
        sb2.append(this.c);
        sb2.append(",");
        sb2.append("\n");
        sb2.append("    type: ");
        sb2.append(this.d);
        sb2.append(",");
        sb2.append("\n");
        sb2.append("    responseId: ");
        sb2.append(this.g);
        sb2.append(",");
        sb2.append("\n");
        sb2.append("    parentId: ");
        sb2.append(this.h);
        sb2.append(",");
        sb2.append("\n");
        sb2.append("    timestamp: ");
        sb2.append(this.f);
        sb2.append(",");
        sb2.append("\n");
        Map<String, Object> map = this.e;
        String strG = map == null ? "{}" : com.adobe.marketing.mobile.internal.util.j.g(map);
        sb2.append("    data: ");
        sb2.append(strG);
        sb2.append(",");
        sb2.append("\n");
        sb2.append("    mask: ");
        sb2.append(Arrays.toString(this.i));
        sb2.append(",");
        sb2.append("\n");
        sb2.append("}");
        return sb2.toString();
    }

    public long u() {
        return this.f;
    }

    public long v() {
        return TimeUnit.MILLISECONDS.toSeconds(this.f);
    }

    public String w() {
        return this.d;
    }

    public String x() {
        return this.b;
    }

    private Event() {
    }
}
