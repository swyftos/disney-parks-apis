package com.newrelic.agent.android.sessionReplay.models.IncrementalEvent;

import com.newrelic.agent.android.sessionReplay.models.Attributes;
import com.newrelic.agent.android.sessionReplay.models.RRWebNode;
import java.util.List;

/* JADX INFO: loaded from: aulani-dex\classes3.dex */
public class RRWebMutationData extends RRWebIncrementalData {
    public List<AddRecord> adds;
    public List<AttributeRecord> attributes;
    public List<RemoveRecord> removes;
    public List<TextRecord> texts;

    public RRWebMutationData() {
        this.source = 0;
    }

    public static class AddRecord implements MutationRecord {
        public Integer nextId;
        public RRWebNode node;
        public int parentId;

        public AddRecord(int i, Integer num, RRWebNode rRWebNode) {
            this.parentId = i;
            this.nextId = num;
            this.node = rRWebNode;
        }
    }

    public static class RemoveRecord implements MutationRecord {
        public int id;
        public int parentId;

        public RemoveRecord(int i, int i2) {
            this.parentId = i;
            this.id = i2;
        }
    }

    public static class TextRecord implements MutationRecord {
        public int id;
        public String value;

        public TextRecord(int i, String str) {
            this.id = i;
            this.value = str;
        }
    }

    public static class AttributeRecord implements MutationRecord {
        public Attributes attributes;
        public int id;

        public AttributeRecord(int i, Attributes attributes) {
            this.id = i;
            this.attributes = attributes;
        }
    }
}
