package org.jivesoftware.smackx.workgroup.agent;

import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import org.jivesoftware.smackx.csi.packet.ClientStateIndication;
import org.jivesoftware.smackx.workgroup.QueueUser;
import org.jxmpp.jid.parts.Resourcepart;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class WorkgroupQueue {
    private Resourcepart name;
    private Status status = Status.CLOSED;
    private int averageWaitTime = -1;
    private Date oldestEntry = null;
    private Set<QueueUser> users = Collections.EMPTY_SET;
    private int maxChats = 0;
    private int currentChats = 0;

    WorkgroupQueue(Resourcepart resourcepart) {
        this.name = resourcepart;
    }

    public Resourcepart getName() {
        return this.name;
    }

    public Status getStatus() {
        return this.status;
    }

    void setStatus(Status status) {
        this.status = status;
    }

    public int getUserCount() {
        Set<QueueUser> set = this.users;
        if (set == null) {
            return 0;
        }
        return set.size();
    }

    public Iterator<QueueUser> getUsers() {
        Set<QueueUser> set = this.users;
        if (set == null) {
            return new HashSet().iterator();
        }
        return Collections.unmodifiableSet(set).iterator();
    }

    void setUsers(Set<QueueUser> set) {
        this.users = set;
    }

    public int getAverageWaitTime() {
        return this.averageWaitTime;
    }

    void setAverageWaitTime(int i) {
        this.averageWaitTime = i;
    }

    public Date getOldestEntry() {
        return this.oldestEntry;
    }

    void setOldestEntry(Date date) {
        this.oldestEntry = date;
    }

    public int getMaxChats() {
        return this.maxChats;
    }

    void setMaxChats(int i) {
        this.maxChats = i;
    }

    public int getCurrentChats() {
        return this.currentChats;
    }

    void setCurrentChats(int i) {
        this.currentChats = i;
    }

    public static final class Status {
        private String value;
        public static final Status OPEN = new Status("open");
        public static final Status ACTIVE = new Status(ClientStateIndication.Active.ELEMENT);
        public static final Status CLOSED = new Status("closed");

        public static Status fromString(String str) {
            if (str == null) {
                return null;
            }
            String lowerCase = str.toLowerCase(Locale.US);
            Status status = OPEN;
            if (status.toString().equals(lowerCase)) {
                return status;
            }
            Status status2 = ACTIVE;
            if (status2.toString().equals(lowerCase)) {
                return status2;
            }
            Status status3 = CLOSED;
            if (status3.toString().equals(lowerCase)) {
                return status3;
            }
            return null;
        }

        private Status(String str) {
            this.value = str;
        }

        public String toString() {
            return this.value;
        }
    }
}
