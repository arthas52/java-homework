package semester1.practice10;

import java.util.Arrays;
import java.util.Locale;
import java.util.Scanner;

public class Practice10 {

    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {
            choice = readInt("\nВведіть номер завдання (1-40) або 0 для виходу: ");
            System.out.println();
            switch (choice) {
                case 0 -> System.out.println("Роботу завершено.");
                case 1 -> task1();
                case 2 -> task2();
                case 3 -> task3();
                case 4 -> task4();
                case 5 -> task5();
                case 6 -> task6();
                case 7 -> task7();
                case 8 -> task8();
                case 9 -> task9();
                case 10 -> task10();
                case 11 -> task11();
                case 12 -> task12();
                case 13 -> task13();
                case 14 -> task14();
                case 15 -> task15();
                case 16 -> task16();
                case 17 -> task17();
                case 18 -> task18();
                case 19 -> task19();
                case 20 -> task20();
                case 21 -> task21();
                case 22 -> task22();
                case 23 -> task23();
                case 24 -> task24();
                case 25 -> task25();
                case 26 -> task26();
                case 27 -> task27();
                case 28 -> task28();
                case 29 -> task29();
                case 30 -> task30();
                case 31 -> task31();
                case 32 -> task32();
                case 33 -> task33();
                case 34 -> task34();
                case 35 -> task35();
                case 36 -> task36();
                case 37 -> task37();
                case 38 -> task38();
                case 39 -> task39();
                case 40 -> task40();
                default -> System.out.println("Такого завдання немає.");
            }
        } while (choice != 0);
        scanner.close();
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Помилка: введіть ціле число!");
            }
        }
    }

    static String f(double value) {
        return String.format(Locale.US, "%.2f", value);
    }

    // ===== Блок 1: Динамічний поліморфізм =====

    private static void task1() {
        PaymentInstrument[] payments = {
                new BankCardInstrument("Іван"),
                new CryptoTokenInstrument("Олена", 120.0),
                new IbanDirectInstrument("Максим")
        };
        for (PaymentInstrument payment : payments) {
            System.out.println(payment.getClass().getSimpleName() + ": платіж 10000 -> всього "
                    + f(payment.processPayment(10000)) + " грн (комісія " + f(payment.calculateFee(10000)) + ")");
        }
    }

    static Shape2D findMaxAreaShape(Shape2D[] shapes) {
        Shape2D best = shapes[0];
        for (Shape2D shape : shapes) {
            if (shape.getArea() > best.getArea()) {
                best = shape;
            }
        }
        return best;
    }

    private static void task2() {
        Shape2D[] shapes = {new CircleShape(3), new RectangleShape(4, 5), new EquilateralTriangleShape(6)};
        for (Shape2D shape : shapes) {
            System.out.println(shape.getClass().getSimpleName() + ": S=" + f(shape.getArea()) + ", P=" + f(shape.getPerimeter()));
        }
        System.out.println("Найбільша площа: " + findMaxAreaShape(shapes).getClass().getSimpleName());
    }

    private static void task3() {
        VectorMathOverload math = new VectorMathOverload();
        System.out.println("norm(-5) = " + math.norm(-5.0));
        System.out.println("norm(3, 4) = " + math.norm(3.0, 4.0));
        System.out.println("norm({1, 2, 2}) = " + math.norm(new double[]{1, 2, 2}));
        BinaryOperation[] ops = {new AddOp(), new MultiplyOp(), new HypotenuseOp()};
        for (BinaryOperation op : ops) {
            System.out.println(op.getClass().getSimpleName() + ".apply(3, 4) = " + op.apply(3.0, 4.0));
        }
    }

    static void broadcastAlert(NotificationSender[] senders, String alertText) {
        for (NotificationSender sender : senders) {
            System.out.println(sender.send(alertText));
        }
    }

    private static void task4() {
        NotificationSender[] senders = {
                new EmailSender("ivan@mail.com"),
                new SmsSender("+380501234567"),
                new TelegramBotSender("@ivan")
        };
        broadcastAlert(senders, "Увага! Сервер недоступний. " + "Це довге повідомлення, щоб перевірити обрізання SMS до 70 символів у каналі.");
    }

    private static void task5() {
        ShippingTariff[] tariffs = {new RoadTruckTariff(), new AirCargoTariff(), new RailFreightTariff()};
        ShippingTariff best = tariffs[0];
        for (ShippingTariff tariff : tariffs) {
            double cost = tariff.calculateCost(250, 600);
            System.out.println(tariff.getClass().getSimpleName() + ": " + f(cost) + " грн");
            if (cost < best.calculateCost(250, 600)) {
                best = tariff;
            }
        }
        System.out.println("Найвигідніший тариф: " + best.getClass().getSimpleName());
    }

    private static void task6() {
        DifferentiableFunction[] functions = {
                new QuadraticParabola(1, -2, 1),
                new NaturalLogFunction(3),
                new ExponentialGrowth(2, 0.5)
        };
        for (DifferentiableFunction fn : functions) {
            System.out.println(fn.getClass().getSimpleName() + ": f(2) = " + f(fn.f(2.0)) + ", f'(2) = " + f(fn.derivativeAt(2.0)));
        }
    }

    static String buildPage(UiWidget[] elements) {
        String page = "<html><body>\n";
        for (UiWidget widget : elements) {
            page += "  " + widget.renderHtml() + "\n";
        }
        return page + "</body></html>";
    }

    private static void task7() {
        UiWidget[] elements = {
                new ButtonWidget("btn1", 100, 30, "Надіслати"),
                new TextInputWidget("input1", 200, 30, "Введіть ім'я"),
                new ProgressBarWidget("bar1", 300, 20, 65)
        };
        System.out.println(buildPage(elements));
    }

    private static void task8() {
        IndustrialAsset[] workshop = {
                new LinearDepreciationAsset("Токарний верстат", 100000, 10),
                new DecliningBalanceAsset("Прес", 200000, 8, 0.2)
        };
        double total = 0;
        for (IndustrialAsset asset : workshop) {
            double book = asset.getBookValueAfterYears(3);
            System.out.println(asset.getName() + ": залишкова вартість після 3 років = " + f(book));
            total += book;
        }
        System.out.println("Сумарна залишкова вартість цеху: " + f(total));
    }

    // ===== Блок 2: Інтерфейси =====

    static double computeAverage(Measurable[] items) {
        double sum = 0;
        for (Measurable item : items) {
            sum += item.getMeasure();
        }
        return sum / items.length;
    }

    private static void task9() {
        Measurable[] items = {new BankVault(120.5), new HighwayRoute(340), new CpuCore(4.8)};
        System.out.println("Середнє значення вимірів: " + f(computeAverage(items)));
    }

    private static void task10() {
        EnergyConvertible body = new KineticBody(1000, 20);
        EnergyConvertible battery = new BatteryCell(500);
        System.out.println("Кінетична енергія: " + body.getEnergyJoules() + " Дж = " + f(body.getEnergyKwh()) + " кВт·год");
        System.out.println("Батарея: " + battery.getEnergyJoules() + " Дж = " + f(battery.getEnergyKwh()) + " кВт·год");
        System.out.println("Швидкість світла: " + EnergyConvertible.SPEED_OF_LIGHT);
    }

    static void testFlight(Flyable f) {
        f.takeOff();
        System.out.println("Макс. висота: " + f.getMaxAltitude() + " м");
    }

    static void testDiving(Swimmable s) {
        s.dive(15);
        System.out.println("Макс. глибина: " + s.getMaxDepth() + " м");
    }

    static void logPosition(GpsTrackable g) {
        System.out.println("GPS: " + g.getCoordinates());
    }

    private static void task11() {
        AmphibiousRescueDrone drone = new AmphibiousRescueDrone();
        testFlight(drone);
        testDiving(drone);
        logPosition(drone);
    }

    private static void task12() {
        DataValidator email = new EmailValidator();
        DataValidator positive = new PositiveNumberValidator();
        System.out.println("Email 'a@b.com': " + email.isValid("a@b.com"));
        System.out.println("Email 'abc': " + email.isValid("abc"));
        System.out.println("validateOrDefault('abc'): " + email.validateOrDefault("abc", "unknown@mail.com"));
        System.out.println("Число '15': " + positive.isValid("15"));
        System.out.println("Число '-4': " + positive.isValid("-4"));
        System.out.println("isNotNullOrBlank(' '): " + DataValidator.isNotNullOrBlank(" "));
    }

    private static void task13() {
        EmergencyBeacon beacon = new EmergencyBeacon();
        System.out.println(beacon.emitAlert());
    }

    private static void task14() {
        EscrowSmartContract contract = new EscrowSmartContract();
        System.out.println("Підпис вірний: " + contract.verifySignature("secret-key"));
        System.out.println("Виконання контракту (gas 50000): " + contract.executeContract(50000));
        System.out.println("Журнал: " + contract.getAuditTrail());
    }

    static void applyGlobalTransform(Transformable2D[] objects, double dx, double dy, double scaleFactor) {
        for (Transformable2D object : objects) {
            object.translate(dx, dy);
            object.scale(scaleFactor);
        }
    }

    private static void task15() {
        Transformable2D[] scene = {new BoundingBox(0, 0, 4, 6), new CircleRegion(1, 1, 2)};
        System.out.println("До: " + Arrays.toString(scene));
        applyGlobalTransform(scene, 5, -3, 2);
        System.out.println("Після (зсув 5; -3, масштаб x2): " + Arrays.toString(scene));
    }

    private static void task16() {
        DataExportable[] records = {
                new StudentGradeRecord("Олена", 41, 4.8),
                new WeatherObservation("Київ", 18.5, 65)
        };
        System.out.println("JSON:");
        for (DataExportable record : records) {
            System.out.println("  " + record.toJson());
        }
        System.out.println("CSV:");
        for (DataExportable record : records) {
            System.out.println("  " + record.toCsvRow());
        }
    }

    // ===== Блок 3: abstract class + interface =====

    private static void task17() {
        AbstractBird[] birds = {new Falcon(0.9), new EmperorPenguin(30)};
        for (AbstractBird bird : birds) {
            System.out.println(bird.species + ": " + bird.makeSound());
        }
        FlyableUnit[] flyers = {new Falcon(0.9), new CargoPlane()};
        for (FlyableUnit flyer : flyers) {
            System.out.println(flyer.getClass().getSimpleName() + " летить зі швидкістю " + flyer.getFlightSpeedKmh() + " км/год");
        }
        System.out.println("Пінгвін пірнає на " + new EmperorPenguin(30).getDiveDepthMeters() + " м");
    }

    private static void task18() {
        AbstractSmartAppliance[] house = {
                new SmartLedChandelier("Вітальня", "LED-X", 12),
                new SmartUnderfloorHeating("Кухня", "Heat-2000", 800)
        };
        double total = 0;
        for (AbstractSmartAppliance appliance : house) {
            appliance.poweredOn = true;
            System.out.println(appliance.getRoom() + ": " + f(appliance.getCurrentWatts()) + " Вт");
            total += appliance.getCurrentWatts();
        }
        System.out.println("Сумарне споживання: " + f(total) + " Вт");
    }

    private static void task19() {
        AbstractFinancialInstrument[] portfolio = {
                new TechGrowthStock("NVDA", 10, 4500),
                new BlueChipStock("KO", 100, 2200, 3.0),
                new FixedTermDeposit("DEP-1", 1, 200000, 14.0)
        };
        for (AbstractFinancialInstrument instrument : portfolio) {
            String line = instrument.getTicker() + ": вартість " + f(instrument.getMarketValueUah()) + " грн";
            if (instrument instanceof DividendPaying dp) {
                line += ", річний дохід " + f(dp.calculateAnnualDividend()) + " грн";
            }
            if (instrument instanceof Tradable) {
                line += ", торгується на біржі";
            }
            System.out.println(line);
        }
    }

    private static void task20() {
        Vec2D v = new Vec2D(3, 4);
        AbstractVectorOperator[] operators = {new Rotation2DOperator(Math.PI / 2), new ProjectionXOperator()};
        for (AbstractVectorOperator op : operators) {
            Vec2D result = op.transform(v);
            System.out.println(op.getName() + ": " + v + " -> " + result);
            if (op instanceof InvertibleOperator inv) {
                System.out.println("  Зворотне: " + inv.inverseTransform(result));
            } else {
                System.out.println("  Оператор незворотний");
            }
        }
    }

    private static void task21() {
        AbstractVehicle[] fleet = {
                new ElectricCityBus("AA1111", 60, 300),
                new DieselDumpTruck("BB2222", 25),
                new CargoPassengerVan("CC3333", 1.2, 3)
        };
        for (AbstractVehicle vehicle : fleet) {
            String info = vehicle.getPlateNumber();
            if (vehicle instanceof CargoCarrier c) {
                info += ", вантаж " + c.getMaxPayloadTons() + " т";
            }
            if (vehicle instanceof PassengerCarrier p) {
                info += ", місць " + p.getSeatCount();
            }
            if (vehicle instanceof ElectricPowered e) {
                info += ", батарея " + e.getBatteryCapacityKwh() + " кВт·год";
            }
            System.out.println(info);
        }
    }

    private static void task22() {
        AbstractMilitaryUnit[] army = {new HeavySniper("Сніпер"), new CombatMedic("Медик"), new PaladinCaptain("Паладин")};
        for (AbstractMilitaryUnit unit : army) {
            String info = unit.getUnitName() + " (швидкість " + unit.getMoveSpeed() + ")";
            if (unit instanceof RangedAttacker r) {
                info += ", дальність " + r.getAttackRange() + ", постріл " + r.fireShot();
            }
            if (unit instanceof FieldHealer h) {
                info += ", лікує на " + h.healAlly();
            }
            System.out.println(info);
        }
    }

    private static void task23() {
        AbstractLabDevice[] devices = {new ElectronicScale("LAB-1"), new GlassThermometer("LAB-2")};
        for (AbstractLabDevice device : devices) {
            device.performMeasurement();
            if (device instanceof Calibratable c) {
                c.calibrate(100.0);
            }
            if (device instanceof SelfDiagnostic s) {
                System.out.println("  Самодіагностика: " + s.runSelfCheck());
            }
        }
    }

    private static void task24() {
        TextProcessor[] pipeline = {new WhitespaceTrimmerProcessor(), new CaesarCipherProcessor(3)};
        String text = "  Hello    World  ";
        String result = text;
        for (TextProcessor processor : pipeline) {
            result = processor.process(result);
            System.out.println(processor.getClass().getSimpleName() + ": '" + result + "'");
        }
        for (int i = pipeline.length - 1; i >= 0; i--) {
            if (pipeline[i] instanceof ReversibleProcessor rp) {
                result = rp.reverseProcess(result);
                System.out.println("Зворотне " + pipeline[i].getClass().getSimpleName() + ": '" + result + "'");
            }
        }
    }

    // ===== Блок 4: instanceof =====

    private static void task25() {
        Shape2D[] shapes = {new CircleShape(3), new RectangleShape(4, 4), new RectangleShape(3, 4)};
        for (Shape2D shape : shapes) {
            if (shape instanceof CircleShape c) {
                System.out.println("Коло: діаметр " + f(c.getDiameter()));
            } else if (shape instanceof RectangleShape r) {
                System.out.println("Прямокутник: діагональ " + f(r.getDiagonal()) + ", квадрат: " + r.isSquare());
            }
        }
        Shape2D nothing = null;
        System.out.println("null instanceof Shape2D: " + (nothing instanceof Shape2D));
    }

    static int chargeAllPossible(Object[] items) {
        int charged = 0;
        for (Object item : items) {
            if (item instanceof Rechargeable r && r.chargeToFull()) {
                charged++;
            }
        }
        return charged;
    }

    private static void task26() {
        Object[] warehouse = {new Laptop(), new ElectricScooter(), new SmartWatch(), new DesktopMonitor(), new WiredPrinter()};
        System.out.println("Заряджено пристроїв: " + chargeAllPossible(warehouse) + " з " + warehouse.length);
    }

    private static void task27() {
        AbstractWorker[] staff = {
                new FullTimeDeveloper("Олег", 60000),
                new FopContractor("Ірина", 40000),
                new InternStudent("Денис", 10000)
        };
        double payroll = 0;
        double bonuses = 0;
        int insured = 0;
        for (AbstractWorker worker : staff) {
            payroll += worker.getBaseSalary();
            if (worker instanceof BonusEligible b) {
                bonuses += b.calculateQuarterBonus();
            }
            if (worker instanceof MedicalInsured) {
                insured++;
            }
        }
        System.out.println("Фонд оплати праці: " + f(payroll) + " грн");
        System.out.println("Квартальні премії: " + f(bonuses) + " грн");
        System.out.println("Застрахованих осіб: " + insured);
    }

    static void runShipInspection(ShipModule[] modules) {
        for (ShipModule module : modules) {
            if (module instanceof ShieldGenerator sg) {
                sg.rechargeShields(500);
            } else if (module instanceof WarpDrive wd) {
                System.out.println(wd.name + ": стан антиречовини стабільний: " + wd.checkAntimatterContainment());
            } else if (module instanceof LifeSupportModule ls) {
                System.out.println(ls.name + ": кисень " + ls.getOxygenPercent() + "%");
            }
        }
    }

    private static void task28() {
        runShipInspection(new ShipModule[]{
                new ShieldGenerator("Щити", false),
                new WarpDrive("Варп-двигун", false),
                new LifeSupportModule("Життєзабезпечення", true)
        });
    }

    private static void task29() {
        MediaItem[] library = {
                new VideoFile("Фільм 4K", 8000, 2160, 7200),
                new VideoFile("Серіал HD", 1500, 1080, 2400),
                new AudioFile("Альбом FLAC", 600, 1411),
                new AudioFile("Подкаст MP3", 80, 128),
                new EBookFile("Java Core", 15, 900)
        };
        double total = 0;
        for (MediaItem item : library) {
            if (item instanceof VideoFile v && v.is4K()) {
                System.out.println("4K відео: " + v.title);
                total += v.sizeMb;
            } else if (item instanceof AudioFile a && a.isLossless()) {
                System.out.println("Lossless аудіо: " + a.title);
                total += a.sizeMb;
            }
        }
        System.out.println("Сумарний обсяг: " + f(total) + " МБ");
    }

    static double finalPrice(double price, AbstractCustomer customer) {
        return price * (1.0 - customer.getDiscountPercent() / 100.0);
    }

    private static void task30() {
        AbstractCustomer[] customers = {new VipCustomer(), new StudentCustomer(), new RegularCustomer()};
        for (AbstractCustomer customer : customers) {
            System.out.println(customer.getClass().getSimpleName() + ": ціна 1000 -> " + f(finalPrice(1000, customer)));
        }
    }

    private static void task31() {
        Matrix2x2[] matrices = {new RotationMatrix2x2(Math.PI / 3), new SingularMatrix2x2(1, 2, 2, 4)};
        for (Matrix2x2 m : matrices) {
            System.out.println(m.getClass().getSimpleName() + ": det = " + f(m.determinant()));
            if (m instanceof InvertibleMatrix inv) {
                System.out.println("  Обернена: " + inv.inverse());
            } else {
                System.out.println("  Матриця вироджена, оберненої не існує");
            }
            if (m instanceof OrthogonalMatrix o) {
                System.out.println("  Ортогональна: " + o.checkOrthogonality());
            }
        }
    }

    private static void task32() {
        CargoContainer[] containers = {
                new ElectronicsContainer(), new ChemicalContainer(), new FrozenFoodContainer()
        };
        for (CargoContainer container : containers) {
            if (container instanceof HazardousCargo h) {
                System.out.println(container.getName() + " -> спецбокс (клас небезпеки " + h.getHazardClass() + ")");
            } else if (container instanceof RefrigeratedCargo r) {
                System.out.println(container.getName() + " -> підключено до живлення (" + r.getRequiredTempC() + "°C)");
            } else {
                System.out.println(container.getName() + " -> звичайний склад");
            }
        }
    }

    // ===== Блок 5: final та синергія =====

    private static void task33() {
        double[] source = {1.0, 2.0, 3.0};
        FinalCalibrationTable table = new FinalCalibrationTable("SN-001", source);
        source[0] = 999;
        double[] leaked = table.getCoefficients();
        leaked[1] = 888;
        System.out.println("g = " + FinalCalibrationTable.GRAVITY_G);
        System.out.println("Серійний номер: " + table.getSensorSerial());
        System.out.println("Коефіцієнти всередині: " + Arrays.toString(table.getCoefficients()));
        // table.sensorSerial = "other"; // помилка: sensorSerial є final і private
    }

    private static void task34() {
        AbstractSecurityProtocol jwt = new JwtSecurityProtocol();
        AbstractSecurityProtocol apiKey = new ApiKeySecurityProtocol();
        System.out.println(jwt.runSecureCommand("jwt-abc", "DEPLOY"));
        System.out.println(jwt.runSecureCommand("bad-token", "DEPLOY"));
        System.out.println(apiKey.runSecureCommand("KEY-123", "BACKUP"));
        System.out.println(apiKey.runSecureCommand(null, "BACKUP"));
    }

    private static void task35() {
        MetricSpaceElement[] elements = {new ImmutableVector3D(1, 2, 2), new ImmutableVector3D(4, 6, 2), new ScalarElement(5)};
        for (MetricSpaceElement element : elements) {
            System.out.println(element + ": норма " + f(element.getNorm()));
        }
        System.out.println("Відстань між першими двома: " + f(elements[0].distanceTo(elements[1])));
    }

    private static void task36() {
        PrintableDocument[] documents = {new FiscalReceipt("FN-0001", 1200.0), new WarehouseReport("Склад №3")};
        for (PrintableDocument document : documents) {
            System.out.println(document.formatForPrinter());
        }
    }

    private static void task37() {
        PowerProducer[] grid = {new NuclearStation("AES-1", 1000), new SolarFarmStation("SOL-1", 200), new HydroDamStation("HES-1", 300)};
        double weatherFactor = 0.5;
        double total = 0;
        for (PowerProducer station : grid) {
            if (station instanceof WeatherDependent wd) {
                wd.updateWeatherCondition(weatherFactor);
            }
            if (station instanceof AbstractPowerStation s) {
                System.out.println(s.getStationId() + ": виробіток " + f(s.produceMw()) + " МВт, у мережі " + f(s.getNetOutputMw()) + " МВт");
            }
            total += station.produceMw();
        }
        System.out.println("Сумарна генерація: " + f(total) + " МВт");
    }

    private static void task38() {
        CubicFunction cubic = new CubicFunction();
        System.out.println("Інтеграл x^3 - 2x - 5 на [0; 3]: " + f(cubic.integrateTrapezoid(0, 3, 10000)));
        System.out.println("Корінь на [2; 3]: " + cubic.findRootBisection(2.0, 3.0, 1e-6));
    }

    static void attack(AbstractCombatUnit attacker, AbstractCombatUnit defender, int round) {
        int damage = attacker.calculateDamage();
        if (attacker instanceof CriticalStriker crit && round % 2 == 0) {
            damage = (int) (damage * crit.getCritMultiplier());
            System.out.println("  ⚡ Критичний удар від " + attacker.getName() + "!");
        }
        if (defender instanceof ShieldBearer shield) {
            damage = shield.absorbDamage(damage);
        }
        defender.takeDamage(damage);
        System.out.println("  " + attacker.getName() + " -> " + defender.getName() + ": " + damage + " шкоди, HP " + defender.getHp());
    }

    private static void task39() {
        AbstractCombatUnit troll = new TrollWarlord("Троль", 300, 40);
        AbstractCombatUnit paladin = new RoyalPaladin("Паладин", 260, 30);
        AbstractCombatUnit assassin = new BerserkerAssasin("Асасін", 180, 55);
        AbstractCombatUnit[] fighters = {troll, paladin, assassin};
        for (int round = 1; round <= 3; round++) {
            System.out.println("--- Раунд " + round + " ---");
            for (AbstractCombatUnit unit : fighters) {
                if (unit instanceof SelfRegenerating reg && unit.isAlive()) {
                    unit.heal(reg.regenerateHp());
                }
            }
            attack(troll, paladin, round);
            attack(assassin, troll, round);
            attack(paladin, assassin, round);
        }
        for (AbstractCombatUnit unit : fighters) {
            System.out.println(unit.getName() + ": HP " + unit.getHp() + ", живий: " + unit.isAlive());
        }
    }

    private static void task40() {
        System.out.println("Завдання 40: коміт та Push у GitHub.");
        System.out.println("1. IntelliJ: Ctrl+K, зняти галочку Amend, вибрати файли, ввести повідомлення, Commit.");
        System.out.println("2. Ctrl+Shift+K -> Push.");
        System.out.println("3. Перевірити файли в репозиторії у браузері.");
    }
}

// ===================== Блок 1 =====================

abstract class PaymentInstrument {
    private final String payerName;

    public PaymentInstrument(String payerName) {
        this.payerName = payerName;
    }

    public String getPayerName() {
        return payerName;
    }

    public abstract double calculateFee(double amount);

    public double processPayment(double amount) {
        return amount + calculateFee(amount);
    }
}

class BankCardInstrument extends PaymentInstrument {
    public BankCardInstrument(String payerName) {
        super(payerName);
    }

    @Override
    public double calculateFee(double amount) {
        return amount * 0.015 + 5.0;
    }
}

class CryptoTokenInstrument extends PaymentInstrument {
    private final double gasFeeUah;

    public CryptoTokenInstrument(String payerName, double gasFeeUah) {
        super(payerName);
        this.gasFeeUah = gasFeeUah;
    }

    @Override
    public double calculateFee(double amount) {
        return gasFeeUah;
    }
}

class IbanDirectInstrument extends PaymentInstrument {
    public IbanDirectInstrument(String payerName) {
        super(payerName);
    }

    @Override
    public double calculateFee(double amount) {
        return (amount <= 50000) ? 0.0 : amount * 0.005;
    }
}

abstract class Shape2D {
    public abstract double getArea();

    public abstract double getPerimeter();
}

class CircleShape extends Shape2D {
    private final double radius;

    public CircleShape(double radius) {
        this.radius = radius;
    }

    @Override
    public double getArea() {
        return Math.PI * radius * radius;
    }

    @Override
    public double getPerimeter() {
        return 2 * Math.PI * radius;
    }

    public double getDiameter() {
        return 2 * radius;
    }
}

class RectangleShape extends Shape2D {
    private final double a;
    private final double b;

    public RectangleShape(double a, double b) {
        this.a = a;
        this.b = b;
    }

    @Override
    public double getArea() {
        return a * b;
    }

    @Override
    public double getPerimeter() {
        return 2 * (a + b);
    }

    public double getDiagonal() {
        return Math.sqrt(a * a + b * b);
    }

    public boolean isSquare() {
        return a == b;
    }
}

class EquilateralTriangleShape extends Shape2D {
    private final double a;

    public EquilateralTriangleShape(double a) {
        this.a = a;
    }

    @Override
    public double getArea() {
        return Math.sqrt(3) / 4 * a * a;
    }

    @Override
    public double getPerimeter() {
        return 3 * a;
    }
}

class VectorMathOverload {
    public double norm(double x) {
        return Math.abs(x);
    }

    public double norm(double x, double y) {
        return Math.sqrt(x * x + y * y);
    }

    public double norm(double[] v) {
        double sum = 0;
        for (double value : v) {
            sum += value * value;
        }
        return Math.sqrt(sum);
    }
}

abstract class BinaryOperation {
    public abstract double apply(double a, double b);
}

class AddOp extends BinaryOperation {
    @Override
    public double apply(double a, double b) {
        return a + b;
    }
}

class MultiplyOp extends BinaryOperation {
    @Override
    public double apply(double a, double b) {
        return a * b;
    }
}

class HypotenuseOp extends BinaryOperation {
    @Override
    public double apply(double a, double b) {
        return Math.sqrt(a * a + b * b);
    }
}

class NotificationSender {
    private final String recipient;

    public NotificationSender(String recipient) {
        this.recipient = recipient;
    }

    protected String getRecipient() {
        return recipient;
    }

    public String send(String message) {
        return "[" + recipient + "] " + message;
    }
}

class EmailSender extends NotificationSender {
    public EmailSender(String recipient) {
        super(recipient);
    }

    @Override
    public String send(String message) {
        return "EMAIL до " + getRecipient() + "\n  Тема: Сповіщення\n  " + message;
    }
}

class SmsSender extends NotificationSender {
    public SmsSender(String recipient) {
        super(recipient);
    }

    @Override
    public String send(String message) {
        String text = (message.length() > 70) ? message.substring(0, 70) + "..." : message;
        return "SMS до " + getRecipient() + ": " + text;
    }
}

class TelegramBotSender extends NotificationSender {
    public TelegramBotSender(String recipient) {
        super(recipient);
    }

    @Override
    public String send(String message) {
        return "TELEGRAM " + getRecipient() + ": 🚨 *" + message + "*";
    }
}

abstract class ShippingTariff {
    public abstract double calculateCost(double weightKg, double distanceKm);
}

class RoadTruckTariff extends ShippingTariff {
    @Override
    public double calculateCost(double weightKg, double distanceKm) {
        return 15.0 * distanceKm + 2.5 * weightKg;
    }
}

class AirCargoTariff extends ShippingTariff {
    @Override
    public double calculateCost(double weightKg, double distanceKm) {
        return 45.0 * distanceKm + 18.0 * weightKg + 500.0;
    }
}

class RailFreightTariff extends ShippingTariff {
    @Override
    public double calculateCost(double weightKg, double distanceKm) {
        return 1200.0 + 4.0 * distanceKm + 0.8 * weightKg;
    }
}

abstract class DifferentiableFunction {
    public abstract double f(double x);

    public double derivativeAt(double x) {
        double h = 1e-5;
        return (f(x + h) - f(x - h)) / (2 * h);
    }
}

class QuadraticParabola extends DifferentiableFunction {
    private final double a;
    private final double b;
    private final double c;

    public QuadraticParabola(double a, double b, double c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    @Override
    public double f(double x) {
        return a * x * x + b * x + c;
    }
}

class NaturalLogFunction extends DifferentiableFunction {
    private final double k;

    public NaturalLogFunction(double k) {
        this.k = k;
    }

    @Override
    public double f(double x) {
        return k * Math.log(x);
    }
}

class ExponentialGrowth extends DifferentiableFunction {
    private final double amplitude;
    private final double lambda;

    public ExponentialGrowth(double amplitude, double lambda) {
        this.amplitude = amplitude;
        this.lambda = lambda;
    }

    @Override
    public double f(double x) {
        return amplitude * Math.exp(lambda * x);
    }
}

abstract class UiWidget {
    protected String id;
    protected int width;
    protected int height;

    public UiWidget(String id, int width, int height) {
        this.id = id;
        this.width = width;
        this.height = height;
    }

    public abstract String renderHtml();
}

class ButtonWidget extends UiWidget {
    private final String label;

    public ButtonWidget(String id, int width, int height, String label) {
        super(id, width, height);
        this.label = label;
    }

    @Override
    public String renderHtml() {
        return "<button id='" + id + "' style='width:" + width + "px;height:" + height + "px'>" + label + "</button>";
    }
}

class TextInputWidget extends UiWidget {
    private final String placeholder;

    public TextInputWidget(String id, int width, int height, String placeholder) {
        super(id, width, height);
        this.placeholder = placeholder;
    }

    @Override
    public String renderHtml() {
        return "<input id='" + id + "' placeholder='" + placeholder + "' style='width:" + width + "px;height:" + height + "px'>";
    }
}

class ProgressBarWidget extends UiWidget {
    private final int progressPercent;

    public ProgressBarWidget(String id, int width, int height, int progressPercent) {
        super(id, width, height);
        this.progressPercent = Math.max(0, Math.min(100, progressPercent));
    }

    @Override
    public String renderHtml() {
        return "<progress id='" + id + "' value='" + progressPercent + "' max='100'></progress> " + progressPercent + "%";
    }
}

abstract class IndustrialAsset {
    private final String name;
    protected final double initialCost;
    protected final int usefulLifeYears;

    public IndustrialAsset(String name, double initialCost, int usefulLifeYears) {
        this.name = name;
        this.initialCost = initialCost;
        this.usefulLifeYears = usefulLifeYears;
    }

    public String getName() {
        return name;
    }

    public abstract double getBookValueAfterYears(int years);
}

class LinearDepreciationAsset extends IndustrialAsset {
    public LinearDepreciationAsset(String name, double initialCost, int usefulLifeYears) {
        super(name, initialCost, usefulLifeYears);
    }

    @Override
    public double getBookValueAfterYears(int years) {
        return initialCost * (1 - (double) years / usefulLifeYears);
    }
}

class DecliningBalanceAsset extends IndustrialAsset {
    private final double rate;

    public DecliningBalanceAsset(String name, double initialCost, int usefulLifeYears, double rate) {
        super(name, initialCost, usefulLifeYears);
        this.rate = rate;
    }

    @Override
    public double getBookValueAfterYears(int years) {
        return initialCost * Math.pow(1 - rate, years);
    }
}

// ===================== Блок 2 =====================

interface Measurable {
    double getMeasure();
}

class BankVault implements Measurable {
    private final double goldKg;

    public BankVault(double goldKg) {
        this.goldKg = goldKg;
    }

    @Override
    public double getMeasure() {
        return goldKg;
    }
}

class HighwayRoute implements Measurable {
    private final double lengthKm;

    public HighwayRoute(double lengthKm) {
        this.lengthKm = lengthKm;
    }

    @Override
    public double getMeasure() {
        return lengthKm;
    }
}

class CpuCore implements Measurable {
    private final double clockGhz;

    public CpuCore(double clockGhz) {
        this.clockGhz = clockGhz;
    }

    @Override
    public double getMeasure() {
        return clockGhz;
    }
}

interface EnergyConvertible {
    double SPEED_OF_LIGHT = 299_792_458.0;
    double JOULES_PER_KWH = 3_600_000.0;

    double getEnergyJoules();

    default double getEnergyKwh() {
        return getEnergyJoules() / JOULES_PER_KWH;
    }
}

class KineticBody implements EnergyConvertible {
    private final double mass;
    private final double velocity;

    public KineticBody(double mass, double velocity) {
        this.mass = mass;
        this.velocity = velocity;
    }

    @Override
    public double getEnergyJoules() {
        return 0.5 * mass * velocity * velocity;
    }
}

class BatteryCell implements EnergyConvertible {
    private final double capacityWh;

    public BatteryCell(double capacityWh) {
        this.capacityWh = capacityWh;
    }

    @Override
    public double getEnergyJoules() {
        return capacityWh * 3600.0;
    }
}

interface Flyable {
    void takeOff();

    double getMaxAltitude();
}

interface Swimmable {
    void dive(double depthMeters);

    double getMaxDepth();
}

interface GpsTrackable {
    String getCoordinates();
}

class AmphibiousRescueDrone implements Flyable, Swimmable, GpsTrackable {
    @Override
    public void takeOff() {
        System.out.println("Дрон злітає!");
    }

    @Override
    public double getMaxAltitude() {
        return 500;
    }

    @Override
    public void dive(double depthMeters) {
        System.out.println("Дрон пірнає на " + depthMeters + " м");
    }

    @Override
    public double getMaxDepth() {
        return 50;
    }

    @Override
    public String getCoordinates() {
        return "50.4501 N, 30.5234 E";
    }
}

interface DataValidator {
    boolean isValid(String input);

    default String validateOrDefault(String input, String fallback) {
        return isValid(input) ? input : fallback;
    }

    static boolean isNotNullOrBlank(String s) {
        return s != null && !s.isBlank();
    }
}

class EmailValidator implements DataValidator {
    @Override
    public boolean isValid(String input) {
        return DataValidator.isNotNullOrBlank(input) && input.contains("@") && input.contains(".");
    }
}

class PositiveNumberValidator implements DataValidator {
    @Override
    public boolean isValid(String input) {
        try {
            return Double.parseDouble(input) > 0;
        } catch (NumberFormatException | NullPointerException e) {
            return false;
        }
    }
}

interface AcousticSignal {
    default String emitAlert() {
        return "🔊 Звукова сирена 110 дБ";
    }
}

interface OpticalSignal {
    default String emitAlert() {
        return "🚨 Стробоскопічний маячок";
    }
}

class EmergencyBeacon implements AcousticSignal, OpticalSignal {
    @Override
    public String emitAlert() {
        return AcousticSignal.super.emitAlert() + " + " + OpticalSignal.super.emitAlert();
    }
}

interface Authenticatable {
    boolean verifySignature(String key);
}

interface Auditable {
    String getAuditTrail();
}

interface BlockchainSmartContract extends Authenticatable, Auditable {
    boolean executeContract(double gasLimit);
}

class EscrowSmartContract implements BlockchainSmartContract {
    private String log = "contract created";

    @Override
    public boolean verifySignature(String key) {
        return "secret-key".equals(key);
    }

    @Override
    public String getAuditTrail() {
        return log;
    }

    @Override
    public boolean executeContract(double gasLimit) {
        boolean ok = gasLimit >= 21000;
        log += "; executed(gas=" + gasLimit + ", ok=" + ok + ")";
        return ok;
    }
}

interface Transformable2D {
    void translate(double dx, double dy);

    void scale(double factor);
}

class BoundingBox implements Transformable2D {
    private double x;
    private double y;
    private double w;
    private double h;

    public BoundingBox(double x, double y, double w, double h) {
        this.x = x;
        this.y = y;
        this.w = w;
        this.h = h;
    }

    @Override
    public void translate(double dx, double dy) {
        x += dx;
        y += dy;
    }

    @Override
    public void scale(double factor) {
        w *= factor;
        h *= factor;
    }

    @Override
    public String toString() {
        return "Box(" + x + ", " + y + ", " + w + "x" + h + ")";
    }
}

class CircleRegion implements Transformable2D {
    private double x;
    private double y;
    private double r;

    public CircleRegion(double x, double y, double r) {
        this.x = x;
        this.y = y;
        this.r = r;
    }

    @Override
    public void translate(double dx, double dy) {
        x += dx;
        y += dy;
    }

    @Override
    public void scale(double factor) {
        r *= factor;
    }

    @Override
    public String toString() {
        return "Circle(" + x + ", " + y + ", r=" + r + ")";
    }
}

interface DataExportable {
    String toJson();

    String toCsvRow();
}

class StudentGradeRecord implements DataExportable {
    private final String name;
    private final int group;
    private final double gpa;

    public StudentGradeRecord(String name, int group, double gpa) {
        this.name = name;
        this.group = group;
        this.gpa = gpa;
    }

    @Override
    public String toJson() {
        return "{\"name\":\"" + name + "\",\"group\":" + group + ",\"gpa\":" + gpa + "}";
    }

    @Override
    public String toCsvRow() {
        return name + "," + group + "," + gpa;
    }
}

class WeatherObservation implements DataExportable {
    private final String city;
    private final double tempC;
    private final int humidity;

    public WeatherObservation(String city, double tempC, int humidity) {
        this.city = city;
        this.tempC = tempC;
        this.humidity = humidity;
    }

    @Override
    public String toJson() {
        return "{\"city\":\"" + city + "\",\"tempC\":" + tempC + ",\"humidity\":" + humidity + "}";
    }

    @Override
    public String toCsvRow() {
        return city + "," + tempC + "," + humidity;
    }
}

// ===================== Блок 3 =====================

abstract class AbstractBird {
    protected final String species;
    protected double weightKg;

    public AbstractBird(String species, double weightKg) {
        this.species = species;
        this.weightKg = weightKg;
    }

    public abstract String makeSound();
}

interface FlyableUnit {
    double getFlightSpeedKmh();
}

interface SwimmingUnit {
    double getDiveDepthMeters();
}

class Falcon extends AbstractBird implements FlyableUnit {
    public Falcon(double weightKg) {
        super("Сокіл", weightKg);
    }

    @Override
    public String makeSound() {
        return "Кі-кі-кі!";
    }

    @Override
    public double getFlightSpeedKmh() {
        return 320;
    }
}

class EmperorPenguin extends AbstractBird implements SwimmingUnit {
    public EmperorPenguin(double weightKg) {
        super("Імператорський пінгвін", weightKg);
    }

    @Override
    public String makeSound() {
        return "Гу-гу!";
    }

    @Override
    public double getDiveDepthMeters() {
        return 500;
    }
}

class CargoPlane implements FlyableUnit {
    @Override
    public double getFlightSpeedKmh() {
        return 850;
    }
}

abstract class AbstractSmartAppliance {
    private final String room;
    private final String model;
    protected boolean poweredOn;

    public AbstractSmartAppliance(String room, String model) {
        this.room = room;
        this.model = model;
    }

    public String getRoom() {
        return room;
    }

    public abstract double getCurrentWatts();
}

interface Dimmable {
    void setBrightness(int percent);
}

interface HeatingCapable {
    void setTargetTemperature(double celsius);
}

class SmartLedChandelier extends AbstractSmartAppliance implements Dimmable {
    private final double maxWatts;
    private int brightness = 100;

    public SmartLedChandelier(String room, String model, double maxWatts) {
        super(room, model);
        this.maxWatts = maxWatts;
    }

    @Override
    public void setBrightness(int percent) {
        brightness = Math.max(0, Math.min(100, percent));
    }

    @Override
    public double getCurrentWatts() {
        return poweredOn ? maxWatts * brightness / 100.0 : 0;
    }
}

class SmartUnderfloorHeating extends AbstractSmartAppliance implements HeatingCapable {
    private final double maxWatts;
    private double targetTemperature = 24;

    public SmartUnderfloorHeating(String room, String model, double maxWatts) {
        super(room, model);
        this.maxWatts = maxWatts;
    }

    @Override
    public void setTargetTemperature(double celsius) {
        targetTemperature = celsius;
    }

    @Override
    public double getCurrentWatts() {
        return poweredOn ? maxWatts : 0;
    }
}

abstract class AbstractFinancialInstrument {
    private final String ticker;
    protected int quantity;

    public AbstractFinancialInstrument(String ticker, int quantity) {
        this.ticker = ticker;
        this.quantity = quantity;
    }

    public String getTicker() {
        return ticker;
    }

    public abstract double getMarketValueUah();
}

interface Tradable {
    boolean buy(int qty);

    boolean sell(int qty);
}

interface DividendPaying {
    double calculateAnnualDividend();
}

class TechGrowthStock extends AbstractFinancialInstrument implements Tradable {
    private final double price;

    public TechGrowthStock(String ticker, int quantity, double price) {
        super(ticker, quantity);
        this.price = price;
    }

    @Override
    public double getMarketValueUah() {
        return quantity * price;
    }

    @Override
    public boolean buy(int qty) {
        if (qty <= 0) {
            return false;
        }
        quantity += qty;
        return true;
    }

    @Override
    public boolean sell(int qty) {
        if (qty <= 0 || qty > quantity) {
            return false;
        }
        quantity -= qty;
        return true;
    }
}

class BlueChipStock extends AbstractFinancialInstrument implements Tradable, DividendPaying {
    private final double price;
    private final double dividendYieldPercent;

    public BlueChipStock(String ticker, int quantity, double price, double dividendYieldPercent) {
        super(ticker, quantity);
        this.price = price;
        this.dividendYieldPercent = dividendYieldPercent;
    }

    @Override
    public double getMarketValueUah() {
        return quantity * price;
    }

    @Override
    public boolean buy(int qty) {
        if (qty <= 0) {
            return false;
        }
        quantity += qty;
        return true;
    }

    @Override
    public boolean sell(int qty) {
        if (qty <= 0 || qty > quantity) {
            return false;
        }
        quantity -= qty;
        return true;
    }

    @Override
    public double calculateAnnualDividend() {
        return getMarketValueUah() * dividendYieldPercent / 100.0;
    }
}

class FixedTermDeposit extends AbstractFinancialInstrument implements DividendPaying {
    private final double amount;
    private final double ratePercent;

    public FixedTermDeposit(String ticker, int quantity, double amount, double ratePercent) {
        super(ticker, quantity);
        this.amount = amount;
        this.ratePercent = ratePercent;
    }

    @Override
    public double getMarketValueUah() {
        return amount;
    }

    @Override
    public double calculateAnnualDividend() {
        return amount * ratePercent / 100.0;
    }
}

final class Vec2D {
    final double x;
    final double y;

    Vec2D(double x, double y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public String toString() {
        return "(" + Practice10.f(x) + "; " + Practice10.f(y) + ")";
    }
}

abstract class AbstractVectorOperator {
    private final String name;

    public AbstractVectorOperator(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract Vec2D transform(Vec2D v);
}

interface InvertibleOperator {
    Vec2D inverseTransform(Vec2D v);
}

class Rotation2DOperator extends AbstractVectorOperator implements InvertibleOperator {
    private final double alpha;

    public Rotation2DOperator(double alphaRadians) {
        super("Rotation(" + Practice10.f(Math.toDegrees(alphaRadians)) + "°)");
        this.alpha = alphaRadians;
    }

    private static Vec2D rotate(Vec2D v, double angle) {
        return new Vec2D(v.x * Math.cos(angle) - v.y * Math.sin(angle), v.x * Math.sin(angle) + v.y * Math.cos(angle));
    }

    @Override
    public Vec2D transform(Vec2D v) {
        return rotate(v, alpha);
    }

    @Override
    public Vec2D inverseTransform(Vec2D v) {
        return rotate(v, -alpha);
    }
}

class ProjectionXOperator extends AbstractVectorOperator {
    public ProjectionXOperator() {
        super("ProjectionX");
    }

    @Override
    public Vec2D transform(Vec2D v) {
        return new Vec2D(v.x, 0);
    }
}

abstract class AbstractVehicle {
    private final String plateNumber;
    protected double mileageKm;

    public AbstractVehicle(String plateNumber) {
        this.plateNumber = plateNumber;
    }

    public String getPlateNumber() {
        return plateNumber;
    }
}

interface CargoCarrier {
    double getMaxPayloadTons();
}

interface PassengerCarrier {
    int getSeatCount();
}

interface ElectricPowered {
    double getBatteryCapacityKwh();
}

class ElectricCityBus extends AbstractVehicle implements PassengerCarrier, ElectricPowered {
    private final int seats;
    private final double batteryKwh;

    public ElectricCityBus(String plate, int seats, double batteryKwh) {
        super(plate);
        this.seats = seats;
        this.batteryKwh = batteryKwh;
    }

    @Override
    public int getSeatCount() {
        return seats;
    }

    @Override
    public double getBatteryCapacityKwh() {
        return batteryKwh;
    }
}

class DieselDumpTruck extends AbstractVehicle implements CargoCarrier {
    private final double payload;

    public DieselDumpTruck(String plate, double payload) {
        super(plate);
        this.payload = payload;
    }

    @Override
    public double getMaxPayloadTons() {
        return payload;
    }
}

class CargoPassengerVan extends AbstractVehicle implements CargoCarrier, PassengerCarrier {
    private final double payload;
    private final int seats;

    public CargoPassengerVan(String plate, double payload, int seats) {
        super(plate);
        this.payload = payload;
        this.seats = seats;
    }

    @Override
    public double getMaxPayloadTons() {
        return payload;
    }

    @Override
    public int getSeatCount() {
        return seats;
    }
}

abstract class AbstractMilitaryUnit {
    private final String unitName;
    protected int hp = 100;

    public AbstractMilitaryUnit(String unitName) {
        this.unitName = unitName;
    }

    public String getUnitName() {
        return unitName;
    }

    public abstract int getMoveSpeed();
}

interface RangedAttacker {
    int getAttackRange();

    int fireShot();
}

interface FieldHealer {
    int healAlly();
}

class HeavySniper extends AbstractMilitaryUnit implements RangedAttacker {
    public HeavySniper(String name) {
        super(name);
    }

    @Override
    public int getMoveSpeed() {
        return 2;
    }

    @Override
    public int getAttackRange() {
        return 30;
    }

    @Override
    public int fireShot() {
        return 90;
    }
}

class CombatMedic extends AbstractMilitaryUnit implements FieldHealer {
    public CombatMedic(String name) {
        super(name);
    }

    @Override
    public int getMoveSpeed() {
        return 5;
    }

    @Override
    public int healAlly() {
        return 40;
    }
}

class PaladinCaptain extends AbstractMilitaryUnit implements RangedAttacker, FieldHealer {
    public PaladinCaptain(String name) {
        super(name);
    }

    @Override
    public int getMoveSpeed() {
        return 3;
    }

    @Override
    public int getAttackRange() {
        return 8;
    }

    @Override
    public int fireShot() {
        return 45;
    }

    @Override
    public int healAlly() {
        return 25;
    }
}

abstract class AbstractLabDevice {
    private final String inventoryCode;

    public AbstractLabDevice(String inventoryCode) {
        this.inventoryCode = inventoryCode;
    }

    public String getInventoryCode() {
        return inventoryCode;
    }

    public abstract void performMeasurement();
}

interface Calibratable {
    void calibrate(double referenceValue);
}

interface SelfDiagnostic {
    boolean runSelfCheck();
}

class ElectronicScale extends AbstractLabDevice implements Calibratable, SelfDiagnostic {
    public ElectronicScale(String code) {
        super(code);
    }

    @Override
    public void performMeasurement() {
        System.out.println(getInventoryCode() + ": електронне зважування: 152.4 г");
    }

    @Override
    public void calibrate(double referenceValue) {
        System.out.println("  Калібрування за еталоном " + referenceValue + " г виконано");
    }

    @Override
    public boolean runSelfCheck() {
        return true;
    }
}

class GlassThermometer extends AbstractLabDevice {
    public GlassThermometer(String code) {
        super(code);
    }

    @Override
    public void performMeasurement() {
        System.out.println(getInventoryCode() + ": скляний термометр: 36.6 °C");
    }
}

interface TextProcessor {
    String process(String text);
}

interface ReversibleProcessor extends TextProcessor {
    String reverseProcess(String text);
}

class CaesarCipherProcessor implements ReversibleProcessor {
    private final int shift;

    public CaesarCipherProcessor(int shift) {
        this.shift = shift;
    }

    private static String shiftText(String text, int k) {
        String result = "";
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c >= 'a' && c <= 'z') {
                result += (char) ((c - 'a' + k % 26 + 26) % 26 + 'a');
            } else if (c >= 'A' && c <= 'Z') {
                result += (char) ((c - 'A' + k % 26 + 26) % 26 + 'A');
            } else {
                result += c;
            }
        }
        return result;
    }

    @Override
    public String process(String text) {
        return shiftText(text, shift);
    }

    @Override
    public String reverseProcess(String text) {
        return shiftText(text, -shift);
    }
}

class WhitespaceTrimmerProcessor implements TextProcessor {
    @Override
    public String process(String text) {
        return text.trim().replaceAll("\\s+", " ");
    }
}

// ===================== Блок 4 =====================

interface Rechargeable {
    boolean chargeToFull();
}

class Laptop implements Rechargeable {
    @Override
    public boolean chargeToFull() {
        return true;
    }
}

class ElectricScooter implements Rechargeable {
    @Override
    public boolean chargeToFull() {
        return true;
    }
}

class SmartWatch implements Rechargeable {
    @Override
    public boolean chargeToFull() {
        return true;
    }
}

class DesktopMonitor {
}

class WiredPrinter {
}

abstract class AbstractWorker {
    private final String name;
    private final double baseSalary;

    public AbstractWorker(String name, double baseSalary) {
        this.name = name;
        this.baseSalary = baseSalary;
    }

    public double getBaseSalary() {
        return baseSalary;
    }
}

interface BonusEligible {
    double calculateQuarterBonus();
}

interface MedicalInsured {
    double getInsuranceCoverage();
}

class FullTimeDeveloper extends AbstractWorker implements BonusEligible, MedicalInsured {
    public FullTimeDeveloper(String name, double baseSalary) {
        super(name, baseSalary);
    }

    @Override
    public double calculateQuarterBonus() {
        return getBaseSalary() * 0.5;
    }

    @Override
    public double getInsuranceCoverage() {
        return 100000;
    }
}

class FopContractor extends AbstractWorker implements BonusEligible {
    public FopContractor(String name, double baseSalary) {
        super(name, baseSalary);
    }

    @Override
    public double calculateQuarterBonus() {
        return getBaseSalary() * 0.2;
    }
}

class InternStudent extends AbstractWorker {
    public InternStudent(String name, double baseSalary) {
        super(name, baseSalary);
    }
}

abstract class ShipModule {
    protected String name;
    protected boolean damaged;

    public ShipModule(String name, boolean damaged) {
        this.name = name;
        this.damaged = damaged;
    }
}

class ShieldGenerator extends ShipModule {
    public ShieldGenerator(String name, boolean damaged) {
        super(name, damaged);
    }

    public void rechargeShields(int megajoules) {
        System.out.println(name + ": щити заряджено на " + megajoules + " МДж");
    }
}

class WarpDrive extends ShipModule {
    public WarpDrive(String name, boolean damaged) {
        super(name, damaged);
    }

    public boolean checkAntimatterContainment() {
        return !damaged;
    }
}

class LifeSupportModule extends ShipModule {
    public LifeSupportModule(String name, boolean damaged) {
        super(name, damaged);
    }

    public double getOxygenPercent() {
        return damaged ? 17.5 : 21.0;
    }
}

class MediaItem {
    protected String title;
    protected double sizeMb;

    public MediaItem(String title, double sizeMb) {
        this.title = title;
        this.sizeMb = sizeMb;
    }
}

class VideoFile extends MediaItem {
    private final int resolutionHeight;
    private final int durationSec;

    public VideoFile(String title, double sizeMb, int resolutionHeight, int durationSec) {
        super(title, sizeMb);
        this.resolutionHeight = resolutionHeight;
        this.durationSec = durationSec;
    }

    public boolean is4K() {
        return resolutionHeight >= 2160;
    }
}

class AudioFile extends MediaItem {
    private final int bitrateKbps;

    public AudioFile(String title, double sizeMb, int bitrateKbps) {
        super(title, sizeMb);
        this.bitrateKbps = bitrateKbps;
    }

    public boolean isLossless() {
        return bitrateKbps >= 1000;
    }
}

class EBookFile extends MediaItem {
    private final int pageCount;

    public EBookFile(String title, double sizeMb, int pageCount) {
        super(title, sizeMb);
        this.pageCount = pageCount;
    }
}

abstract class AbstractCustomer {
    public abstract double getDiscountPercent();
}

class VipCustomer extends AbstractCustomer {
    @Override
    public double getDiscountPercent() {
        return 20;
    }
}

class StudentCustomer extends AbstractCustomer {
    @Override
    public double getDiscountPercent() {
        return 10;
    }
}

class RegularCustomer extends AbstractCustomer {
    @Override
    public double getDiscountPercent() {
        return 0;
    }
}

class Matrix2x2 {
    protected double a11;
    protected double a12;
    protected double a21;
    protected double a22;

    public Matrix2x2(double a11, double a12, double a21, double a22) {
        this.a11 = a11;
        this.a12 = a12;
        this.a21 = a21;
        this.a22 = a22;
    }

    public double determinant() {
        return a11 * a22 - a12 * a21;
    }

    @Override
    public String toString() {
        return "[[" + Practice10.f(a11) + ", " + Practice10.f(a12) + "], [" + Practice10.f(a21) + ", " + Practice10.f(a22) + "]]";
    }
}

interface InvertibleMatrix {
    Matrix2x2 inverse();
}

interface OrthogonalMatrix {
    boolean checkOrthogonality();
}

class RotationMatrix2x2 extends Matrix2x2 implements InvertibleMatrix, OrthogonalMatrix {
    public RotationMatrix2x2(double angleRadians) {
        super(Math.cos(angleRadians), -Math.sin(angleRadians), Math.sin(angleRadians), Math.cos(angleRadians));
    }

    @Override
    public Matrix2x2 inverse() {
        return new Matrix2x2(a11, a21, a12, a22);
    }

    @Override
    public boolean checkOrthogonality() {
        return Math.abs(a11 * a12 + a21 * a22) < 1e-9 && Math.abs(a11 * a11 + a21 * a21 - 1) < 1e-9;
    }
}

class SingularMatrix2x2 extends Matrix2x2 {
    public SingularMatrix2x2(double a11, double a12, double a21, double a22) {
        super(a11, a12, a21, a22);
    }
}

abstract class CargoContainer {
    private final String name;

    public CargoContainer(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

interface HazardousCargo {
    int getHazardClass();
}

interface RefrigeratedCargo {
    double getRequiredTempC();
}

class ElectronicsContainer extends CargoContainer {
    public ElectronicsContainer() {
        super("Електроніка");
    }
}

class ChemicalContainer extends CargoContainer implements HazardousCargo {
    public ChemicalContainer() {
        super("Хімікати");
    }

    @Override
    public int getHazardClass() {
        return 8;
    }
}

class FrozenFoodContainer extends CargoContainer implements RefrigeratedCargo {
    public FrozenFoodContainer() {
        super("Заморожені продукти");
    }

    @Override
    public double getRequiredTempC() {
        return -18;
    }
}

// ===================== Блок 5 =====================

class FinalCalibrationTable {
    public static final double GRAVITY_G = 9.80665;
    private final String sensorSerial;
    private final double[] coefficients;

    public FinalCalibrationTable(String sensorSerial, double[] coefficients) {
        this.sensorSerial = sensorSerial;
        this.coefficients = Arrays.copyOf(coefficients, coefficients.length);
    }

    public String getSensorSerial() {
        return sensorSerial;
    }

    public double[] getCoefficients() {
        return Arrays.copyOf(coefficients, coefficients.length);
    }
}

abstract class AbstractSecurityProtocol {
    protected abstract boolean authenticateUser(String token);

    protected abstract String executePayload(String command);

    public final String runSecureCommand(String token, String command) {
        if (token == null || !authenticateUser(token)) {
            return "403 FORBIDDEN";
        }
        return "[AUDITED] " + executePayload(command);
    }
}

class JwtSecurityProtocol extends AbstractSecurityProtocol {
    @Override
    protected boolean authenticateUser(String token) {
        return token.startsWith("jwt-");
    }

    @Override
    protected String executePayload(String command) {
        return "JWT виконав: " + command;
    }
}

class ApiKeySecurityProtocol extends AbstractSecurityProtocol {
    @Override
    protected boolean authenticateUser(String token) {
        return token.equals("KEY-123");
    }

    @Override
    protected String executePayload(String command) {
        return "API виконав: " + command;
    }
}

interface MetricSpaceElement {
    double distanceTo(MetricSpaceElement other);

    double getNorm();
}

final class ImmutableVector3D implements MetricSpaceElement {
    private final double x;
    private final double y;
    private final double z;

    public ImmutableVector3D(double x, double y, double z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }

    @Override
    public double getNorm() {
        return Math.sqrt(x * x + y * y + z * z);
    }

    @Override
    public double distanceTo(MetricSpaceElement other) {
        if (other instanceof ImmutableVector3D v) {
            return Math.sqrt(Math.pow(x - v.x, 2) + Math.pow(y - v.y, 2) + Math.pow(z - v.z, 2));
        }
        return Math.abs(getNorm() - other.getNorm());
    }

    @Override
    public String toString() {
        return "Vector3D(" + x + ", " + y + ", " + z + ")";
    }
}

class ScalarElement implements MetricSpaceElement {
    private final double value;

    public ScalarElement(double value) {
        this.value = value;
    }

    @Override
    public double getNorm() {
        return Math.abs(value);
    }

    @Override
    public double distanceTo(MetricSpaceElement other) {
        return Math.abs(getNorm() - other.getNorm());
    }

    @Override
    public String toString() {
        return "Scalar(" + value + ")";
    }
}

interface PrintableDocument {
    String formatForPrinter();
}

final class FiscalReceipt implements PrintableDocument {
    private final String fiscalNumber;
    private final double totalAmount;
    private final double vatAmount;

    public FiscalReceipt(String fiscalNumber, double totalAmount) {
        this.fiscalNumber = fiscalNumber;
        this.totalAmount = totalAmount;
        this.vatAmount = totalAmount / 6.0;
    }

    @Override
    public String formatForPrinter() {
        return "ФІСКАЛЬНИЙ ЧЕК " + fiscalNumber + ": сума " + Practice10.f(totalAmount)
                + " грн, у т.ч. ПДВ 20%: " + Practice10.f(vatAmount) + " грн";
    }
}

class WarehouseReport implements PrintableDocument {
    private final String warehouseName;

    public WarehouseReport(String warehouseName) {
        this.warehouseName = warehouseName;
    }

    @Override
    public String formatForPrinter() {
        return "ЗВІТ СКЛАДУ: " + warehouseName;
    }
}

interface PowerProducer {
    double produceMw();
}

interface WeatherDependent {
    void updateWeatherCondition(double factor);
}

abstract class AbstractPowerStation implements PowerProducer {
    private final String stationId;

    public AbstractPowerStation(String stationId) {
        this.stationId = stationId;
    }

    public String getStationId() {
        return stationId;
    }

    public final double getNetOutputMw() {
        return produceMw() * 0.95;
    }
}

class NuclearStation extends AbstractPowerStation {
    private final double capacity;

    public NuclearStation(String id, double capacity) {
        super(id);
        this.capacity = capacity;
    }

    @Override
    public double produceMw() {
        return capacity;
    }
}

class SolarFarmStation extends AbstractPowerStation implements WeatherDependent {
    private final double capacity;
    private double factor = 1.0;

    public SolarFarmStation(String id, double capacity) {
        super(id);
        this.capacity = capacity;
    }

    @Override
    public void updateWeatherCondition(double factor) {
        this.factor = Math.max(0, Math.min(1, factor));
    }

    @Override
    public double produceMw() {
        return capacity * factor;
    }
}

class HydroDamStation extends AbstractPowerStation implements WeatherDependent {
    private final double capacity;
    private double factor = 1.0;

    public HydroDamStation(String id, double capacity) {
        super(id);
        this.capacity = capacity;
    }

    @Override
    public void updateWeatherCondition(double factor) {
        this.factor = Math.max(0.2, Math.min(1, factor + 0.3));
    }

    @Override
    public double produceMw() {
        return capacity * factor;
    }
}

interface Integrable1D {
    double evaluate(double x);

    default double integrateTrapezoid(double a, double b, int n) {
        double h = (b - a) / n;
        double sum = (evaluate(a) + evaluate(b)) / 2;
        for (int i = 1; i < n; i++) {
            sum += evaluate(a + i * h);
        }
        return sum * h;
    }
}

interface RootFindable {
    double findRootBisection(double left, double right, double eps);
}

abstract class AbstractAnalyticFunction implements Integrable1D {
}

class CubicFunction extends AbstractAnalyticFunction implements RootFindable {
    @Override
    public double evaluate(double x) {
        return x * x * x - 2 * x - 5;
    }

    @Override
    public double findRootBisection(double left, double right, double eps) {
        double l = left;
        double r = right;
        while (r - l > eps) {
            double mid = (l + r) / 2;
            if (evaluate(l) * evaluate(mid) <= 0) {
                r = mid;
            } else {
                l = mid;
            }
        }
        return (l + r) / 2;
    }
}

abstract class AbstractCombatUnit {
    private final String name;
    protected int hp;

    public AbstractCombatUnit(String name, int hp) {
        this.name = name;
        this.hp = hp;
    }

    public String getName() {
        return name;
    }

    public int getHp() {
        return hp;
    }

    public final boolean isAlive() {
        return hp > 0;
    }

    public void takeDamage(int damage) {
        hp = Math.max(0, hp - damage);
    }

    public void heal(int amount) {
        hp += amount;
    }

    public abstract int calculateDamage();
}

interface CriticalStriker {
    double getCritMultiplier();
}

interface SelfRegenerating {
    int regenerateHp();
}

interface ShieldBearer {
    int absorbDamage(int incoming);
}

class BerserkerAssasin extends AbstractCombatUnit implements CriticalStriker {
    private final int baseDamage;

    public BerserkerAssasin(String name, int hp, int baseDamage) {
        super(name, hp);
        this.baseDamage = baseDamage;
    }

    @Override
    public int calculateDamage() {
        return baseDamage;
    }

    @Override
    public double getCritMultiplier() {
        return 2.0;
    }
}

class TrollWarlord extends AbstractCombatUnit implements CriticalStriker, SelfRegenerating {
    private final int baseDamage;

    public TrollWarlord(String name, int hp, int baseDamage) {
        super(name, hp);
        this.baseDamage = baseDamage;
    }

    @Override
    public int calculateDamage() {
        return baseDamage;
    }

    @Override
    public double getCritMultiplier() {
        return 1.5;
    }

    @Override
    public int regenerateHp() {
        return 10;
    }
}

class RoyalPaladin extends AbstractCombatUnit implements ShieldBearer, SelfRegenerating {
    private final int baseDamage;

    public RoyalPaladin(String name, int hp, int baseDamage) {
        super(name, hp);
        this.baseDamage = baseDamage;
    }

    @Override
    public int calculateDamage() {
        return baseDamage;
    }

    @Override
    public int absorbDamage(int incoming) {
        return incoming / 2;
    }

    @Override
    public int regenerateHp() {
        return 15;
    }
}