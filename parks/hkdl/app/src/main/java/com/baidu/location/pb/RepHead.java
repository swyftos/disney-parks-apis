package com.baidu.location.pb;

import com.google.protobuf.micro.b;
import com.google.protobuf.micro.c;
import com.google.protobuf.micro.d;
import com.google.protobuf.micro.e;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class RepHead extends e {
    public static final int MD5_FIELD_NUMBER = 1;
    public static final int MESSAGE_HEAD_FIELD_NUMBER = 3;
    public static final int RANGE_FIELD_NUMBER = 2;
    private boolean hasMd5;
    private boolean hasRange;
    private String md5_ = "";
    private String range_ = "";
    private List<MessageHead> messageHead_ = Collections.EMPTY_LIST;
    private int cachedSize = -1;

    public static final class MessageHead extends e {
        public static final int LENGTH_FIELD_NUMBER = 2;
        public static final int NAME_FIELD_NUMBER = 3;
        public static final int OFFSET_FIELD_NUMBER = 1;
        private boolean hasLength;
        private boolean hasName;
        private boolean hasOffset;
        private int offset_ = 0;
        private int length_ = 0;
        private String name_ = "";
        private int cachedSize = -1;

        public static MessageHead parseFrom(b bVar) throws IOException {
            return new MessageHead().m33mergeFrom(bVar);
        }

        public final MessageHead clear() {
            clearOffset();
            clearLength();
            clearName();
            this.cachedSize = -1;
            return this;
        }

        public MessageHead clearLength() {
            this.hasLength = false;
            this.length_ = 0;
            return this;
        }

        public MessageHead clearName() {
            this.hasName = false;
            this.name_ = "";
            return this;
        }

        public MessageHead clearOffset() {
            this.hasOffset = false;
            this.offset_ = 0;
            return this;
        }

        public int getCachedSize() {
            if (this.cachedSize < 0) {
                getSerializedSize();
            }
            return this.cachedSize;
        }

        public int getLength() {
            return this.length_;
        }

        public String getName() {
            return this.name_;
        }

        public int getOffset() {
            return this.offset_;
        }

        public int getSerializedSize() {
            int iH = hasOffset() ? c.h(1, getOffset()) : 0;
            if (hasLength()) {
                iH += c.h(2, getLength());
            }
            if (hasName()) {
                iH += c.r(3, getName());
            }
            this.cachedSize = iH;
            return iH;
        }

        public boolean hasLength() {
            return this.hasLength;
        }

        public boolean hasName() {
            return this.hasName;
        }

        public boolean hasOffset() {
            return this.hasOffset;
        }

        public final boolean isInitialized() {
            return true;
        }

        /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
        public MessageHead m33mergeFrom(b bVar) throws IOException {
            while (true) {
                int iU = bVar.u();
                if (iU == 0) {
                    break;
                }
                if (iU == 8) {
                    setOffset(bVar.j());
                } else if (iU == 16) {
                    setLength(bVar.j());
                } else if (iU == 26) {
                    setName(bVar.t());
                } else if (!parseUnknownField(bVar, iU)) {
                    break;
                }
            }
            return this;
        }

        public MessageHead setLength(int i) {
            this.hasLength = true;
            this.length_ = i;
            return this;
        }

        public MessageHead setName(String str) {
            this.hasName = true;
            this.name_ = str;
            return this;
        }

        public MessageHead setOffset(int i) {
            this.hasOffset = true;
            this.offset_ = i;
            return this;
        }

        public void writeTo(c cVar) throws IOException {
            if (hasOffset()) {
                cVar.I(1, getOffset());
            }
            if (hasLength()) {
                cVar.I(2, getLength());
            }
            if (hasName()) {
                cVar.X(3, getName());
            }
        }

        public static MessageHead parseFrom(byte[] bArr) throws d {
            return (MessageHead) new MessageHead().mergeFrom(bArr);
        }
    }

    public static RepHead parseFrom(b bVar) throws IOException {
        return new RepHead().m32mergeFrom(bVar);
    }

    public RepHead addMessageHead(MessageHead messageHead) {
        if (messageHead == null) {
            return this;
        }
        if (this.messageHead_.isEmpty()) {
            this.messageHead_ = new ArrayList();
        }
        this.messageHead_.add(messageHead);
        return this;
    }

    public final RepHead clear() {
        clearMd5();
        clearRange();
        clearMessageHead();
        this.cachedSize = -1;
        return this;
    }

    public RepHead clearMd5() {
        this.hasMd5 = false;
        this.md5_ = "";
        return this;
    }

    public RepHead clearMessageHead() {
        this.messageHead_ = Collections.EMPTY_LIST;
        return this;
    }

    public RepHead clearRange() {
        this.hasRange = false;
        this.range_ = "";
        return this;
    }

    public int getCachedSize() {
        if (this.cachedSize < 0) {
            getSerializedSize();
        }
        return this.cachedSize;
    }

    public String getMd5() {
        return this.md5_;
    }

    public MessageHead getMessageHead(int i) {
        return this.messageHead_.get(i);
    }

    public int getMessageHeadCount() {
        return this.messageHead_.size();
    }

    public List<MessageHead> getMessageHeadList() {
        return this.messageHead_;
    }

    public String getRange() {
        return this.range_;
    }

    public int getSerializedSize() {
        int iR = hasMd5() ? c.r(1, getMd5()) : 0;
        if (hasRange()) {
            iR += c.r(2, getRange());
        }
        Iterator<MessageHead> it = getMessageHeadList().iterator();
        while (it.hasNext()) {
            iR += c.l(3, it.next());
        }
        this.cachedSize = iR;
        return iR;
    }

    public boolean hasMd5() {
        return this.hasMd5;
    }

    public boolean hasRange() {
        return this.hasRange;
    }

    public final boolean isInitialized() {
        return true;
    }

    /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
    public RepHead m32mergeFrom(b bVar) throws IOException {
        while (true) {
            int iU = bVar.u();
            if (iU == 0) {
                break;
            }
            if (iU == 10) {
                setMd5(bVar.t());
            } else if (iU == 18) {
                setRange(bVar.t());
            } else if (iU == 26) {
                MessageHead messageHead = new MessageHead();
                bVar.l(messageHead);
                addMessageHead(messageHead);
            } else if (!parseUnknownField(bVar, iU)) {
                break;
            }
        }
        return this;
    }

    public RepHead setMd5(String str) {
        this.hasMd5 = true;
        this.md5_ = str;
        return this;
    }

    public RepHead setMessageHead(int i, MessageHead messageHead) {
        if (messageHead == null) {
            return this;
        }
        this.messageHead_.set(i, messageHead);
        return this;
    }

    public RepHead setRange(String str) {
        this.hasRange = true;
        this.range_ = str;
        return this;
    }

    public void writeTo(c cVar) throws IOException {
        if (hasMd5()) {
            cVar.X(1, getMd5());
        }
        if (hasRange()) {
            cVar.X(2, getRange());
        }
        Iterator<MessageHead> it = getMessageHeadList().iterator();
        while (it.hasNext()) {
            cVar.M(3, it.next());
        }
    }

    public static RepHead parseFrom(byte[] bArr) throws d {
        return (RepHead) new RepHead().mergeFrom(bArr);
    }
}
