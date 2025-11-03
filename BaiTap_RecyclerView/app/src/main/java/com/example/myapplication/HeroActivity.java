package com.example.myapplication;

import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.Model.Hero;

import java.util.ArrayList;

public class HeroActivity extends AppCompatActivity {
    private ArrayList<Hero> mHeros ;
    private RecyclerView mRecyclerHero;
    private HeroAdapter mHeroAdapter ;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hero);
        mRecyclerHero = findViewById(R.id.recyclerHero);
        mHeros = new ArrayList<>();
        createHeroList();
        mHeroAdapter = new HeroAdapter(this,mHeros);
        mRecyclerHero.setAdapter(mHeroAdapter);
        mRecyclerHero.setLayoutManager(new LinearLayoutManager(this));
        mHeroAdapter.setOnItemClickListener(hero ->
                Toast.makeText(HeroActivity.this,
                        "Bạn chọn: " + hero.getName(),
                        Toast.LENGTH_SHORT).show());
    }

    private void createHeroList() {
        mHeros.add(new Hero("Thor",R.drawable.thor, "Thor là vị thần sấm sét và bão tố nổi tiếng trong thần thoại Bắc Âu, là con trai của Odin. Ông nổi bật với sức mạnh phi thường, thường được miêu tả là một chiến binh tóc đỏ, lực lưỡng, cầm cây búa Mjölnir."));
        mHeros.add(new Hero("IronMan",R.drawable.ironman, "Iron Man, tên thật là Tony Stark, là một siêu anh hùng của Marvel Comics được tạo ra bởi Stan Lee, Larry Lieber, Don Heck và Jack Kirby. Anh là một thiên tài, tỷ phú, tay chơi và nhà từ thiện với bộ giáp công nghệ cao do chính anh chế tạo, cho phép anh bay, có sức mạnh và khả năng phòng vệ siêu phàm."));
        mHeros.add(new Hero("Hulk",R.drawable.hulk, "Hulk, hay còn gọi là \"Người khổng lồ xanh,\" là một nhân vật siêu anh hùng hư cấu của Marvel Comics, được sáng tạo bởi Stan Lee và Jack Kirby. Anh ta biến thành một quái vật khổng lồ màu xanh lá cây với sức mạnh, tốc độ và sức bền siêu phàm mỗi khi tức giận."));
        mHeros.add(new Hero("SpiderMan",R.drawable.spiderman, "Spider-Man, tên thật là Peter Parker, là một siêu anh hùng nổi tiếng của Marvel Comics, có được sức mạnh giống nhện sau khi bị một con nhện phóng xạ cắn. Anh sở hữu sức mạnh, tốc độ, sự nhanh nhẹn siêu phàm, khả năng leo tường và thăng bằng."));
        mHeros.add(new Hero("Captain America",R.drawable.captain, "Captain America là một siêu anh hùng của Marvel Comics, ban đầu là Steve Rogers, một thanh niên yếu đuối trong Thế chiến II được tiêm huyết thanh siêu chiến binh, ban cho sức mạnh, tốc độ và khả năng phục hồi vượt trội. Anh nổi tiếng với lòng yêu nước, tinh thần chính nghĩa và lòng dũng cảm."));
        mHeros.add(new Hero("Thanos",R.drawable.thanos, "Thanos là một siêu ác nhân Titan với sức mạnh phi thường, có mục tiêu cân bằng vũ trụ bằng cách xóa sổ một nửa sự sống. Hắn là con trai của Mentor và là thành viên của chủng tộc Eternals, nhưng lại bị dị dạng với làn da tím, lớn lên bị xa lánh và nung nấu triết lý cực đoan về sự sống."));
        mHeros.add(new Hero("Black Panther",R.drawable.black_panter, "Black Panther là danh hiệu của các vị vua của quốc gia biệt lập Wakanda, Châu Phi, nổi tiếng nhất là nhân vật T'Challa, con trai của cựu vua T'Chaka. T'Challa có siêu năng lực nhờ uống Tâm Hình Thảo (Heart-Shaped Herb) và được trang bị bộ giáp vibranium tiên tiến."));
        mHeros.add(new Hero("Hawkeye",R.drawable.hawkeye, "Hawkeye, tên thật là Clinton Francis \"Clint\" Barton, là một siêu anh hùng của Marvel Comics. Anh nổi tiếng với kỹ năng bắn cung siêu việt, được rèn luyện từ nhỏ, và là một thành viên chủ chốt của nhóm Avengers."));
        mHeros.add(new Hero("Scarlet Witch",R.drawable.scarlet, "Scarlet Witch, tên thật là Wanda Maximoff, là một siêu anh hùng có sức mạnh phép thuật khủng khiếp, bao gồm khả năng điều khiển tâm trí, thay đổi thực tại và điều khiển năng lượng."));
        mHeros.add(new Hero("Corvus Glaive",R.drawable.corvus, "Corvus Glaive là một siêu ác nhân thuộc phe Thanos, được mô tả là cánh tay phải và phó tướng tài năng của hắn, là một chiến binh tàn nhẫn và trung thành với bộ óc chiến thuật sắc bén."));
    }
}
