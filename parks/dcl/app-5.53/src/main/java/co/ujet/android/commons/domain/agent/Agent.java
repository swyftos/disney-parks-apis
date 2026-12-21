package co.ujet.android.commons.domain.agent;

import co.ujet.android.commons.libs.uson.SerializedName;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class Agent {

    @SerializedName("avatar_url")
    private String avatarUrl;

    @SerializedName("first_name")
    private String firstName;

    @SerializedName("id")
    private int id;

    @SerializedName("joined_timestamp")
    private long joinTime;

    @SerializedName("name")
    private String name;

    public Agent() {
    }

    public Agent(int i, String str, String str2) {
        this.id = i;
        this.name = str;
        this.firstName = str;
        this.avatarUrl = str2;
    }

    public int getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public String getFirstName() {
        return this.firstName;
    }

    public String getAvatarUrl() {
        return this.avatarUrl;
    }

    public String getDisplayName() {
        String str = this.firstName;
        return str != null ? str : this.name;
    }

    public long getJoinTime() {
        return this.joinTime;
    }

    public void setJoinTime(long j) {
        this.joinTime = j;
    }

    public boolean equals(Object obj) {
        String str;
        String str2;
        if (!(obj instanceof Agent)) {
            return false;
        }
        Agent agent = (Agent) obj;
        if (this.id == agent.id && ((((str = this.name) == null && agent.name == null) || (str != null && str.equals(agent.name))) && (((str2 = this.firstName) == null && agent.firstName == null) || (str2 != null && str2.equals(agent.firstName))))) {
            String str3 = this.avatarUrl;
            if (str3 == null && agent.avatarUrl == null) {
                return true;
            }
            if (str3 != null && str3.equals(agent.avatarUrl)) {
                return true;
            }
        }
        return false;
    }
}
