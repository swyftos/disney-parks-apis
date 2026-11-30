package com.disney.wdpro.eservices_ui.commons.domain;

import android.text.TextUtils;
import com.disney.wdpro.eservices_ui.commons.dto.RoomAttributes;
import com.disney.wdpro.eservices_ui.commons.utils.CommonNewRelicUtils;
import com.disney.wdpro.eservices_ui.commons.utils.RoomUtils;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes36.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0017\u0018\u00002\u00020\u0001:\u0001\u0012B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\n\u001a\u0004\u0018\u00010\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000eR\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\tR\u0014\u0010\u0011\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/domain/Room;", "Ljava/io/Serializable;", "builder", "Lcom/disney/wdpro/eservices_ui/commons/domain/Room$Builder;", "<init>", "(Lcom/disney/wdpro/eservices_ui/commons/domain/Room$Builder;)V", CommonNewRelicUtils.ROOM_NUMBER_KEY, "", "getRoomNumber", "()Ljava/lang/String;", "roomLocation", "getRoomLocation", "isCheckedIn", "", "()Z", "contentDescription", "getContentDescription", "isRoomReady", "Builder", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class Room implements Serializable {

    @Nullable
    private final String contentDescription;
    private final boolean isCheckedIn;

    @Nullable
    private final String roomLocation;

    @Nullable
    private final String roomNumber;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0017\u001a\u00020\u00002\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0018\u001a\u00020\u00002\b\u0010\u0013\u001a\u0004\u0018\u00010\tJ\u000e\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000fJ\u0006\u0010\u0019\u001a\u00020\u001aR\"\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\"\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u0004\u001a\u0004\u0018\u00010\t@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\"\u0010\r\u001a\u0004\u0018\u00010\t2\b\u0010\u0004\u001a\u0004\u0018\u00010\t@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u001e\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0004\u001a\u00020\u000f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\f\"\u0004\b\u0015\u0010\u0016¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/domain/Room$Builder;", "", "<init>", "()V", "value", "Lcom/disney/wdpro/eservices_ui/commons/dto/RoomAttributes;", "roomAttributes", "getRoomAttributes", "()Lcom/disney/wdpro/eservices_ui/commons/dto/RoomAttributes;", "", CommonNewRelicUtils.ROOM_NUMBER_KEY, "getRoomNumber", "()Ljava/lang/String;", "roomLocation", "getRoomLocation", "", "checkedIn", "getCheckedIn", "()Z", "contentDescription", "getContentDescription", "setContentDescription", "(Ljava/lang/String;)V", "withRoomAttributes", "withContentDescription", "build", "Lcom/disney/wdpro/eservices_ui/commons/domain/Room;", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nRoom.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Room.kt\ncom/disney/wdpro/eservices_ui/commons/domain/Room$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,90:1\n1#2:91\n*E\n"})
    public static final class Builder {
        private boolean checkedIn;

        @Nullable
        private String contentDescription;

        @Nullable
        private RoomAttributes roomAttributes;

        @Nullable
        private String roomLocation;

        @Nullable
        private String roomNumber;

        @NotNull
        public final Room build() {
            RoomAttributes roomAttributes = this.roomAttributes;
            if (roomAttributes != null) {
                this.roomNumber = roomAttributes.getNumber();
                this.roomLocation = RoomUtils.INSTANCE.buildRoomLocationText(roomAttributes);
            }
            return new Room(this, null);
        }

        @NotNull
        public final Builder checkedIn(boolean checkedIn) {
            this.checkedIn = checkedIn;
            return this;
        }

        public final boolean getCheckedIn() {
            return this.checkedIn;
        }

        @Nullable
        public final String getContentDescription() {
            return this.contentDescription;
        }

        @Nullable
        public final RoomAttributes getRoomAttributes() {
            return this.roomAttributes;
        }

        @Nullable
        public final String getRoomLocation() {
            return this.roomLocation;
        }

        @Nullable
        public final String getRoomNumber() {
            return this.roomNumber;
        }

        public final void setContentDescription(@Nullable String str) {
            this.contentDescription = str;
        }

        @NotNull
        public final Builder withContentDescription(@Nullable String contentDescription) {
            this.contentDescription = contentDescription;
            return this;
        }

        @NotNull
        public final Builder withRoomAttributes(@Nullable RoomAttributes roomAttributes) {
            this.roomAttributes = roomAttributes;
            return this;
        }
    }

    public /* synthetic */ Room(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    @Nullable
    public String getContentDescription() {
        return this.contentDescription;
    }

    @Nullable
    public String getRoomLocation() {
        return this.roomLocation;
    }

    @Nullable
    public String getRoomNumber() {
        return this.roomNumber;
    }

    /* JADX INFO: renamed from: isCheckedIn, reason: from getter */
    public boolean getIsCheckedIn() {
        return this.isCheckedIn;
    }

    public boolean isRoomReady() {
        return !TextUtils.isEmpty(getRoomNumber());
    }

    private Room(Builder builder) {
        this.roomNumber = builder.getRoomNumber();
        this.roomLocation = builder.getRoomLocation();
        this.isCheckedIn = builder.getCheckedIn();
        this.contentDescription = builder.getContentDescription();
    }
}
