package jp.okiislandsh.oki.schedule.util;

import android.os.Parcel;
import android.os.Parcelable;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import jp.okiislandsh.oki.schedule.ui.tableall.FerryAttributeBool;

/** 2026/12 メモ：船の改廃や増減を想定すると、これらの属性は時刻表データに埋め込んだり、ships.jsonとして船マスタを作るべきだった。 */
public enum SHIP implements Parcelable {
    OKI("フェリーおき", "Ferry Oki", "Fおき", "F.Oki",
            new FerryAttributeBool(true, false, true, true, true, true)),
    KUNIGA("フェリーくにが", "Ferry Kuniga", "Fくにが", "F.Kuniga",
            new FerryAttributeBool(true, false, true, true, true, true)),
    SHIRASHIMA("フェリーしらしま", "Ferry Shirashima", "Fしらしま", "F.Shirashima",
            new FerryAttributeBool(true, false, true, true, true, true)),
    RAINBOW("レインボージェット", "Rainbow Jet", "レインボー", "Rainbow",
            new FerryAttributeBool(true, true, false, false, false, true)),
    DOZEN("フェリーどうぜん", "Ferry Dozen", "Fどうぜん", "F.Dozen",
            new FerryAttributeBool(true, false, false, true, false, true)),
    ISOKAZE("いそかぜ", "Isokaze", "いそかぜ", "Isokaze",
            new FerryAttributeBool(true, false, false, false, false, false)),
    /** 2026/12 */
    SHIGESA("フェリーしげさ", "Ferry Shigesa", "Fしげさ", "F.Shigesa",
            new FerryAttributeBool(true, false, true, true, true, true)),
    ;
    public final @NonNull String ship;
    public final @NonNull String shipEn;
    public final @NonNull String shortName;
    public final @NonNull String shortNameEn;

    public final @NonNull FerryAttributeBool ferryAttributeBool;

    SHIP(@NonNull String ship, @NonNull String shipEn, @NonNull String shortName, @NonNull String shortNameEn, @NonNull FerryAttributeBool ferryAttributeBool){
        this.ship = ship;
        this.shipEn = shipEn;
        this.shortName = shortName;
        this.shortNameEn = shortNameEn;
        this.ferryAttributeBool = ferryAttributeBool;
    }
    public static @Nullable SHIP of(@NonNull String name){
        for(SHIP ship : values()){
            if(ship.ship.equals(name) || ship.shipEn.equals(name) || ship.shortName.equals(name) || ship.shortNameEn.equals(name)){
                return ship;
            }
        }
        return null;
    }

    public int toSerialize(){
        return this.ordinal();
    }
    public static @NonNull SHIP parse(int serialValue){
        final @NonNull SHIP[] values = SHIP.values();
        if(serialValue < 0 || values.length <= serialValue){
            return SHIP.OKI;
        }
        return values[serialValue];
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(toSerialize());
    }

    public static final Creator<SHIP> CREATOR = new Creator<SHIP>() {
        @Override
        public SHIP createFromParcel(Parcel source) {
            return parse(source.readInt());
        }
        @Override
        public SHIP[] newArray(int size) {
            return new SHIP[size];
        }
    };

}
