package com.example.data

import com.example.model.ArtKind
import com.example.model.Era
import com.example.model.PerceptionMetrics
import com.example.model.SensorySnapshot
import com.example.model.TimelineStatComparison
import com.example.model.WitnessStory

object WitnessRepository {

    val allStories: List<WitnessStory> = listOf(
        WitnessStory(
            id = "mammoth",
            catalogCode = "HS-01",
            animalName = "Voi Ma-mút Lông Xoăn",
            latinName = "Mammuthus primigenius",
            era = Era.PREHISTORIC,
            yearLabel = "40.000 TCN",
            locationLabel = "Thảo nguyên băng Siberia",
            title = "Ngọn Lửa Không Bao Giờ Ngủ",
            humanEventTitle = "Làm chủ lửa & Săn bắt phối hợp",
            hauntingQuote = "Chúng nhỏ bé và không có nanh vuốt, nhưng bóng của chúng biết cầm mặt trời.",
            shortHook = "Loài khổng lồ thống trị kỷ băng hà lần đầu cảm thấy ớn lạnh trước những đốm sáng di chuyển trong đêm.",
            monologueParagraphs = listOf(
                "Hàng trăm mùa đông, cả bầy tôi đi qua những bình nguyên trắng mà không một kẻ nào dám đứng chắn đường. Hổ răng kiếm biết khi nào nên rút lui; bão tuyết chỉ gào rồi tan khi nắng về.",
                "Cho đến một đêm gió đổi chiều, chúng tôi ngửi thấy mùi gì đó không thuộc về mặt đất — mùi của cây cháy và tro ấm. Phía bên kia thung lũng, một chuỗi chấm vàng nhỏ lơ lửng ngay trên lớp tuyết dày.",
                "Chúng không đuổi kịp chúng tôi bằng sức chạy. Chúng đi chậm hơn, gầy gò hơn, run rẩy dưới lớp da không tự mọc lông. Nhưng chúng biết nói chuyện bằng tiếng gió lạ, biết dồn cả đàn về phía vực sâu, và biết chờ đợi lâu hơn cả cơn đói.",
                "Điều khiến người già trong bầy sợ nhất không phải là ngọn giáo bay từ xa. Mà là khi mặt trời lặn, bóng tối không còn thuộc về chúng tôi nữa. Chúng đã mang cả một mảnh ban ngày vào màn đêm."
            ),
            historicalSummary = "Sự mở rộng của người tinh khôn (Homo sapiens) cùng công cụ lao, lửa và chiến thuật phối hợp đã trùng hợp với đợt tuyệt chủng hàng loạt của siêu động vật kỷ Pleistocene.",
            historicalFacts = listOf(
                "Voi ma-mút lông xoăn từng sống rộng khắp Âu – Á và Bắc Mỹ suốt hơn 250.000 năm.",
                "Biến đổi khí hậu cuối kỷ băng hà kết hợp với áp lực săn bắt của con người đã thu hẹp môi trường sống của chúng nhanh chóng.",
                "Quần thể cuối cùng trên đảo Wrangel biến mất khoảng 4.000 năm trước — khi kim tự tháp Ai Cập đã được xây xong."
            ),
            humanTextbookView = "Bình minh của trí tuệ: con người làm chủ lửa, phát triển ngôn ngữ phức tạp và chinh phục vùng đất băng giá khắc nghiệt.",
            animalWitnessView = "Một sinh vật gầy yếu xuất hiện từ phương nam, không bị mùa đông đánh bại và biết biến bóng đêm thành cái bẫy bằng ánh lửa.",
            humanCallsIt = "Kỷ nguyên Khai sáng tiền sử",
            animalUnderstandsIt = "Cơn ác mộng biết cầm lửa",
            sensory = SensorySnapshot(
                sight = "Hàng dài đốm cam lắc lư trên tuyết xám",
                sound = "Tiếng rít lạ và tiếng vỗ gỗ đồng loạt",
                smell = "Khói gỗ thông pha lẫn mùi da thuộc",
                feeling = "Lạnh sống lưng giữa nơi từng an toàn tuyệt đối"
            ),
            metrics = PerceptionMetrics(
                hearingShock = 0.45f,
                habitatLoss = 0.55f,
                skyChange = 0.25f,
                dreadIndex = 0.62f
            ),
            statComparison = TimelineStatComparison(
                label = "Thời gian tồn tại so với biến mất",
                beforeValue = "250.000 năm",
                afterValue = "Chỉ vài thiên niên kỷ",
                note = "Sức bền tiến hóa không theo kịp tốc độ học hỏi của công cụ."
            ),
            dreadScore = 62,
            readingMinutes = 3,
            artKind = ArtKind.MAMMOTH_PHOTO,
            isFeatured = true
        ),
        WitnessStory(
            id = "wolf",
            catalogCode = "HS-02",
            animalName = "Chó Sói Xám",
            latinName = "Canis lupus",
            era = Era.AGRICULTURAL,
            yearLabel = "10.000 TCN",
            locationLabel = "Lưỡi liềm Màu mỡ",
            title = "Hàng Rào Chia Đôi Đồng Cỏ",
            humanEventTitle = "Cách mạng Nông nghiệp & Định cư",
            hauntingQuote = "Hôm qua đồng cỏ là của gió. Sáng nay, con người vẽ những đường thẳng và gọi phần bên trong là của riêng họ.",
            shortHook = "Từ những kẻ đồng hành bên đống lửa, sói hoang bỗng trở thành bóng ma ngoài bờ rào gỗ.",
            monologueParagraphs = listOf(
                "Có một mùa thu rất xa, vài con trong bầy tôi đã bước lại gần vòng sáng ấm áp của họ để nhặt những khúc xương còn sót. Chúng tôi không ngờ rằng bước chân đó sẽ tách dòng giống mình làm hai.",
                "Một nửa ở lại, mắt dịu đi, học cách cúi đầu và lắng nghe tiếng gọi. Nửa còn lại — chúng tôi — giữ lấy rừng sâu. Nhưng rồi con người không chỉ ở yên bên hang đá nữa.",
                "Họ chặt cây, cày nát lớp rễ ngàn năm, và dựng lên những bức tường bằng đá, bằng gai, bao lấy những đàn cừu béo tốt. Không gian mênh mông từng mở ra tới chân trời bỗng bị cắt thành từng ô vuông.",
                "Thật kỳ lạ: chúng tôi săn một con cừu để sống qua mùa đông, họ gọi đó là tội ác. Họ rào cả dòng sông, xua đuổi cả bầy thú khỏi đồng cỏ, lại gọi đó là trật tự."
            ),
            historicalSummary = "Cách mạng Nông nghiệp (Neolithic Revolution) đánh dấu bước chuyển từ săn bắt hái lượm sang định cư, trồng trọt và chăn nuôi — tái định nghĩa hoàn toàn ranh giới giữa thiên nhiên hoang dã và thế giới con người.",
            historicalFacts = listOf(
                "Trước năm 10.000 TCN, động vật hoang dã chiếm gần như toàn bộ sinh khối thú trên cạn.",
                "Định cư nông nghiệp giúp dân số loài người tăng vọt từ khoảng vài triệu lên hàng trăm triệu chỉ trong vài nghìn năm.",
                "Sói xám từng là loài thú có vú phân bố rộng nhất hành tinh trước khi bị đẩy vào những vùng rừng núi xa xôi."
            ),
            humanTextbookView = "Bước nhảy vọt vĩ đại nhất lịch sử: nhân loại tạo ra thặng dư lương thực, làng mạc, chữ viết và nền văn minh.",
            animalWitnessView = "Mặt đất bị chia lô, những người anh em cũ đứng gác ở cổng rào, và sự hoang dã trở thành thứ không còn chỗ đứng.",
            humanCallsIt = "Bình minh của Nền văn minh",
            animalUnderstandsIt = "Ngày mặt đất bị nhốt vào lồng",
            sensory = SensorySnapshot(
                sight = "Những đường rào thẳng tắp cắt ngang đồi cỏ",
                sound = "Tiếng cuốc đá và tiếng sủa của đồng loại đã thuần hóa",
                smell = "Mùi đất mới xới lấn át hương cỏ dại",
                feeling = "Bị đẩy ra ngoài rìa của chính quê hương mình"
            ),
            metrics = PerceptionMetrics(
                hearingShock = 0.50f,
                habitatLoss = 0.72f,
                skyChange = 0.30f,
                dreadIndex = 0.68f
            ),
            statComparison = TimelineStatComparison(
                label = "Phân bổ không gian hoang dã",
                beforeValue = "100% đất mở",
                afterValue = "Bị chia cắt bởi ranh giới",
                note = "Khái niệm 'sở hữu đất' là phát minh đáng sợ nhất với muôn loài."
            ),
            dreadScore = 68,
            readingMinutes = 3,
            artKind = ArtKind.WOLF_CANVAS,
            isFeatured = false
        ),
        WitnessStory(
            id = "horse",
            catalogCode = "HS-03",
            animalName = "Ngựa Thảo Nguyên",
            latinName = "Equus ferus",
            era = Era.AGRICULTURAL,
            yearLabel = "3.500 TCN",
            locationLabel = "Thảo nguyên Pontic–Caspian",
            title = "Dây Cương Trên Lưng Gió",
            humanEventTitle = "Thuần hóa Ngựa & Thời đại Đế chế",
            hauntingQuote = "Họ không học cách chạy nhanh hơn chúng tôi. Họ chỉ học cách khiến đôi chân chúng tôi phải chạy theo giấc mơ của họ.",
            shortHook = "Khoảnh khắc sức mạnh của thảo nguyên bị biến thành động cơ cho chiến xa và những cuộc viễn chinh.",
            monologueParagraphs = listOf(
                "Tổ tiên tôi được sinh ra để biến mất khỏi tầm mắt kẻ săn mồi chỉ bằng ba sải vó. Thảo nguyên không có bức tường nào, và gió là thứ duy nhất đuổi kịp hơi thở của cả đàn.",
                "Rồi một sợi dây da xuất hiện trên sống lưng tôi. Tiếp sau đó là miếng sắt lạnh ngắt kẹp ngang hàm răng. Mỗi lần tôi muốn rẽ về phía cánh đồng xanh, thanh sắt ấy lại nhắc tôi nhớ ai đang cầm hướng đi.",
                "Trên lưng chúng tôi, con người lần đầu đi xa hơn tầm mắt một đời người. Họ băng qua sa mạc, mang theo đồng, sắt, chữ viết và cả những trận chiến mà chúng tôi chưa từng hiểu vì sao phải bắt đầu.",
                "Cái đáng sợ nhất của họ không phải là chiếc roi. Là cách họ khiến đôi mắt một sinh vật tự do quen dần với việc chỉ nhìn thẳng về phía trước, qua hai miếng da che kín bên hông."
            ),
            historicalSummary = "Việc thuần hóa ngựa đã nén lại khoảng cách địa lý toàn cầu, giúp các nền văn minh giao thương, lan truyền ngôn ngữ và xây dựng các đế chế xuyên lục địa trong hàng thiên niên kỷ.",
            historicalFacts = listOf(
                "Trước khi có tàu hỏa và ô tô, tốc độ tối đa của thông tin và quân đội nhân loại chính là tốc độ chạy của một con ngựa.",
                "Dụng cụ hàm thiếc và yên cương cho phép con người kiểm soát hoàn toàn động vật nặng gấp sáu lần mình.",
                "Trong gần 5.000 năm, lịch sử chiến tranh và mở rộng bờ cõi gắn liền với nhịp vó ngựa."
            ),
            humanTextbookView = "Chinh phục khoảng cách: ngựa mở ra kỷ nguyên giao thương, đưa thư, khám phá và hình thành các đế chế vĩ đại.",
            animalWitnessView = "Mất đi tầm nhìn rộng lớn hai bên mắt, đôi chân tự do trở thành cỗ máy phục vụ cho những cơn khát biên giới vô tận.",
            humanCallsIt = "Người bạn đồng hành vĩ đại",
            animalUnderstandsIt = "Khi tự do đeo thêm dây cương",
            sensory = SensorySnapshot(
                sight = "Hai tấm da che khuất cánh đồng phía sau",
                sound = "Tiếng bánh xe gỗ lăn ầm ầm và tiếng tù và đồng",
                smell = "Mùi mồ hôi sắt và bụi đường khô rát",
                feeling = "Vị kim loại lạnh mỗi khi muốn quay đầu"
            ),
            metrics = PerceptionMetrics(
                hearingShock = 0.60f,
                habitatLoss = 0.58f,
                skyChange = 0.28f,
                dreadIndex = 0.66f
            ),
            statComparison = TimelineStatComparison(
                label = "Tốc độ lan truyền quyền lực",
                beforeValue = "5 km/giờ (đi bộ)",
                afterValue = "40 km/giờ (cưỡi ngựa)",
                note = "Mỗi lần con người mượn cơ bắp loài khác, bản đồ thế giới lại rung chuyển."
            ),
            dreadScore = 66,
            readingMinutes = 3,
            artKind = ArtKind.HORSE_CANVAS,
            isFeatured = false
        ),
        WitnessStory(
            id = "whale",
            catalogCode = "HS-04",
            animalName = "Cá Voi Nhà Táng",
            latinName = "Physeter macrocephalus",
            era = Era.INDUSTRIAL,
            yearLabel = "1850",
            locationLabel = "Thái Bình Dương sâu thẳm",
            title = "Những Thành Phố Thắp Bằng Biển Đêm",
            humanEventTitle = "Kỷ nguyên Săn Cá Voi & Dầu Đèn",
            hauntingQuote = "Họ muốn thắp sáng những con phố chưa từng thấy mặt trời, bằng sự im lặng lấy đi từ đáy biển sâu nhất.",
            shortHook = "Giữa lòng đại dương đen kịt, những tiếng hát cổ xưa hàng triệu năm bỗng đứt quãng bởi bóng tàu trên mặt sóng.",
            monologueParagraphs = listOf(
                "Ở độ sâu một nghìn mét, không có ánh sáng, chỉ có nhịp tim đại dương và tiếng gọi của đồng loại dội đi xa hàng trăm dặm. Đó là thư viện âm thanh mà chúng tôi giữ suốt hàng chục triệu năm.",
                "Rồi mặt trời phía trên bắt đầu có những cái bóng hình tam giác đứng yên không gió. Ban đầu, chỉ là những tiếng gỗ cọt kẹt rất xa. Sau đó là những sợi dây thép xuyên thẳng qua trần nước xanh.",
                "Tôi không hiểu người ở trên bờ cần thứ gì trong thân xác khổng lồ của chúng tôi. Tôi không bao giờ bước lên đất liền, không bao giờ chạm vào rừng cây hay nhà cửa của họ.",
                "Về sau gió kể lại rằng dầu từ cơ thể chúng tôi đã cháy trong hàng triệu ngọn đèn đường, để thành phố của họ sáng rực cả đêm đen. Còn biển sâu thì cứ thế im dần."
            ),
            historicalSummary = "Trong thế kỷ 18–19, dầu cá voi là nguồn nhiên liệu thắp sáng và chất bôi trơn công nghiệp quan trọng bậc nhất trước khi dầu mỏ ra đời, kéo theo các đội tàu săn vây khắp các đại dương.",
            historicalFacts = listOf(
                "Cá voi nhà táng sở hữu bộ não lớn nhất trong lịch sử các loài động vật từng tồn tại trên Trái Đất.",
                "Trong kỷ nguyên săn bắt công nghiệp, ước tính hàng triệu con cá voi các loài đã biến mất khỏi đại dương.",
                "Tiếng ồn từ chân vịt tàu máy hiện đại vẫn đang làm đứt gãy đường liên lạc sóng âm dưới đáy biển."
            ),
            humanTextbookView = "Kỷ nguyên ánh sáng đô thị: thương mại hàng hải phát triển, đường phố châu Âu và châu Mỹ rực sáng xuyên đêm.",
            animalWitnessView = "Một bầu trời gỗ và thép trôi lơ lửng ngay trên đầu, săn lùng những sinh vật hiền lành ở tận nơi sâu nhất hành tinh.",
            humanCallsIt = "Ánh sáng của Đô thị hiện đại",
            animalUnderstandsIt = "Cái giá vô hình dưới đáy sâu",
            sensory = SensorySnapshot(
                sight = "Bóng thân tàu đen sẫm chắn ngang ánh trăng mặt nước",
                sound = "Tiếng rít của dây tời thép xé tan bản hòa âm đáy biển",
                smell = "Mùi hắc ín và khói than thoảng xuống mỗi khi ngoi lên thở",
                feeling = "Sự lạc lõng khi tiếng gọi không còn ai đáp lại"
            ),
            metrics = PerceptionMetrics(
                hearingShock = 0.85f,
                habitatLoss = 0.65f,
                skyChange = 0.50f,
                dreadIndex = 0.82f
            ),
            statComparison = TimelineStatComparison(
                label = "Mục đích tiêu thụ năng lượng",
                beforeValue = "Đại dương tối tĩnh lặng",
                afterValue = "Đèn đường rực sáng 24/7",
                note = "Nỗi sợ lớn nhất: bị xóa sổ bởi một loài chưa từng sống cùng mình."
            ),
            dreadScore = 82,
            readingMinutes = 3,
            artKind = ArtKind.WHALE_PHOTO,
            isFeatured = true
        ),
        WitnessStory(
            id = "pigeon",
            catalogCode = "HS-05",
            animalName = "Bồ Câu Di Cư",
            latinName = "Ectopistes migratorius",
            era = Era.INDUSTRIAL,
            yearLabel = "1870–1914",
            locationLabel = "Bắc Mỹ",
            title = "Đám Mây Bị Xóa Sổ",
            humanEventTitle = "Đường sắt, Điện tín & Săn bắt Công nghiệp",
            hauntingQuote = "Có thời điểm bầu trời tối sầm vì cánh chúng tôi suốt ba ngày liền. Vậy mà chỉ một đời người sau, không còn lấy một tiếng vỗ cánh.",
            shortHook = "Làm sao một loài đông đến hàng tỷ cá thể lại có thể biến mất hoàn toàn vào năm 1914?",
            monologueParagraphs = listOf(
                "Chúng tôi từng là một dòng sông lông vũ trôi giữa tầng mây. Con số không có ý nghĩa gì với chúng tôi — chỉ biết rằng nếu nhìn về phía đông hay phía tây, đâu đâu cũng có ánh mắt đồng loại.",
                "Chúng tôi nghĩ sự đông đảo là bất tử. Không một cơn bão, không một bầy chim ưng nào có thể chạm vào rìa của một đám mây lớn đến vậy.",
                "Thế nhưng, con người có thứ đáng sợ hơn cả súng săn: đó là sợi dây đồng treo trên cột gỗ. Khi chúng tôi bay tới một cánh rừng mới, tiếng điện tín đã báo trước cho những đoàn tàu chở đầy thợ săn đang chờ sẵn.",
                "Ngày Martha — con chim cuối cùng của dòng giống tôi — khép mắt trong một cái lồng sắt nhỏ ở sở thú Cincinnati năm 1914, thế giới của con người vẫn tiếp tục chạy. Chỉ có bầu trời là vĩnh viễn mỏng đi."
            ),
            historicalSummary = "Bồ câu di cư (Passenger Pigeon) từng chiếm khoảng 25–40% tổng số chim ở Bắc Mỹ với ước tính 3–5 tỷ cá thể. Nhờ mạng lưới đường sắt và điện tín, loài chim đông đảo nhất hành tinh đã tuyệt chủng chỉ trong chưa đầy nửa thế kỷ.",
            historicalFacts = listOf(
                "Một đàn bồ câu di cư ghi nhận năm 1866 dài gần 500 km và rộng 1,6 km.",
                "Các chuyến tàu hỏa chở hàng tấn chim đông lạnh thẳng về nhà hàng tại các đô thị lớn.",
                "Cá thể cuối cùng tên Martha mất ngày 1/9/1914 tại Sở thú Cincinnati, Hoa Kỳ."
            ),
            humanTextbookView = "Kỳ tích công nghiệp và kết nối: đường sắt xuyên lục địa và điện tín gắn kết mọi vùng đất lại trong tích tắc.",
            animalWitnessView = "Mạng lưới báo tin vô hình khiến không còn một cánh rừng nào trên lục địa đủ xa để ẩn náu.",
            humanCallsIt = "Kỷ nguyên Kết nối Công nghiệp",
            animalUnderstandsIt = "Khi số lượng hàng tỷ vẫn là quá ít",
            sensory = SensorySnapshot(
                sight = "Cánh đồng trống trơn thay cho rừng sồi cổ thụ",
                sound = "Sự im lặng đột ngột nơi từng rền vang tiếng vỗ cánh",
                smell = "Mùi khói than từ những đoàn tàu chạy dọc đường ray",
                feeling = "Cô độc tuyệt đối trong chiếc lồng kính cuối cùng"
            ),
            metrics = PerceptionMetrics(
                hearingShock = 0.78f,
                habitatLoss = 0.96f,
                skyChange = 0.92f,
                dreadIndex = 0.93f
            ),
            statComparison = TimelineStatComparison(
                label = "Dân số cá thể Bắc Mỹ",
                beforeValue = "~5 tỷ cá thể",
                afterValue = "0 (tuyệt chủng 1914)",
                note = "Chưa đầy 50 năm từ 'che kín bầu trời' về con số không tròn trĩnh."
            ),
            dreadScore = 93,
            readingMinutes = 4,
            artKind = ArtKind.PIGEON_CANVAS,
            isFeatured = false
        ),
        WitnessStory(
            id = "war_bird",
            catalogCode = "HS-06",
            animalName = "Bồ Câu Đưa Thư",
            latinName = "Columba livia (Cher Ami)",
            era = Era.INDUSTRIAL,
            yearLabel = "1918",
            locationLabel = "Rừng Argonne, Pháp",
            title = "Bầu Trời Sắt Và Khói Độc",
            humanEventTitle = "Thế chiến Thứ nhất",
            hauntingQuote = "Tôi không biết quốc kỳ nào là đúng. Tôi chỉ biết mặt đất bỗng biết nổ, và bầu trời thì đặc quánh mùi lưu huỳnh.",
            shortHook = "Giữa trận địa máy móc của Thế chiến I, những cánh chim nhỏ phải bay xuyên qua cơn bão kim loại để chuyển đi tin sống còn.",
            monologueParagraphs = listOf(
                "Họ gắn một ống kim loại nhỏ xíu vào chân tôi, vuốt nhẹ lên bộ lông xám rồi ném tôi thẳng lên bầu trời không còn một nhánh cây xanh nào.",
                "Tôi quen tìm đường về nhà bằng từ trường Trái Đất và ánh mặt trời dịu nhẹ. Nhưng ngày hôm đó, không có mặt trời — chỉ có những đám khói vàng nằm thấp sát bùn đất, và âm thanh như thể sấm sét đã rơi hẳn xuống trần gian.",
                "Điều kỳ lạ khiến tôi run rẩy nhất là: con người không còn đi săn loài khác nữa. Họ đang tự dựng lên hàng nghìn cỗ máy sắt thép chỉ để đối mặt với chính đồng loại mình.",
                "Khi tôi đáp xuống chuồng tin với đôi cánh rách tả tơi, người ta vỗ tay và gắn cho tôi một tấm huy chương sáng lấp lánh. Nhưng điều duy nhất tôi mong muốn chỉ là một bầu trời bình thường không có tiếng gầm."
            ),
            historicalSummary = "Trong Thế chiến I, hàng trăm nghìn bồ câu đưa thư, ngựa và chó đã bị cuốn vào cuộc chiến cơ giới hóa đầu tiên của nhân loại. Chú bồ câu Cher Ami nổi tiếng đã bay vượt 40 km trong 25 phút qua làn hỏa lực để cứu gần 200 binh lính.",
            historicalFacts = listOf(
                "Khoảng 8 triệu con ngựa và hơn 100.000 bồ câu đưa thư được huy động trong suốt Thế chiến I.",
                "Đây là cuộc chiến đầu tiên chứng kiến vũ khí cơ giới quy mô lớn làm thay đổi vĩnh viễn diện mạo đất đai châu Âu.",
                "Nhiều loài chim nhỏ trở thành thiết bị liên lạc cuối cùng khi dây điện thoại mặt đất bị cắt đứt hoàn toàn."
            ),
            humanTextbookView = "Những bài học lịch sử về chiến tranh hiện đại, tinh thần dũng cảm và các bước ngoặt địa chính trị toàn cầu.",
            animalWitnessView = "Mùa xuân bị thay thế bằng bùn xám, khói lạ và những cơn sấm kim loại không bao giờ dừng.",
            humanCallsIt = "Huy chương cho lòng quả cảm",
            animalUnderstandsIt = "Cơn ác mộng giữa bầu trời nhân tạo",
            sensory = SensorySnapshot(
                sight = "Hàng cây trơ trụi không còn một chiếc lá",
                sound = "Tiếng rít chát chúa vọng lại từ mọi hướng",
                smell = "Mùi khét hóa chất và đất bùn bị lật tung",
                feeling = "Rối loạn phương hướng khi từ trường nhiễu loạn"
            ),
            metrics = PerceptionMetrics(
                hearingShock = 0.96f,
                habitatLoss = 0.85f,
                skyChange = 0.88f,
                dreadIndex = 0.89f
            ),
            statComparison = TimelineStatComparison(
                label = "Âm lượng thế giới tự nhiên",
                beforeValue = "Gió & tiếng chim (~40 dB)",
                afterValue = "Chiến trường cơ giới (>140 dB)",
                note = "Khoảnh khắc con người biến bầu trời yên tĩnh thành vùng cấm bay."
            ),
            dreadScore = 89,
            readingMinutes = 3,
            artKind = ArtKind.WAR_BIRD_CANVAS,
            isFeatured = false
        ),
        WitnessStory(
            id = "crow",
            catalogCode = "HS-07",
            animalName = "Quạ Đen",
            latinName = "Corvus macrorhynchos",
            era = Era.ATOMIC,
            yearLabel = "08/1945",
            locationLabel = "Hiroshima & Thái Bình Dương",
            title = "Mặt Trời Thứ Hai",
            humanEventTitle = "Bình minh của Kỷ nguyên Nguyên tử",
            hauntingQuote = "Tôi đã sống cả trăm mùa hạ trên mái đền gỗ. Nhưng chưa bao giờ thấy một bình minh mọc lên từ dưới mặt đất.",
            shortHook = "Giây phút lặng người của một loài chim thông minh khi thấy con người cầm được sức mạnh của các vì sao.",
            monologueParagraphs = listOf(
                "Loài quạ chúng tôi ghi nhớ rất lâu. Chúng tôi nhớ gương mặt người từng ném đá, nhớ mái nhà nào luôn để lại vài hạt cơm sau cơn mưa, và nhớ chính xác góc nắng mỗi buổi sáng.",
                "Buổi sáng tháng tám ấy vốn rất xanh. Tiếng ve kêu đều đặn trên những tán thông quanh bờ sông. Cho đến khi không gian đột nhiên sáng trắng đến mức chính mặt trời trên cao cũng biến mất.",
                "Không có tiếng gầm nào vang lên trước. Chỉ là một khoảng lặng tuyệt đối — thứ im lặng nặng đến mức cả đàn chim đứng khựng trên không trung. Rồi bức tường gió ấm ập tới, mang theo đám mây kỳ dị cao vượt lên trên cả những tầng mây chúng tôi từng bay.",
                "Từ ngày đó, mỗi lần nhìn lên bầu trời trong vắt, tôi lại nhớ rằng loài vật nhỏ bé dưới kia giờ đã biết cách tạo ra một ngôi sao thứ hai ngay giữa lòng Trái Đất."
            ),
            historicalSummary = "Tháng 7–8 năm 1945 đánh dấu lần đầu tiên nhân loại giải phóng năng lượng hạt nhân quy mô lớn (thử nghiệm Trinity và hai quả bom tại Hiroshima, Nagasaki), mở ra kỷ nguyên mà một loài sinh vật duy nhất nắm giữ khả năng làm thay đổi khí quyển toàn cầu.",
            historicalFacts = listOf(
                "Hơn 2.000 vụ thử hạt nhân đã diễn ra trên khí quyển, đại dương và dưới lòng đất từ 1945 đến cuối thế kỷ XX.",
                "Bụi phóng xạ từ các vụ thử khí quyển vẫn để lại dấu vết trong lớp băng cổ và san hô trên toàn thế giới.",
                "Các nhà địa chất xem năm 1945–1950 là một trong những mốc ứng viên mở đầu 'Kỷ Nhân Sinh' (Anthropocene)."
            ),
            humanTextbookView = "Đỉnh cao vật lý hiện đại: nhân loại giải mã được bí mật sâu nhất của nguyên tử và cấu trúc vũ trụ.",
            animalWitnessView = "Mặt trời mọc ngay dưới chân mình, kéo theo sự im lặng vượt quá mọi cơn bão từng tồn tại trên Trái Đất.",
            humanCallsIt = "Thành tựu vật lý vĩ đại",
            animalUnderstandsIt = "Khi một loài nắm quyền tắt mặt trời",
            sensory = SensorySnapshot(
                sight = "Chớp sáng trắng nuốt trọn cả bóng cây lẫn bầu trời",
                sound = "Một nhịp lặng kỳ quái trước luồng gió ầm ập",
                smell = "Mùi ozone nồng nặc và tro giấy nguội lạnh",
                feeling = "Nỗi kính sợ lạnh lẽo trước quyền năng vượt ngoài tự nhiên"
            ),
            metrics = PerceptionMetrics(
                hearingShock = 0.98f,
                habitatLoss = 0.92f,
                skyChange = 1.0f,
                dreadIndex = 0.99f
            ),
            statComparison = TimelineStatComparison(
                label = "Sức mạnh giải phóng một khoảnh khắc",
                beforeValue = "Lửa gỗ & sấm sét tự nhiên",
                afterValue = "Năng lượng lõi nguyên tử",
                note = "Mức độ kinh hãi đạt đỉnh tuyệt đối trong toàn bộ hồ sơ."
            ),
            dreadScore = 99,
            readingMinutes = 4,
            artKind = ArtKind.CROW_PHOTO,
            isFeatured = true
        ),
        WitnessStory(
            id = "laika",
            catalogCode = "HS-08",
            animalName = "Chó Laika",
            latinName = "Canis lupus familiaris",
            era = Era.ATOMIC,
            yearLabel = "03/11/1957",
            locationLabel = "Quỹ đạo Trái Đất tầm thấp",
            title = "Kẻ Lang Thang Trên Bầu Trời Lạnh",
            humanEventTitle = "Sputnik 2 & Cuộc chạy đua Không gian",
            hauntingQuote = "Họ đặt cho tôi cái tên nghe như tiếng sủa vui. Rồi họ khép cánh cửa sắt lại và gửi tôi đi một mình qua nơi không có mùi gió.",
            shortHook = "Một chú chó hoang đường phố Moscow trở thành sinh vật đầu tiên quay quanh Trái Đất — trên chuyến tàu một chiều.",
            monologueParagraphs = listOf(
                "Trước đó không lâu, tôi vẫn còn lang thang tìm chút ấm áp dưới bậc cửa những con phố đầy tuyết ở Moscow. Khi người ta bế tôi lên, cho ăn ấm và vuốt ve đôi tai, tôi đã tưởng mình cuối cùng cũng có một mái nhà.",
                "Tôi không biết tại sao buồng ngủ mới lại chật đến thế, và vì sao quanh tôi có quá nhiều đồng hồ kim loại kêu tích tắc. Khi mặt đất bắt đầu gào thét đẩy tôi thẳng lên cao, nhịp tim tôi đập nhanh gấp ba lần bình thường.",
                "Rồi tiếng gầm biến mất. Mọi thứ lơ lửng không còn trọng lượng. Qua ô cửa kính tròn nhỏ xíu, tôi thấy cả mặt đất xanh ngắt cuộn tròn lại thành một quả cầu lặng lẽ — nơi có tuyết, có những con phố quen và bàn tay người đã vuốt đầu tôi hôm trước.",
                "Người ta bảo đó là khoảnh khắc vinh quang mở ra kỷ nguyên vũ trụ. Với tôi, đó chỉ là căn phòng càng lúc càng nóng, và một tiếng gọi về nhà không bao giờ có người mở cửa."
            ),
            historicalSummary = "Ngày 3/11/1957, chú chó hoang Laika được đưa lên quỹ đạo trên tàu Sputnik 2 mà chưa có công nghệ thu hồi an toàn. Nhiều thập kỷ sau, các nhà khoa học tham gia dự án mới công khai sự tiếc nuối sâu sắc về chuyến bay này.",
            historicalFacts = listOf(
                "Laika nặng chỉ khoảng 5 kg, được chọn vì tính cách hiền lành và sức chịu đựng bền bỉ trên đường phố Moscow.",
                "Sputnik 2 không được thiết kế hệ thống quay trở lại khí quyển an toàn từ ngay bản vẽ đầu tiên.",
                "Năm 1998, nhà khoa học Oleg Gazenko chia sẻ: 'Thời gian càng trôi, tôi càng tiếc nuối. Chúng tôi không nên làm vậy.'"
            ),
            humanTextbookView = "Bước chân đầu tiên vươn ra ngoài bầu khí quyển: chiến thắng khoa học mở màn kỷ nguyên thám hiểm vũ trụ.",
            animalWitnessView = "Niềm tin ngây thơ của một sinh vật đi lạc bị đặt vào buồng sắt một chiều hướng thẳng về khoảng không vô tận.",
            humanCallsIt = "Huyền thoại Chinh phục Vũ trụ",
            animalUnderstandsIt = "Chuyến đi không có đường về",
            sensory = SensorySnapshot(
                sight = "Trái Đất xanh thẳm nhỏ dần qua ô kính tròn bằng đồng",
                sound = "Tiếng rít động cơ rồi đến sự im lặng tuyệt đối của chân không",
                smell = "Mùi kim loại nóng và không khí nhân tạo khô khốc",
                feeling = "Nỗi chờ đợi một bàn tay quen mở cửa lồng"
            ),
            metrics = PerceptionMetrics(
                hearingShock = 0.88f,
                habitatLoss = 1.0f,
                skyChange = 1.0f,
                dreadIndex = 0.95f
            ),
            statComparison = TimelineStatComparison(
                label = "Khoảng cách xa nhà nhất",
                beforeValue = "Vài con phố ở Moscow",
                afterValue = "1.600 km ngoài không gian",
                note = "Chuyến bay chứng minh tham vọng con người có thể vượt lên cả lòng thương."
            ),
            dreadScore = 95,
            readingMinutes = 4,
            artKind = ArtKind.LAIKA_PHOTO,
            isFeatured = true
        ),
        WitnessStory(
            id = "orangutan",
            catalogCode = "HS-09",
            animalName = "Đười Ươi Borneo",
            latinName = "Pongo pygmaeus",
            era = Era.MODERN,
            yearLabel = "1990–Hiện tại",
            locationLabel = "Rừng mưa nhiệt đới Borneo",
            title = "Khu Rừng Biến Thành Tiếng Gào Kim Loại",
            humanEventTitle = "Khai thác rừng & Đô thị hóa toàn cầu",
            hauntingQuote = "Tôi mất bảy năm để dạy con mình nhớ tên từng cây trái. Họ chỉ mất bảy phút để biến cả góc rừng ấy thành bãi đất bằng.",
            shortHook = "Giữa những tán cây cổ thụ trăm năm tuổi, bóng tối mát lành đang nhường chỗ cho nắng gắt và những hàng cây thẳng tắp.",
            monologueParagraphs = listOf(
                "Chúng tôi là những người làm vườn của tầng lá cao. Mỗi khi quả sung chín, hạt giống lại theo dấu chân chúng tôi rơi xuống đất ẩm. Cả khu rừng này là ký ức của biết bao thế hệ trước.",
                "Một buổi sáng, âm thanh kỳ quặc bắt đầu vang lên ở bìa rừng phía nam. Nó không giống tiếng cây đổ trong bão — bão luôn dừng lại sau vài giờ. Thứ này kêu đều đều từ sáng đến chiều, và không hề biết mệt.",
                "Những thân cây lớn gấp năm vòng tay người rung lên rồi ngã xuống cùng lúc. Chúng tôi leo lên cao hơn, cao hơn nữa, nhưng dần chẳng còn cành nào nối sang cành nào để bỏ trốn.",
                "Thay cho mái vòm xanh mát của trăm loài, họ trồng lên đúng một loại cây giống hệt nhau, xếp ngay hàng thẳng lối như một đội quân im lặng. Trong sự ngăn nắp đáng sợ đó, không còn chỗ cho cả tiếng chim."
            ),
            historicalSummary = "Kể từ cuối thế kỷ XX, diện tích rừng mưa nguyên sinh ở Đông Nam Á và Amazon bị thu hẹp mạnh để phục vụ khai thác gỗ, nông nghiệp độc canh và nhu cầu tiêu dùng toàn cầu của xã hội hiện đại.",
            historicalFacts = listOf(
                "Rừng mưa nhiệt đới Borneo là một trong những hệ sinh thái cổ xưa nhất hành tinh — khoảng 130 triệu năm tuổi.",
                "Đười ươi mẹ nuôi và dạy con sống sót suốt 6–8 năm, thời gian gắn bó dài nhất trong các loài động vật ngoài con người.",
                "Mất nơi ở và sinh cảnh phân mảnh khiến nhiều quần thể đười ươi bị cô lập trong các 'đảo rừng' nhỏ."
            ),
            humanTextbookView = "Tăng trưởng chuỗi cung ứng toàn cầu: đáp ứng thực phẩm, mỹ phẩm và tiện nghi hằng ngày cho 8 tỷ người.",
            animalWitnessView = "Mười ba nghìn vạn năm cổ thụ bị xóa sạch để đổi lấy những sản phẩm dùng vài phút trên kệ siêu thị.",
            humanCallsIt = "Khai mở kinh tế & Tiện nghi",
            animalUnderstandsIt = "Khi mái nhà cổ xưa hóa thành bãi trống",
            sensory = SensorySnapshot(
                sight = "Nắng gắt chói chang chiếu thẳng xuống nền đất trơ trụi",
                sound = "Tiếng cưa máy và xích sắt vang vọng suốt ngày dài",
                smell = "Mùi nhựa cây mới đứt pha khói dầu diesel",
                feeling = "Chới với khi cây cuối cùng rung lên dưới chân"
            ),
            metrics = PerceptionMetrics(
                hearingShock = 0.82f,
                habitatLoss = 0.94f,
                skyChange = 0.72f,
                dreadIndex = 0.90f
            ),
            statComparison = TimelineStatComparison(
                label = "Thời gian trưởng thành vs đốn hạ",
                beforeValue = "100+ năm tạo tán rừng",
                afterValue = "7 phút dọn sạch mặt đất",
                note = "Sự bất cân xứng giữa tốc độ hủy diệt và tốc độ hồi sinh."
            ),
            dreadScore = 90,
            readingMinutes = 3,
            artKind = ArtKind.ORANGUTAN_CANVAS,
            isFeatured = false
        ),
        WitnessStory(
            id = "turtle",
            catalogCode = "HS-10",
            animalName = "Rùa Biển Xanh",
            latinName = "Chelonia mydas",
            era = Era.MODERN,
            yearLabel = "2020s",
            locationLabel = "Đại dương toàn cầu",
            title = "Những Con Sứa Trắng Không Tan",
            humanEventTitle = "Kỷ nguyên Nhựa & Biến đổi Khí hậu",
            hauntingQuote = "Hàng trăm triệu năm đại dương dạy chúng tôi nhận ra thức ăn. Nhưng không một giác quan nào cảnh báo được thứ trôi nổi không bao giờ mục nát.",
            shortHook = "Rùa biển đã sống sót qua cả thiên thạch từng xóa sổ khủng long — nhưng lại bối rối trước một chiếc túi nilon.",
            monologueParagraphs = listOf(
                "Loài của chúng tôi đã lặng lẽ bơi qua biển xanh từ trước khi dãy Himalaya kịp nhô lên khỏi mặt nước. Chúng tôi từng nhìn thấy những kỷ băng hà đến rồi đi, từng vượt qua cả ngày bầu trời tối sầm vì tro bụi.",
                "Mỗi mùa sinh sản, tôi vẫn quay lại đúng bãi cát nơi mình từng chui ra khỏi vỏ trứng ba mươi năm trước. Nhưng đêm nay, trăng trên biển đã thua ánh sáng vàng chói từ những tòa nhà cao tầng sát bờ.",
                "Các con tôi mới nở cứ thế bò ngược về phía những ngọn đèn thành phố thay vì chạy ra với tiếng sóng vỗ. Còn tôi, bơi giữa dòng hải lưu ấm bất thường, lại thấy những đàn 'sứa trắng' trong suốt trôi dài vô tận.",
                "Con người đáng sợ nhất không phải lúc họ cầm giáo hay súng. Mà là khi họ chẳng hề cố ý làm hại ai — họ chỉ vứt đi những thứ quá rẻ tiền, để lại một hành tinh ngập đầy bóng ma không chịu biến mất."
            ),
            historicalSummary = "Rùa biển đã tồn tại hơn 100 triệu năm, nhưng hiện đối mặt cùng lúc với rác thải nhựa không phân hủy, ô nhiễm ánh sáng bờ biển và nhiệt độ cát tăng cao làm mất cân bằng giới tính thế hệ non.",
            historicalFacts = listOf(
                "Hàng triệu tấn nhựa trôi ra đại dương mỗi năm và vỡ vụn thành vi nhựa tồn tại hàng trăm năm.",
                "Rùa con mới nở định hướng ra biển dựa vào ánh sáng phản chiếu tự nhiên của mặt trăng trên mặt nước.",
                "Nhiệt độ ấp cát quyết định giới tính rùa con; cát càng nóng, tỷ lệ cá thể đực sinh ra càng sụt giảm nghiêm trọng."
            ),
            humanTextbookView = "Sự tiện lợi của kỷ nguyên tiêu dùng hiện đại: bao bì dùng một lần, du lịch ven biển rực rỡ và nhịp sống nhanh.",
            animalWitnessView = "Một di sản vô hình mang tên rác thải âm thầm bẫy lấy loài vật cổ xưa từng sống sót qua cả thời đại khủng long.",
            humanCallsIt = "Tiện nghi dùng một lần",
            animalUnderstandsIt = "Thứ di sản không bao giờ phân hủy",
            sensory = SensorySnapshot(
                sight = "Dải sáng thành phố lấn át ánh trăng dẫn lối ra biển",
                sound = "Âm thanh sóng dịu nhẹ bị lấp bởi tiếng động cơ ven bờ",
                smell = "Mùi nước ấm lạ thường thiếu đi vị rong biển cũ",
                feeling = "Lạc đường giữa đại dương đã thuộc nằm lòng suốt 100 triệu năm"
            ),
            metrics = PerceptionMetrics(
                hearingShock = 0.56f,
                habitatLoss = 0.80f,
                skyChange = 0.78f,
                dreadIndex = 0.86f
            ),
            statComparison = TimelineStatComparison(
                label = "Sức bền lịch sử vs thử thách mới",
                beforeValue = "100+ triệu năm tồn tại",
                afterValue = "70 năm kỷ nguyên nhựa",
                note = "Kẻ thù nguy hiểm nhất đôi khi chỉ là sự vô tâm tiện lợi mỗi ngày."
            ),
            dreadScore = 86,
            readingMinutes = 3,
            artKind = ArtKind.TURTLE_CANVAS,
            isFeatured = false
        )
    )
}
