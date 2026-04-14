@Entity
@Data
class HotelService {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name; // напр. "Breakfast", "Spa", "Parking"
    private Double price;
}